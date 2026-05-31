package com.example.a3autorizacion.data.remote.api

import com.example.a3autorizacion.data.remote.dto.LoginRequestDto
import com.example.a3autorizacion.data.remote.dto.LoginResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

private const val BASE_URL = "https://dummyjson.com"

class AuthApi(private val client: HttpClient) {
    suspend fun login(request: LoginRequestDto): LoginResponseDto =
        client.post("$BASE_URL/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
}
