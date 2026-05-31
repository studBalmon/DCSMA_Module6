package com.example.data.repository

import com.example.data.db.DatabaseFactory.dbQuery
import com.example.data.db.LaureatesTable
import com.example.data.db.PrizesTable
import com.example.domain.model.Laureate
import com.example.domain.model.NobelPrize
import com.example.domain.repository.PrizeRepository
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq

class PrizeRepositoryImpl : PrizeRepository {

    private fun ResultRow.toLaureate() = Laureate(
        id = this[LaureatesTable.id],
        fullName = this[LaureatesTable.fullName],
        portion = this[LaureatesTable.portion],
        motivation = this[LaureatesTable.motivation],
        portraitUrl = this[LaureatesTable.portraitUrl]
    )

    private fun toNobelPrize(row: ResultRow, laureates: List<Laureate>) = NobelPrize(
        id = row[PrizesTable.id],
        awardYear = row[PrizesTable.awardYear],
        category = row[PrizesTable.category],
        fullName = row[PrizesTable.fullName],
        motivation = row[PrizesTable.motivation],
        detailLink = row[PrizesTable.detailLink],
        laureates = laureates
    )

    override suspend fun getAll(): List<NobelPrize> = dbQuery {
        val laureatesByPrize = LaureatesTable.selectAll()
            .groupBy({ it[LaureatesTable.prizeId] }, { it.toLaureate() })

        PrizesTable.selectAll().map { row ->
            toNobelPrize(row, laureatesByPrize[row[PrizesTable.id]] ?: emptyList())
        }
    }

    override suspend fun getByYearAndCategory(year: String, category: String): NobelPrize? = dbQuery {
        val prizeRow = PrizesTable.selectAll()
            .where { (PrizesTable.awardYear eq year) and (PrizesTable.category eq category) }
            .singleOrNull() ?: return@dbQuery null

        val prizeId = prizeRow[PrizesTable.id]
        val laureates = LaureatesTable.selectAll()
            .where { LaureatesTable.prizeId eq prizeId }
            .map { it.toLaureate() }

        toNobelPrize(prizeRow, laureates)
    }

    override suspend fun save(prize: NobelPrize): NobelPrize = dbQuery {
        val prizeId = PrizesTable.insert {
            it[awardYear] = prize.awardYear
            it[category] = prize.category
            it[fullName] = prize.fullName
            it[motivation] = prize.motivation
            it[detailLink] = prize.detailLink
        }[PrizesTable.id]

        val savedLaureates = prize.laureates.map { laureate ->
            val lid = LaureatesTable.insert {
                it[LaureatesTable.prizeId] = prizeId
                it[fullName] = laureate.fullName
                it[portion] = laureate.portion
                it[motivation] = laureate.motivation
                it[portraitUrl] = laureate.portraitUrl
            }[LaureatesTable.id]
            laureate.copy(id = lid)
        }

        prize.copy(id = prizeId, laureates = savedLaureates)
    }

    override suspend fun deleteAll() = dbQuery {
        LaureatesTable.deleteAll()
        PrizesTable.deleteAll()
        Unit
    }

    override suspend fun exists(year: String, category: String): Boolean = dbQuery {
        PrizesTable.selectAll()
            .where { (PrizesTable.awardYear eq year) and (PrizesTable.category eq category) }
            .count() > 0
    }
}
