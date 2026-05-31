package com.example.a2laureats.domain.repository

import com.example.a2laureats.domain.model.NobelPrizeLaureate

interface FavoritesRepository {
    suspend fun getFavorites(): List<NobelPrizeLaureate>
    suspend fun addFavorite(prizeId: Int)
    suspend fun removeFavorite(prizeId: Int)
    suspend fun isFavorite(prizeId: Int): Boolean
}
