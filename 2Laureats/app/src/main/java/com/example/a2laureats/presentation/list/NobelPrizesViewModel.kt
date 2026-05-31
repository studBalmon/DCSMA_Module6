package com.example.a2laureats.presentation.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2laureats.domain.model.NobelCategory
import com.example.a2laureats.domain.model.NobelPrizeLaureate
import com.example.a2laureats.domain.repository.AuthRepository
import com.example.a2laureats.domain.usecase.GetNobelPrizesUseCase
import com.example.a2laureats.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NobelPrizesViewModel(
    private val getNobelPrizesUseCase: GetNobelPrizesUseCase,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<NobelPrizeLaureate>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<NobelPrizeLaureate>>> = _uiState.asStateFlow()

    var selectedYear: Int? by mutableStateOf(null)
        private set
    var selectedCategory: NobelCategory by mutableStateOf(NobelCategory.ALL)
        private set

    init { loadPrizes() }

    fun loadPrizes() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            runCatching {
                getNobelPrizesUseCase(
                    year = selectedYear,
                    categoryCode = selectedCategory.apiCode.takeIf { it.isNotEmpty() }
                )
            }.onSuccess { prizes ->
                _uiState.value = UiState.Success(prizes)
            }.onFailure { e ->
                _uiState.value = UiState.Error(e.message ?: "Неизвестная ошибка")
            }
        }
    }

    fun onYearChanged(year: Int?) {
        selectedYear = year
        loadPrizes()
    }

    fun onCategoryChanged(category: NobelCategory) {
        selectedCategory = category
        loadPrizes()
    }

    fun logout() = authRepository.logout()
}
