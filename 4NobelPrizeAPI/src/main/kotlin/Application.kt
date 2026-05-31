package com.example

import at.favre.lib.crypto.bcrypt.BCrypt
import com.example.data.db.DatabaseFactory
import com.example.data.remote.NobelApiClient
import com.example.data.repository.PrizeRepositoryImpl
import com.example.data.repository.UserPrizeRepositoryImpl
import com.example.data.repository.UserRepositoryImpl
import com.example.infrastructure.plugins.*
import com.example.presentation.routing.authRoutes
import com.example.presentation.routing.prizeRoutes
import com.example.presentation.routing.userRoutes
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.swagger.*
import io.ktor.server.routing.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json

fun Application.module() {
    val jdbcUrl = environment.config.property("db.jdbcUrl").getString()
    val dbUser = environment.config.property("db.user").getString()
    val dbPassword = environment.config.property("db.password").getString()
    DatabaseFactory.init(jdbcUrl, dbUser, dbPassword)

    val userRepo = UserRepositoryImpl()
    val prizeRepo = PrizeRepositoryImpl()
    val userPrizeRepo = UserPrizeRepositoryImpl()

    val httpClient = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }
    val nobelApiClient = NobelApiClient(httpClient)

    configureSerialization()
    configureLogging()
    configureSecurity()
    configureStatusPages()

    runBlocking {
        if (userRepo.findByUsername("admin") == null) {
            val hash = BCrypt.withDefaults().hashToString(12, "admin123".toCharArray())
            userRepo.create("admin", hash, "admin")
        }
    }

    routing {
        swaggerUI(path = "swagger", swaggerFile = "openapi/documentation.yaml")
        authRoutes(userRepo)
        prizeRoutes(prizeRepo, nobelApiClient)
        userRoutes(userRepo, userPrizeRepo, prizeRepo)
    }
}
