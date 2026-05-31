package com.example.a3autorizacion.data.remote.dto

import com.example.a3autorizacion.domain.model.User
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val image: String,
    val phone: String = "",
    val age: Int = 0
) {
    fun toDomain() = User(
        id = id,
        firstName = firstName,
        lastName = lastName,
        username = username,
        email = email,
        image = image,
        phone = phone,
        age = age
    )
}
