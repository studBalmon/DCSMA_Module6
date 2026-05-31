package com.example.a1photocatalog.domain.usecase

import com.example.a1photocatalog.domain.model.Photo
import com.example.a1photocatalog.domain.repository.PhotoRepository
import javax.inject.Inject

class GetPhotoByIdUseCase @Inject constructor(
    private val repository: PhotoRepository
) {
    suspend operator fun invoke(id: String): Photo? = repository.getPhotoById(id)
}
