package com.example.swasthya.repository

import com.example.swasthya.model.UserModel

interface UserRepo {
    fun currentEmail(): String?
    fun currentUser(): UserModel?
    fun register(name: String, email: String, password: String): Boolean
    fun login(email: String, password: String): Boolean
    fun logout()
}
