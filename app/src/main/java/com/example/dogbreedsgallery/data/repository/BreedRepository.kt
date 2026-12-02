package com.example.dogbreedsgallery.data.repository

import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.model.BreedDto
import com.example.dogbreedsgallery.data.model.BreedEntity
import com.example.dogbreedsgallery.data.model.toEntity
import com.example.dogbreedsgallery.data.remote.RemoteDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class BreedRepository(
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource
) {
    fun getAllBreeds(): Flow<List<BreedEntity>> = localDataSource.getAllBreeds()

    fun getFavoriteBreeds(): Flow<List<BreedEntity>> = localDataSource.getFavoriteBreeds()

    fun getBreedById(id: Int): Flow<BreedEntity?> = localDataSource.getBreedById(id)

    fun searchBreeds(query: String): Flow<List<BreedEntity>> {
        return if (query.isBlank()) {
            localDataSource.getAllBreeds()
        } else {
            localDataSource.searchBreeds(query)
        }
    }

    suspend fun refreshBreeds(): Result<Unit> {
        return try {
            val remoteBreeds: List<BreedDto> = remoteDataSource.getBreeds(limit = 100)
            val existingFavorites = localDataSource.getAllBreeds().first()
                .filter { it.isFavorite }
                .associateBy { it.id }

            val entities = remoteBreeds.map { dto ->
                dto.toEntity(existingFavorite = existingFavorites.containsKey(dto.id))
            }
            localDataSource.insertBreeds(entities)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun ensureDataLoaded(): Result<Unit> {
        val count = localDataSource.getBreedsCount()
        return if (count == 0) {
            refreshBreeds()
        } else {
            Result.success(Unit)
        }
    }

    suspend fun toggleFavorite(breedId: Int, currentlyFavorite: Boolean) {
        localDataSource.setFavorite(breedId, !currentlyFavorite)
    }

    suspend fun getBreedImages(breedId: Int): Result<List<String>> {
        return try {
            val images = remoteDataSource.getBreedImages(breedId, limit = 15)
            Result.success(images.map { it.url })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}