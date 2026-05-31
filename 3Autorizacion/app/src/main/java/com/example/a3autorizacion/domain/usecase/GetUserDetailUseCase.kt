package com.example.a3autorizacion.domain.usecase

import com.example.a3autorizacion.domain.model.User
import com.example.a3autorizacion.domain.repository.UsersRepository

class GetUserDetailUseCase(private val usersRepository: UsersRepository) {
    suspend operator fun invoke(id: Int): Result<User> =
        runCatching { usersRepository.getUserById(id) }
}
