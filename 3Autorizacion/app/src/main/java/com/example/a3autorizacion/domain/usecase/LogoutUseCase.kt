package com.example.a3autorizacion.domain.usecase

import com.example.a3autorizacion.domain.repository.AuthRepository

class LogoutUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(): Result<Unit> =
        runCatching { authRepository.logout() }
}
