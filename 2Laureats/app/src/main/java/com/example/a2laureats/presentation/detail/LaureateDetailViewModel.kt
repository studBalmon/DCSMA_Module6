package com.example.a2laureats.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2laureats.domain.model.LaureateDetail
import com.example.a2laureats.domain.usecase.GetLaureateDetailUseCase
import com.example.a2laureats.domain.usecase.ToggleFavoriteUseCase
import com.example.a2laureats.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LaureateDetailViewModel(
    private val getLaureateDetailUseCase: GetLaureateDetailUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<LaureateDetail>>(UiState.Loading)
    val uiState: StateFlow<UiState<LaureateDetail>> = _uiState.asStateFlow()

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    private var currentYear: String = ""
    private var currentCategory: String = ""
    private var currentLaureateId: Int = 0

    fun load(year: String, category: String, laureateId: Int) {
        if (currentYear == year && currentCategory == category &&
            currentLaureateId == laureateId && _uiState.value !is UiState.Loading
        ) return
        currentYear = year
        currentCategory = category
        currentLaureateId = laureateId
        fetchDetail()
    }

    fun retry() = fetchDetail()

    private fun fetchDetail() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            runCatching {
                getLaureateDetailUseCase(currentYear, currentCategory, currentLaureateId)
            }.onSuccess { detail ->
                _uiState.value = UiState.Success(detail)
                checkFavorite(detail.prizeId)
            }.onFailure { e ->
                _uiState.value = UiState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }

    private fun checkFavorite(prizeId: Int) {
        viewModelScope.launch {
            runCatching { toggleFavoriteUseCase.isFavorite(prizeId) }
                .onSuccess { _isFavorite.value = it }
        }
    }

    fun toggleFavorite(prizeId: Int) {
        viewModelScope.launch {
            val wasFavorite = _isFavorite.value
            _isFavorite.value = !wasFavorite
            runCatching {
                if (wasFavorite) toggleFavoriteUseCase.remove(prizeId)
                else toggleFavoriteUseCase.add(prizeId)
            }.onFailure {
                _isFavorite.value = wasFavorite
            }
        }
    }
}
