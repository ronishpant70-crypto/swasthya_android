package com.example.swasthya.repository

import android.content.Context
import android.util.Base64
import com.example.swasthya.model.UserModel
import java.security.MessageDigest
import java.security.SecureRandom

interface AuthRepository {
    fun signedInEmail(): String?
    fun currentUser(): UserModel?
    fun register(name: String, email: String, password: String): Boolean
    fun login(email: String, password: String): Boolean
    fun logout()
}

class LocalAuthRepository(context: Context) : AuthRepository {
    private val prefs = context.getSharedPreferences("swasthya_accounts", Context.MODE_PRIVATE)

    override fun signedInEmail(): String? = prefs.getString("signed_in_email", null)

    override fun register(name: String, email: String, password: String): Boolean {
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

    override fun login(email: String, password: String): Boolean {
        val key = accountKey(email)
        val saltText = prefs.getString("$key.salt", null) ?: return false
        val expected = prefs.getString("$key.hash", null) ?: return false
        val salt = Base64.decode(saltText, Base64.NO_WRAP)
        if (passwordHash(password, salt) != expected) return false
        prefs.edit().putString("signed_in_email", email).apply()
        return true
    }

    override fun logout() { prefs.edit().remove("signed_in_email").apply() }

    override fun currentUser(): UserModel? = signedInEmail()?.let { email ->
        prefs.getString("${accountKey(email)}.name", null)?.let { name -> UserModel(email, name) }
    }

    private fun accountKey(email: String) = "account.${email.lowercase().hashCode()}"

    private fun passwordHash(password: String, salt: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256")
        digest.update(salt)
        return Base64.encodeToString(digest.digest(password.toByteArray(Charsets.UTF_8)), Base64.NO_WRAP)
    }
}
