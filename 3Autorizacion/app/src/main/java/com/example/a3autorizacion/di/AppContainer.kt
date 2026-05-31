package com.example.a3autorizacion.di

import android.content.Context
import com.example.a3autorizacion.data.local.TokenDataStore
import com.example.a3autorizacion.data.remote.api.AuthApi
import com.example.a3autorizacion.data.remote.api.UsersApi
import com.example.a3autorizacion.data.remote.buildHttpClient
import com.example.a3autorizacion.data.repository.AuthRepositoryImpl
import com.example.a3autorizacion.data.repository.UsersRepositoryImpl
import com.example.a3autorizacion.domain.repository.AuthRepository
import com.example.a3autorizacion.domain.repository.UsersRepository
import com.example.a3autorizacion.domain.usecase.GetUserDetailUseCase
import com.example.a3autorizacion.domain.usecase.GetUsersUseCase
import com.example.a3autorizacion.domain.usecase.LoginUseCase
import com.example.a3autorizacion.domain.usecase.LogoutUseCase

class AppContainer(context: Context) {
    private val httpClient = buildHttpClient()
    val tokenDataStore = TokenDataStore(context)

    private val authApi = AuthApi(httpClient)
    private val usersApi = UsersApi(httpClient)

    val authRepository: AuthRepository = AuthRepositoryImpl(authApi, tokenDataStore)
    private val usersRepository: UsersRepository = UsersRepositoryImpl(usersApi, tokenDataStore)

    val loginUseCase = LoginUseCase(authRepository)
    val logoutUseCase = LogoutUseCase(authRepository)
    val getUsersUseCase = GetUsersUseCase(usersRepository)
    val getUserDetailUseCase = GetUserDetailUseCase(usersRepository)
}
