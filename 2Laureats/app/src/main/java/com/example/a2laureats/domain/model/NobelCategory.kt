package com.example.a2laureats.domain.model

enum class NobelCategory(
    val apiCode: String,
    val displayName: String
) {
    ALL("", "Все категории"),
    PHYSICS("Physics", "Физика"),
    CHEMISTRY("Chemistry", "Химия"),
    MEDICINE("Medicine", "Медицина"),
    LITERATURE("Literature", "Литература"),
    PEACE("Peace", "Мир"),
    ECONOMICS("Economic Sciences", "Экономика")
}
