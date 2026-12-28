package com.example.swasthya.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.swasthya.repository.LocalAuthRepository

class AuthViewModel(context: Context) : ViewModel() {
    private val accounts = LocalAuthRepository(context.applicationContext)
    var isAuthenticated by mutableStateOf(accounts.signedInEmail() != null)
        private set
    var displayName by mutableStateOf(accounts.currentUser()?.displayName.orEmpty())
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
            displayName = accounts.currentUser()?.displayName.orEmpty()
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
