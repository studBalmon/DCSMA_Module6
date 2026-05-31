package com.example.domain.repository

import com.example.domain.model.NobelPrize

interface UserPrizeRepository {
    suspend fun getFavorites(userId: Int): List<NobelPrize>
    suspend fun addFavorite(userId: Int, prizeId: Int)
    suspend fun removeFavorite(userId: Int, prizeId: Int)
    suspend fun isFavorite(userId: Int, prizeId: Int): Boolean
}
