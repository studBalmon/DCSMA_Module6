package com.example.a2laureats.domain.usecase

import com.example.a2laureats.domain.model.NobelPrizeLaureate
import com.example.a2laureats.domain.repository.NobelPrizeRepository

class GetNobelPrizesUseCase(private val repository: NobelPrizeRepository) {
    suspend operator fun invoke(year: Int?, categoryCode: String?): List<NobelPrizeLaureate> =
        repository.getNobelPrizes(year, categoryCode)
}
