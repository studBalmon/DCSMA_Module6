package com.example.a1photocatalog.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a1photocatalog.domain.model.Photo
import com.example.a1photocatalog.domain.usecase.GetPhotoByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface PhotoDetailUiState {
    data object Loading : PhotoDetailUiState
    data class Success(val photo: Photo) : PhotoDetailUiState
    data class Error(val message: String) : PhotoDetailUiState
}

@HiltViewModel
class PhotoDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getPhotoByIdUseCase: GetPhotoByIdUseCase
) : ViewModel() {

    private val photoId: String = checkNotNull(savedStateHandle["photoId"])

    private val _uiState = MutableStateFlow<PhotoDetailUiState>(PhotoDetailUiState.Loading)
    val uiState: StateFlow<PhotoDetailUiState> = _uiState

    init {
        loadPhoto()
    }

    fun loadPhoto() {
        viewModelScope.launch {
            _uiState.value = PhotoDetailUiState.Loading
            runCatching { getPhotoByIdUseCase(photoId) }
                .onSuccess { photo ->
                    _uiState.value = if (photo != null)
                        PhotoDetailUiState.Success(photo)
                    else
                        PhotoDetailUiState.Error("Фото не найдено")
                }
                .onFailure { _uiState.value = PhotoDetailUiState.Error(it.message ?: "Ошибка загрузки") }
        }
    }
}
