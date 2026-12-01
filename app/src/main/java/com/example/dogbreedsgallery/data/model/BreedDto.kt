package com.example.dogbreedsgallery.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass


@JsonClass(generateAdapter = true)
data class BreedDto(
    val id: Int,
    val name: String,
    val temperament: String? = null,
    val origin: String? = null,
    @param:Json(name = "life_span") val lifeSpan: String? = null,
    val description: String? = null,
    val image: BreedImageDto? = null
)

@JsonClass(generateAdapter = true)
data class BreedImageDto(
    val id: String? = null,
    val url: String? = null
)

@JsonClass(generateAdapter = true)
data class ImageSearchDto(
    val id: String,
    val url: String,
    val width: Int? = null,
    val height: Int? = null
)