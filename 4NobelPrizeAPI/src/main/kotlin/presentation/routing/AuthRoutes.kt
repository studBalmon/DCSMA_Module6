package com.example.presentation.routing

import at.favre.lib.crypto.bcrypt.BCrypt
import com.example.domain.repository.UserRepository
import com.example.infrastructure.auth.JwtConfig
import com.example.presentation.dto.LoginRequest
import com.example.presentation.dto.LoginResponse
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.authRoutes(userRepository: UserRepository) {
    route("/auth") {
        post("/login") {
            val req = call.receive<LoginRequest>()
            val user = userRepository.findByUsername(req.username)
                ?: return@post call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid credentials"))

            val valid = BCrypt.verifyer().verify(req.password.toCharArray(), user.passwordHash).verified
            if (!valid) return@post call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid credentials"))

            val token = JwtConfig.generateToken(user.id, user.role)
            call.respond(LoginResponse(token))
        }
    }
}
