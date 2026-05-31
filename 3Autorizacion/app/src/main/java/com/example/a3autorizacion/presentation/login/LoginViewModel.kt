package com.example.a3autorizacion.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.a3autorizacion.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)

class LoginViewModel(private val loginUseCase: LoginUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChange(value: String) {
        _uiState.value = _uiState.value.copy(username = value, error = null)
    }

    fun onPasswordChange(value: String) {
        _uiState.value = _uiState.value.copy(password = value, error = null)
    }

    fun login() {
        val state = _uiState.value
        if (state.username.isBlank() || state.password.isBlank()) {
            _uiState.value = state.copy(error = "Введите логин и пароль")
            return
        }
        viewModelScope.launch {
            _uiState.value = state.copy(isLoading = true, error = null)
            loginUseCase(state.username.trim(), state.password)
                .onSuccess { _uiState.value = _uiState.value.copy(isLoading = false, isSuccess = true) }
                .onFailure { e ->
                    val message = when {
                        e.message?.contains("401") == true ||
                        e.message?.contains("400") == true -> "Неверные данные"
                        e.message?.contains("Unable to resolve host") == true ||
                        e.message?.contains("failed to connect") == true -> "Нет соединения"
                        else -> "Ошибка: ${e.message}"
                    }
                    _uiState.value = _uiState.value.copy(isLoading = false, error = message)
                }
        }
    }

    companion object {
        fun factory(loginUseCase: LoginUseCase): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    LoginViewModel(loginUseCase) as T
            }
    }
}
