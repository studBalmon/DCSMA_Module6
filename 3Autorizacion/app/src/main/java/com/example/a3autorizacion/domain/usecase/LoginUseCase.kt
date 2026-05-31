package com.example.a3autorizacion.domain.usecase

import com.example.a3autorizacion.domain.repository.AuthRepository

class LoginUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): Result<Unit> =
        runCatching { authRepository.login(username, password) }
}
