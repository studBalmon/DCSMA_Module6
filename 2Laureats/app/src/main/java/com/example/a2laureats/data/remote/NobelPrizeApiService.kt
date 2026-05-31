package com.example.a2laureats.data.remote

import com.example.a2laureats.data.remote.dto.LoginRequestDto
import com.example.a2laureats.data.remote.dto.LoginResponseDto
import com.example.a2laureats.data.remote.dto.OurPrizeDto
import com.example.a2laureats.data.remote.dto.UserProfileDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class NobelPrizeApiService(private val client: HttpClient) {

    suspend fun login(username: String, password: String): LoginResponseDto =
        client.post("auth/login") {
            contentType(ContentType.Application.Json)
            setBody(LoginRequestDto(username, password))
        }.body()

    suspend fun getPrizes(): List<OurPrizeDto> =
        client.get("prizes").body()

    suspend fun getPrize(year: String, category: String): OurPrizeDto =
        client.get("prizes/$year/$category").body()

    suspend fun getMe(): UserProfileDto =
        client.get("users/me").body()

    suspend fun getFavorites(): List<OurPrizeDto> =
        client.get("users/me/prizes").body()

    suspend fun addFavorite(prizeId: Int) {
        client.post("users/me/prizes/$prizeId")
    }

    suspend fun removeFavorite(prizeId: Int) {
        client.delete("users/me/prizes/$prizeId")
    }
}
