package com.example.a2laureats.di

import com.example.a2laureats.data.local.TokenStorage
import com.example.a2laureats.data.remote.NobelPrizeApiService
import com.example.a2laureats.data.repository.AuthRepositoryImpl
import com.example.a2laureats.data.repository.FavoritesRepositoryImpl
import com.example.a2laureats.data.repository.NobelPrizeRepositoryImpl
import com.example.a2laureats.domain.repository.AuthRepository
import com.example.a2laureats.domain.repository.FavoritesRepository
import com.example.a2laureats.domain.repository.NobelPrizeRepository
import com.example.a2laureats.domain.usecase.GetFavoritesUseCase
import com.example.a2laureats.domain.usecase.GetLaureateDetailUseCase
import com.example.a2laureats.domain.usecase.GetNobelPrizesUseCase
import com.example.a2laureats.domain.usecase.LoginUseCase
import com.example.a2laureats.domain.usecase.ToggleFavoriteUseCase
import com.example.a2laureats.presentation.auth.LoginViewModel
import com.example.a2laureats.presentation.detail.LaureateDetailViewModel
import com.example.a2laureats.presentation.favorites.FavoritesViewModel
import com.example.a2laureats.presentation.list.NobelPrizesViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

private const val BASE_URL = "http://10.0.2.2:8080/"

val appModule = module {

    single { TokenStorage(androidContext()) }

    single {
        val tokenStorage: TokenStorage = get()

        HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
            install(Logging) {
                level = LogLevel.BODY
            }
            defaultRequest {
                url(BASE_URL)
                val token = tokenStorage.getToken()
                if (token != null) {
                    headers.append("Authorization", "Bearer $token")
                }
            }
        }
    }

    single { NobelPrizeApiService(get()) }

    single<NobelPrizeRepository> { NobelPrizeRepositoryImpl(get()) }
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<FavoritesRepository> { FavoritesRepositoryImpl(get()) }

    single { GetNobelPrizesUseCase(get()) }
    single { GetLaureateDetailUseCase(get()) }
    single { LoginUseCase(get()) }
    single { GetFavoritesUseCase(get()) }
    single { ToggleFavoriteUseCase(get()) }

    viewModel { NobelPrizesViewModel(get(), get()) }
    viewModel { LaureateDetailViewModel(get(), get()) }
    viewModel { LoginViewModel(get(), get()) }
    viewModel { FavoritesViewModel(get(), get()) }
}
