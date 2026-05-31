package com.example.a1photocatalog.domain.repository

import com.example.a1photocatalog.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
    suspend fun getPhotoById(id: String): Photo?
}
