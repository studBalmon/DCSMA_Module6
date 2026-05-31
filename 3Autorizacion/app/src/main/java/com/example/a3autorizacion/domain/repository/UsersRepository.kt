package com.example.a3autorizacion.domain.repository

import com.example.a3autorizacion.domain.model.User

interface UsersRepository {
    suspend fun getUsers(): List<User>
    suspend fun getUserById(id: Int): User
}
