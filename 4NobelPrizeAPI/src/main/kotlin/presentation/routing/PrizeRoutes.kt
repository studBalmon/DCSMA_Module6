package com.example.presentation.routing

import com.example.data.remote.NobelApiClient
import com.example.domain.repository.PrizeRepository
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.prizeRoutes(prizeRepository: PrizeRepository, nobelApiClient: NobelApiClient) {
    authenticate("jwt-auth") {
        route("/prizes") {
            get {
                val refresh = call.request.queryParameters["refresh"] == "true"
                val prizes = prizeRepository.getAll()

                if (prizes.isEmpty() || refresh) {
                    if (refresh) prizeRepository.deleteAll()
                    val fetched = nobelApiClient.fetchPrizes(limit = 700)
                    fetched.forEach { prize ->
                        if (!prizeRepository.exists(prize.awardYear, prize.category)) {
                            prizeRepository.save(prize)
                        }
                    }
                    call.respond(prizeRepository.getAll())
                } else {
                    call.respond(prizes)
                }
            }

            get("/{year}/{category}") {
                val year = call.parameters["year"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                val category = call.parameters["category"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                val prize = prizeRepository.getByYearAndCategory(year, category)
                    ?: return@get call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found"))
                call.respond(prize)
            }

            get("/{year}/{category}/laureates") {
                val year = call.parameters["year"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                val category = call.parameters["category"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                val prize = prizeRepository.getByYearAndCategory(year, category)
                    ?: return@get call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found"))
                call.respond(prize.laureates)
            }
        }
    }
}
