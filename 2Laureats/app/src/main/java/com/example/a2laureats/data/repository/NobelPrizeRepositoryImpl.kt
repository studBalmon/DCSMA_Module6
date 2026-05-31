package com.example.a2laureats.data.repository

import com.example.a2laureats.data.remote.NobelPrizeApiService
import com.example.a2laureats.domain.model.LaureateDetail
import com.example.a2laureats.domain.model.NobelPrizeLaureate
import com.example.a2laureats.domain.repository.NobelPrizeRepository

class NobelPrizeRepositoryImpl(
    private val apiService: NobelPrizeApiService
) : NobelPrizeRepository {

    override suspend fun getNobelPrizes(year: Int?, categoryCode: String?): List<NobelPrizeLaureate> {
        val prizes = apiService.getPrizes()
        return prizes
            .filter { prize -> year == null || prize.awardYear == year.toString() }
            .filter { prize -> categoryCode.isNullOrEmpty() || prize.category == categoryCode }
            .flatMap { prize ->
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

    override suspend fun getLaureateDetail(year: String, category: String, laureateId: Int): LaureateDetail {
        val prize = apiService.getPrize(year, category)
        val laureate = prize.laureates.find { it.id == laureateId }
            ?: prize.laureates.firstOrNull()
            ?: throw Exception("Лауреат не найден")

        return LaureateDetail(
            id = laureate.id.toString(),
            prizeId = prize.id,
            fullName = laureate.fullName,
            awardYear = prize.awardYear,
            category = prize.category,
            fullMotivation = laureate.motivation,
            portion = laureate.portion
        )
    }
}
