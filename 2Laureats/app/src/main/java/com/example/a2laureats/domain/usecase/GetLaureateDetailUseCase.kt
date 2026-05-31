package com.example.a2laureats.domain.usecase

import com.example.a2laureats.domain.model.LaureateDetail
import com.example.a2laureats.domain.repository.NobelPrizeRepository

class GetLaureateDetailUseCase(private val repository: NobelPrizeRepository) {
    suspend operator fun invoke(year: String, category: String, laureateId: Int): LaureateDetail =
        repository.getLaureateDetail(year, category, laureateId)
}
