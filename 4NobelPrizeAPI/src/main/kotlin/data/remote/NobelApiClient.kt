package com.example.data.remote

import com.example.domain.model.Laureate
import com.example.domain.model.NobelPrize
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
private data class ApiResponse(val nobelPrizes: List<ApiPrize> = emptyList())

@Serializable
private data class ApiPrize(
    val awardYear: String = "",
    val category: ApiLabel = ApiLabel(),
    val categoryFullName: ApiLabel = ApiLabel(),
    val motivation: ApiLabel? = null,
    val topMotivation: ApiLabel? = null,
    val laureates: List<ApiLaureate> = emptyList()
)

@Serializable
private data class ApiLabel(val en: String = "")

@Serializable
private data class ApiLaureate(
    val id: String = "",
    val knownName: ApiLabel? = null,
    val fullName: ApiLabel? = null,
    val portion: String = "1",
    val motivation: ApiLabel? = null,
    val links: List<ApiLink> = emptyList()
)

@Serializable
private data class ApiLink(val rel: String = "", val href: String = "")

class NobelApiClient(private val client: HttpClient) {

    suspend fun fetchPrizes(limit: Int = 100, offset: Int = 0): List<NobelPrize> {
        val response: ApiResponse = client.get("https://api.nobelprize.org/2.1/nobelPrizes") {
            parameter("limit", limit)
            parameter("offset", offset)
            parameter("sort", "desc")
        }.body()

        return response.nobelPrizes.map { prize ->
            NobelPrize(
                awardYear = prize.awardYear,
                category = prize.category.en,
                fullName = prize.categoryFullName.en,
                motivation = prize.topMotivation?.en ?: prize.motivation?.en ?: "",
                laureates = prize.laureates.map { l ->
                    Laureate(
                        fullName = l.fullName?.en ?: l.knownName?.en ?: "Organization",
                        portion = l.portion,
                        motivation = l.motivation?.en ?: ""
                    )
                }
            )
        }
    }
}
