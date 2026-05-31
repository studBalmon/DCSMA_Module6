package com.example.a3autorizacion.data.repository

import com.example.a3autorizacion.data.local.TokenDataStore
import com.example.a3autorizacion.data.remote.api.AuthApi
import com.example.a3autorizacion.data.remote.dto.LoginRequestDto
import com.example.a3autorizacion.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class AuthRepositoryImpl(
    private val authApi: AuthApi,
    private val tokenDataStore: TokenDataStore
) : AuthRepository {

    override suspend fun login(username: String, password: String) {
        val response = authApi.login(LoginRequestDto(username, password))
        tokenDataStore.saveToken(response.accessToken)
    }

    override suspend fun logout() {
        tokenDataStore.clearToken()
    }

    override fun tokenFlow(): Flow<String?> = tokenDataStore.tokenFlow
}
