package com.example.domain.repository

import com.example.domain.model.User

interface UserRepository {
    suspend fun findByUsername(username: String): User?
    suspend fun create(username: String, passwordHash: String, role: String = "user"): User
    suspend fun findById(id: Int): User?
}
