package com.example.a2laureats.domain.usecase

import com.example.a2laureats.domain.model.NobelPrizeLaureate
import com.example.a2laureats.domain.repository.FavoritesRepository

class GetFavoritesUseCase(private val repository: FavoritesRepository) {
    suspend operator fun invoke(): List<NobelPrizeLaureate> = repository.getFavorites()
}
