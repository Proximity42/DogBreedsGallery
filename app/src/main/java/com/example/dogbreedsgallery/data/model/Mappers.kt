package com.example.dogbreedsgallery.data.model

fun BreedDto.ToEntity(existingFavorite: Boolean = false): BreedEntity {
    return BreedEntity(
        id = id,
        name = name,
        temperament = temperament,
        origin = origin,
        lifeSpan = lifeSpan,
        description = description,
        imageUrl = image?.url,
        isFavorite = existingFavorite
    )
}