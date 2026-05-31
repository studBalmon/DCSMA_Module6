package com.example.a2laureats.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2laureats.domain.model.NobelPrizeLaureate
import com.example.a2laureats.domain.repository.AuthRepository
import com.example.a2laureats.domain.usecase.GetFavoritesUseCase
import com.example.a2laureats.domain.usecase.ToggleFavoriteUseCase
import com.example.a2laureats.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<NobelPrizeLaureate>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<NobelPrizeLaureate>>> = _uiState.asStateFlow()

    init { load() }

    fun load() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            runCatching { getFavoritesUseCase() }
                .onSuccess { _uiState.value = UiState.Success(it) }
                .onFailure { _uiState.value = UiState.Error(it.message ?: "Ошибка загрузки") }
        }
    }

    fun logout() = authRepository.logout()
}
