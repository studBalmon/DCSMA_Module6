package com.example.a3autorizacion.data.repository

import com.example.a3autorizacion.data.local.TokenDataStore
import com.example.a3autorizacion.data.remote.api.UsersApi
import com.example.a3autorizacion.domain.model.User
import com.example.a3autorizacion.domain.repository.UsersRepository

class UsersRepositoryImpl(
    private val usersApi: UsersApi,
    private val tokenDataStore: TokenDataStore
) : UsersRepository {

    override suspend fun getUsers(): List<User> {
        val token = tokenDataStore.getToken() ?: error("Not authenticated")
        return usersApi.getUsers(token).users.map { it.toDomain() }
    }

    override suspend fun getUserById(id: Int): User {
        val token = tokenDataStore.getToken() ?: error("Not authenticated")
        return usersApi.getUserById(id, token).toDomain()
    }
}
