package com.example.swasthya.utils

object AuthValidation {
    fun validEmail(email: String): Boolean = email.matches(
        Regex("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", RegexOption.IGNORE_CASE),
    )

    fun validPassword(password: String): Boolean = password.length >= 8
}
