package com.example.a2laureats.domain.repository

import com.example.a2laureats.domain.model.LaureateDetail
import com.example.a2laureats.domain.model.NobelPrizeLaureate

interface NobelPrizeRepository {
    suspend fun getNobelPrizes(year: Int?, categoryCode: String?): List<NobelPrizeLaureate>
    suspend fun getLaureateDetail(year: String, category: String, laureateId: Int): LaureateDetail
}
