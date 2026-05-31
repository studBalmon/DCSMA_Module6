package com.example.a2laureats.domain.model

data class LaureateDetail(
    val id: String,
    val prizeId: Int,
    val fullName: String,
    val awardYear: String,
    val category: String,
    val fullMotivation: String,
    val portion: String = "",
    val birthDate: String? = null,
    val birthCity: String? = null,
    val birthCountry: String? = null
)
