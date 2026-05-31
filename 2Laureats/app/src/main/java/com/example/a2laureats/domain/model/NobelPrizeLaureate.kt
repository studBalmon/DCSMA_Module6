package com.example.a2laureats.domain.model

data class NobelPrizeLaureate(
    val prizeId: Int,
    val laureateId: String,
    val awardYear: String,
    val category: String,
    val fullName: String,
    val motivation: String
)
