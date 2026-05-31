package com.example.domain.repository

import com.example.domain.model.NobelPrize

interface PrizeRepository {
    suspend fun getAll(): List<NobelPrize>
    suspend fun getByYearAndCategory(year: String, category: String): NobelPrize?
    suspend fun save(prize: NobelPrize): NobelPrize
    suspend fun exists(year: String, category: String): Boolean
    suspend fun deleteAll()
}
