package com.swasthya.android

import android.content.Context
import android.util.Base64
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import java.security.MessageDigest
import java.security.SecureRandom

private class LocalAccountRepository(context: Context) {
    private val prefs = context.getSharedPreferences("swasthya_accounts", Context.MODE_PRIVATE)

    fun signedInEmail(): String? = prefs.getString("signed_in_email", null)

    fun register(name: String, email: String, password: String): Boolean {
        val key = accountKey(email)
        if (prefs.contains("$key.salt")) return false
        val salt = ByteArray(16).also(SecureRandom()::nextBytes)
        prefs.edit()
            .putString("$key.name", name)
            .putString("$key.salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            .putString("$key.hash", passwordHash(password, salt))
            .putString("signed_in_email", email)
            .apply()
        return true
    }

    fun login(email: String, password: String): Boolean {
        val key = accountKey(email)
        val saltText = prefs.getString("$key.salt", null) ?: return false
        val expected = prefs.getString("$key.hash", null) ?: return false
        val salt = Base64.decode(saltText, Base64.NO_WRAP)
        if (passwordHash(password, salt) != expected) return false
        prefs.edit().putString("signed_in_email", email).apply()
        return true
    }

    fun logout() { prefs.edit().remove("signed_in_email").apply() }

    fun displayName(): String? = signedInEmail()?.let { prefs.getString("${accountKey(it)}.name", null) }

    private fun accountKey(email: String) = "account.${email.lowercase().hashCode()}"

    private fun passwordHash(password: String, salt: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256")
        digest.update(salt)
        return Base64.encodeToString(digest.digest(password.toByteArray(Charsets.UTF_8)), Base64.NO_WRAP)
    }
}

class AuthViewModel(context: Context) : ViewModel() {
    private val accounts = LocalAccountRepository(context.applicationContext)
    var isAuthenticated by mutableStateOf(accounts.signedInEmail() != null)
        private set
    var displayName by mutableStateOf(accounts.displayName().orEmpty())
        private set
    var name by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var confirmPassword by mutableStateOf("")
        private set
    var isRegisterMode by mutableStateOf(false)
        private set
    var message by mutableStateOf<String?>(null)
        private set

    fun updateName(value: String) { name = value.take(80) }
    fun updateEmail(value: String) { email = value.trim().take(254) }
    fun updatePassword(value: String) { password = value.take(128) }
    fun updateConfirmPassword(value: String) { confirmPassword = value.take(128) }
    fun toggleMode() { isRegisterMode = !isRegisterMode; message = null }

    fun submit() {
        val normalizedEmail = email.trim().lowercase()
        if (!normalizedEmail.matches(Regex("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", RegexOption.IGNORE_CASE))) {
            message = "Enter a valid email address."
            return
        }
        if (password.length < 8) {
            message = "Use a password with at least 8 characters."
            return
        }
        if (isRegisterMode) {
            if (name.isBlank()) { message = "Enter your name."; return }
            if (password != confirmPassword) { message = "Passwords do not match."; return }
            if (!accounts.register(name.trim(), normalizedEmail, password)) {
                message = "An account with this email already exists. Sign in instead."
                return
            }
            displayName = name.trim()
        } else if (!accounts.login(normalizedEmail, password)) {
            message = "Email or password is incorrect."
            return
        } else {
            displayName = accounts.displayName().orEmpty()
        }
        isAuthenticated = true
        message = null
        password = ""
        confirmPassword = ""
    }

    fun logout() {
        accounts.logout()
        isAuthenticated = false
        isRegisterMode = false
        password = ""
        confirmPassword = ""
        message = null
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                require(modelClass.isAssignableFrom(AuthViewModel::class.java))
                return AuthViewModel(context) as T
            }
        }
    }
}
