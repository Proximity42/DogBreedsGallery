package com.example.dogbreedsgallery.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsgallery.data.model.BreedEntity
import com.example.dogbreedsgallery.data.repository.BreedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class BreedDetailUiState(
    val breed: BreedEntity? = null,
    val images: List<String> = emptyList(),
    val isLoadingImages: Boolean = false,
    val error: String? = null
)

class BreedDetailViewModel(
    private val repository: BreedRepository,
    private val breedId: Int
) : ViewModel() {

    private val _images = MutableStateFlow<List<String>>(emptyList())
    private val _isLoadingImages = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)

    val uiState: StateFlow<BreedDetailUiState> = combine(
        repository.getBreedById(breedId),
        _images,
        _isLoadingImages,
        _error
    ) { breed, images, loading, error ->
        BreedDetailUiState(
            breed = breed,
            images = images,
            isLoadingImages = loading,
            error = error
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BreedDetailUiState(isLoadingImages = true)
    )

    init {
        loadImages()
    }

    private fun loadImages() {
        viewModelScope.launch {
            _isLoadingImages.value = true
            _error.value = null
            val result = repository.getBreedImages(breedId)
            if (result.isSuccess) {
                val urls = result.getOrDefault(emptyList())
                _images.value = urls
            } else {
                _error.value = "Дополнительные фото недоступны (офлайн)"
            }
            _isLoadingImages.value = false
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val current = uiState.value.breed ?: return@launch
            repository.toggleFavorite(current.id, current.isFavorite)
        }
    }

    class Factory(
        private val repository: BreedRepository,
        private val breedId: Int
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(BreedDetailViewModel::class.java)) {
                return BreedDetailViewModel(repository, breedId) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}