package com.example.data.repository

import com.example.data.db.DatabaseFactory.dbQuery
import com.example.data.db.UsersTable
import com.example.domain.model.User
import com.example.domain.repository.UserRepository
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll

class UserRepositoryImpl : UserRepository {

    private fun ResultRow.toUser() = User(
        id = this[UsersTable.id],
        username = this[UsersTable.username],
        passwordHash = this[UsersTable.passwordHash],
        role = this[UsersTable.role]
    )

    override suspend fun findByUsername(username: String): User? = dbQuery {
        UsersTable.selectAll().where { UsersTable.username eq username }
            .singleOrNull()?.toUser()
    }

    override suspend fun create(username: String, passwordHash: String, role: String): User = dbQuery {
        val id = UsersTable.insert {
            it[UsersTable.username] = username
            it[UsersTable.passwordHash] = passwordHash
            it[UsersTable.role] = role
        }[UsersTable.id]
        User(id = id, username = username, passwordHash = passwordHash, role = role)
    }

    override suspend fun findById(id: Int): User? = dbQuery {
        UsersTable.selectAll().where { UsersTable.id eq id }
            .singleOrNull()?.toUser()
    }
}
