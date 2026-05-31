package com.example.a1photocatalog.data.repository

import com.example.a1photocatalog.data.api.PicsumApi
import com.example.a1photocatalog.domain.model.Photo
import com.example.a1photocatalog.domain.repository.PhotoRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PhotoRepositoryImpl @Inject constructor(
    private val api: PicsumApi
) : PhotoRepository {

    private var cache: List<Photo>? = null

    override suspend fun getPhotos(): List<Photo> {
        cache?.let { return it }
        return api.getPhotos().map { dto ->
            Photo(
                id = dto.id,
                author = dto.author,
                width = dto.width,
                height = dto.height,
                url = dto.url,
                downloadUrl = dto.downloadUrl,
                thumbnailUrl = "https://picsum.photos/id/${dto.id}/400/300"
            )
        }.also { cache = it }
    }

    override suspend fun getPhotoById(id: String): Photo? =
        (cache ?: getPhotos()).find { it.id == id }
}
