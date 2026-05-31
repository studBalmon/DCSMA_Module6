package com.example.a2laureats.data.repository

import com.example.a2laureats.data.local.TokenStorage
import com.example.a2laureats.data.remote.NobelPrizeApiService
import com.example.a2laureats.domain.model.UserProfile
import com.example.a2laureats.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val apiService: NobelPrizeApiService,
    private val tokenStorage: TokenStorage
) : AuthRepository {

    override suspend fun login(username: String, password: String): String {
        val response = apiService.login(username, password)
        tokenStorage.setToken(response.token)
        return response.token
    }

    override suspend fun getProfile(): UserProfile {
        val dto = apiService.getMe()
        return UserProfile(id = dto.id, username = dto.username, role = dto.role)
    }

    override fun logout() {
        tokenStorage.clear()
    }

    override fun isLoggedIn(): Boolean = tokenStorage.hasToken()
}
