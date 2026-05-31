package com.example.a3autorizacion.domain.model

data class User(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val image: String,
    val phone: String,
    val age: Int
) {
    val fullName: String get() = "$firstName $lastName"
}
