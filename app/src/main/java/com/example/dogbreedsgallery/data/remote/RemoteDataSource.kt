package com.example.dogbreedsgallery.data.remote

import com.example.dogbreedsgallery.data.model.BreedDto
import com.example.dogbreedsgallery.data.model.ImageSearchDto


class RemoteDataSource(private val api: DogBreedsApiService) {
    suspend fun getBreeds(limit: Int = 100): List<BreedDto> {
        return api.getBreeds()
    }

    suspend fun getBreedImages(breedId: Int, limit: Int = 10): List<ImageSearchDto> {
        return api.getBreedsImages(breedId = breedId, limit = limit)
    }
}