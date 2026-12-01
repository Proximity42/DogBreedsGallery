package com.example.dogbreedsgallery.data.remote

import com.example.dogbreedsgallery.data.model.BreedDto
import com.example.dogbreedsgallery.data.model.ImageSearchDto
import retrofit2.http.GET
import retrofit2.http.Query


interface DogBreedsApiService {
    @GET("breeds")
    suspend fun getBreeds(
        @Query("limit") limit: Int = 100,
        @Query("page") page: Int = 0
    ): List<BreedDto>

    @GET("images/search")
    suspend fun getBreedsImages(
        @Query("breed_id") breedId: Int,
        @Query("limit") limit: Int = 10
    ): List<ImageSearchDto>
}