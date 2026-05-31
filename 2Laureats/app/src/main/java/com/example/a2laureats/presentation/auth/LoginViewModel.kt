package com.example.a2laureats.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2laureats.domain.repository.AuthRepository
import com.example.a2laureats.domain.usecase.LoginUseCase
import com.example.a2laureats.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Unit>?>(null)
    val uiState: StateFlow<UiState<Unit>?> = _uiState.asStateFlow()

    val isAlreadyLoggedIn: Boolean get() = authRepository.isLoggedIn()

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            _uiState.value = UiState.Error("Введите логин и пароль")
            return
        }
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            runCatching { loginUseCase(username, password) }
                .onSuccess { _uiState.value = UiState.Success(Unit) }
                .onFailure { _uiState.value = UiState.Error("Неверный логин или пароль") }
        }
    }

    fun resetState() {
        _uiState.value = null
    }
}
