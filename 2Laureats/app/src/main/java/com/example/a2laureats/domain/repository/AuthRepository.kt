package com.example.a2laureats.domain.repository

import com.example.a2laureats.domain.model.UserProfile

interface AuthRepository {
    suspend fun login(username: String, password: String): String
    suspend fun getProfile(): UserProfile
    fun logout()
    fun isLoggedIn(): Boolean
}
