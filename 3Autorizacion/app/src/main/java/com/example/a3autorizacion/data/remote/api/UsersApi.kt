package com.example.a3autorizacion.data.remote.api

import com.example.a3autorizacion.data.remote.dto.UserDto
import com.example.a3autorizacion.data.remote.dto.UsersResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders

private const val BASE_URL = "https://dummyjson.com"

class UsersApi(private val client: HttpClient) {
    suspend fun getUsers(token: String): UsersResponseDto =
        client.get("$BASE_URL/users") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.body()

    suspend fun getUserById(id: Int, token: String): UserDto =
        client.get("$BASE_URL/users/$id") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.body()
}
