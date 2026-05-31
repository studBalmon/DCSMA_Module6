package com.example.a2laureats.data.repository

import com.example.a2laureats.data.remote.NobelPrizeApiService
import com.example.a2laureats.domain.model.NobelPrizeLaureate
import com.example.a2laureats.domain.repository.FavoritesRepository

class FavoritesRepositoryImpl(
    private val apiService: NobelPrizeApiService
) : FavoritesRepository {

    override suspend fun getFavorites(): List<NobelPrizeLaureate> {
        return apiService.getFavorites().flatMap { prize ->
            if (prize.laureates.isEmpty()) {
                listOf(
                    NobelPrizeLaureate(
                        prizeId = prize.id,
                        laureateId = prize.id.toString(),
                        awardYear = prize.awardYear,
                        category = prize.category,
                        fullName = prize.fullName,
                        motivation = prize.motivation.take(100)
                    )
                )
            } else {
                prize.laureates.map { laureate ->
                    NobelPrizeLaureate(
                        prizeId = prize.id,
                        laureateId = laureate.id.toString(),
                        awardYear = prize.awardYear,
                        category = prize.category,
                        fullName = laureate.fullName,
                        motivation = laureate.motivation.take(100)
                    )
                }
            }
        }
    }

    override suspend fun addFavorite(prizeId: Int) = apiService.addFavorite(prizeId)

    override suspend fun removeFavorite(prizeId: Int) = apiService.removeFavorite(prizeId)

    override suspend fun isFavorite(prizeId: Int): Boolean {
        return apiService.getFavorites().any { it.id == prizeId }
    }
}
