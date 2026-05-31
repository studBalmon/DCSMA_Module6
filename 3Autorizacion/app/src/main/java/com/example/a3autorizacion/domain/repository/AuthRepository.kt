package com.example.a3autorizacion.domain.repository

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(username: String, password: String)
    suspend fun logout()
    fun tokenFlow(): Flow<String?>
}
