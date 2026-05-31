package com.example.infrastructure.plugins

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.example.infrastructure.auth.JwtConfig
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

fun Application.configureSecurity() {
    install(Authentication) {
        jwt("jwt-auth") {
            realm = "Nobel Prize API"
            verifier(
                JWT.require(JwtConfig.algorithm)
                    .withIssuer(JwtConfig.issuer)
                    .withAudience(JwtConfig.audience)
                    .build()
            )
            validate { credential ->
                val userId = credential.payload.getClaim(JwtConfig.CLAIM_USER_ID).asInt()
                if (userId != null) JWTPrincipal(credential.payload) else null
            }
        }
    }
}
