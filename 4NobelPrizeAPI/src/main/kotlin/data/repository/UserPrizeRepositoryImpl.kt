package com.example.data.repository

import com.example.data.db.DatabaseFactory.dbQuery
import com.example.data.db.LaureatesTable
import com.example.data.db.PrizesTable
import com.example.data.db.UserPrizesTable
import com.example.domain.model.Laureate
import com.example.domain.model.NobelPrize
import com.example.domain.repository.UserPrizeRepository
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.time.Instant

class UserPrizeRepositoryImpl : UserPrizeRepository {

    override suspend fun getFavorites(userId: Int): List<NobelPrize> = dbQuery {
        val prizeIds = UserPrizesTable.selectAll()
            .where { UserPrizesTable.userId eq userId }
            .map { it[UserPrizesTable.prizeId] }

        if (prizeIds.isEmpty()) return@dbQuery emptyList()

        val laureatesByPrize = LaureatesTable.selectAll()
            .where { LaureatesTable.prizeId inList prizeIds }
            .groupBy({ it[LaureatesTable.prizeId] }) { row ->
                Laureate(
                    id = row[LaureatesTable.id],
                    fullName = row[LaureatesTable.fullName],
                    portion = row[LaureatesTable.portion],
                    motivation = row[LaureatesTable.motivation],
                    portraitUrl = row[LaureatesTable.portraitUrl]
                )
            }

        PrizesTable.selectAll()
            .where { PrizesTable.id inList prizeIds }
            .map { row ->
                NobelPrize(
                    id = row[PrizesTable.id],
                    awardYear = row[PrizesTable.awardYear],
                    category = row[PrizesTable.category],
                    fullName = row[PrizesTable.fullName],
                    motivation = row[PrizesTable.motivation],
                    detailLink = row[PrizesTable.detailLink],
                    laureates = laureatesByPrize[row[PrizesTable.id]] ?: emptyList()
                )
            }
    }

    override suspend fun addFavorite(userId: Int, prizeId: Int) = dbQuery {
        UserPrizesTable.insertIgnore {
            it[UserPrizesTable.userId] = userId
            it[UserPrizesTable.prizeId] = prizeId
            it[addedAt] = Instant.now()
        }
        Unit
    }

    override suspend fun removeFavorite(userId: Int, prizeId: Int) = dbQuery {
        UserPrizesTable.deleteWhere {
            (UserPrizesTable.userId eq userId) and (UserPrizesTable.prizeId eq prizeId)
        }
        Unit
    }

    override suspend fun isFavorite(userId: Int, prizeId: Int): Boolean = dbQuery {
        UserPrizesTable.selectAll()
            .where { (UserPrizesTable.userId eq userId) and (UserPrizesTable.prizeId eq prizeId) }
            .count() > 0
    }
}
