package com.example.a3autorizacion.domain.usecase

import com.example.a3autorizacion.domain.model.User
import com.example.a3autorizacion.domain.repository.UsersRepository

class GetUsersUseCase(private val usersRepository: UsersRepository) {
    suspend operator fun invoke(): Result<List<User>> =
        runCatching { usersRepository.getUsers() }
}
