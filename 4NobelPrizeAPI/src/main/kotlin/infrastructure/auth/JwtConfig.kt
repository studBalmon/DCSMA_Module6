package com.example.infrastructure.auth

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

object JwtConfig {
    private const val ISSUER = "nobel-prize-api"
    private const val AUDIENCE = "nobel-prize-client"
    const val CLAIM_USER_ID = "userId"
    const val CLAIM_ROLE = "role"
    private val EXPIRY_MS = 30 * 60 * 1000L // 30 minutes

    // ≥32 characters
    private val SECRET = System.getenv("JWT_SECRET") ?: "nobel-prize-api-secret-key-12345678"

    val algorithm: Algorithm = Algorithm.HMAC256(SECRET)
    val issuer: String = ISSUER
    val audience: String = AUDIENCE

    fun generateToken(userId: Int, role: String): String = JWT.create()
        .withIssuer(ISSUER)
        .withAudience(AUDIENCE)
        .withClaim(CLAIM_USER_ID, userId)
        .withClaim(CLAIM_ROLE, role)
        .withExpiresAt(Date(System.currentTimeMillis() + EXPIRY_MS))
        .sign(algorithm)
}
