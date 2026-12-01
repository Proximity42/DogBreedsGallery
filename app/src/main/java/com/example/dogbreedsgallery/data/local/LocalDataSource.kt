package com.example.dogbreedsgallery.data.local

import com.example.dogbreedsgallery.data.model.BreedEntity
import kotlinx.coroutines.flow.Flow

class LocalDataSource(private val breedDao: BreedDao) {
    fun getAllBreeds(): Flow<List<BreedEntity>> = breedDao.getAllBreeds()

    fun getFavoriteBreeds(): Flow<List<BreedEntity>> = breedDao.getFavoriteBreeds()

    fun getBreedById(id: Int): Flow<BreedEntity?> = breedDao.getBreedById(id)

    fun searchBreeds(query: String): Flow<List<BreedEntity>> = breedDao.searchBreeds(query)

    suspend fun insertBreeds(breeds: List<BreedEntity>) = breedDao.insertBreeds(breeds)

    suspend fun insertBreed(breed: BreedEntity) = breedDao.insertBreed(breed)

    suspend fun setFavorite(id: Int, isFavorite: Boolean) = breedDao.setFavorite(id, isFavorite)

    suspend fun getBreedsCount(): Int = breedDao.getBreedsCount()

    suspend fun clearAll() = breedDao.clearAll()
}