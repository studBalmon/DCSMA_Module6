package com.example.presentation.routing

import com.example.domain.repository.PrizeRepository
import com.example.domain.repository.UserRepository
import com.example.domain.repository.UserPrizeRepository
import com.example.infrastructure.auth.JwtConfig
import com.example.presentation.dto.UserResponse
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes(
    userRepository: UserRepository,
    userPrizeRepository: UserPrizeRepository,
    prizeRepository: PrizeRepository
) {
    authenticate("jwt-auth") {
        route("/users/me") {
            get {
                val principal = call.principal<JWTPrincipal>()!!
                val userId = principal.payload.getClaim(JwtConfig.CLAIM_USER_ID).asInt()
                val user = userRepository.findById(userId)
                    ?: return@get call.respond(HttpStatusCode.NotFound)
                call.respond(UserResponse(user.id, user.username, user.role))
            }

            get("/prizes") {
                val principal = call.principal<JWTPrincipal>()!!
                val userId = principal.payload.getClaim(JwtConfig.CLAIM_USER_ID).asInt()
                call.respond(userPrizeRepository.getFavorites(userId))
            }

            post("/prizes/{prizeId}") {
                val principal = call.principal<JWTPrincipal>()!!
                val userId = principal.payload.getClaim(JwtConfig.CLAIM_USER_ID).asInt()
                val prizeId = call.parameters["prizeId"]?.toIntOrNull()
                    ?: return@post call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid prizeId"))

                prizeRepository.getAll().find { it.id == prizeId }
                    ?: return@post call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found"))

                userPrizeRepository.addFavorite(userId, prizeId)
                call.respond(HttpStatusCode.Created, mapOf("message" to "Added to favorites"))
            }

            delete("/prizes/{prizeId}") {
                val principal = call.principal<JWTPrincipal>()!!
                val userId = principal.payload.getClaim(JwtConfig.CLAIM_USER_ID).asInt()
                val prizeId = call.parameters["prizeId"]?.toIntOrNull()
                    ?: return@delete call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid prizeId"))

                userPrizeRepository.removeFavorite(userId, prizeId)
                call.respond(HttpStatusCode.OK, mapOf("message" to "Removed from favorites"))
            }
        }
    }
}
