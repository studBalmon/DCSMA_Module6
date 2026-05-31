package com.example.a2laureats.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val username: String,
    val password: String
)

@Serializable
data class LoginResponseDto(
    val token: String
)

@Serializable
data class UserProfileDto(
    val id: Int,
    val username: String,
    val role: String
)

@Serializable
data class OurLaureateDto(
    val id: Int = 0,
    val fullName: String = "",
    val portion: String = "1",
    val motivation: String = "",
    val portraitUrl: String = ""
)

@Serializable
data class OurPrizeDto(
    val id: Int = 0,
    val awardYear: String = "",
    val category: String = "",
    val fullName: String = "",
    val motivation: String = "",
    val detailLink: String = "",
    val laureates: List<OurLaureateDto> = emptyList()
)

@Serializable
data class MessageDto(val message: String = "")
