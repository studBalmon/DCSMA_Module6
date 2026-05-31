package com.example.a2laureats.domain.usecase

import com.example.a2laureats.domain.repository.FavoritesRepository

class ToggleFavoriteUseCase(private val repository: FavoritesRepository) {
    suspend fun add(prizeId: Int) = repository.addFavorite(prizeId)
    suspend fun remove(prizeId: Int) = repository.removeFavorite(prizeId)
    suspend fun isFavorite(prizeId: Int) = repository.isFavorite(prizeId)
}
