package com.example.a2laureats.domain.usecase

import com.example.a2laureats.domain.repository.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): String =
        repository.login(username, password)
}
