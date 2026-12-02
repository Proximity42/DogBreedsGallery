package com.example.dogbreedsgallery.di

import android.content.Context
import com.example.dogbreedsgallery.data.local.AppDatabase
import com.example.dogbreedsgallery.data.local.LocalDataSource
import com.example.dogbreedsgallery.data.remote.NetworkModule
import com.example.dogbreedsgallery.data.remote.RemoteDataSource
import com.example.dogbreedsgallery.data.repository.BreedRepository


object AppDependencies {

    @Volatile
    private var repository: BreedRepository? = null

    fun getRepository(context: Context): BreedRepository {
        return repository ?: synchronized(this) {
            repository ?: createRepository(context).also { repository = it }
        }
    }

    private fun createRepository(context: Context): BreedRepository {
        val database = AppDatabase.getInstance(context)
        val localDataSource = LocalDataSource(database.breedDao())
        val remoteDataSource = RemoteDataSource(NetworkModule.dogBreedsApiService)
        return BreedRepository(localDataSource, remoteDataSource)
    }

    fun clear() {
        repository = null
    }
}