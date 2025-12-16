package com.example.music_epic.features.splash.data.model

import com.google.gson.annotations.SerializedName

// Respuesta completa de Deezer
data class GenreResponse(
    @SerializedName("data")
    val data: List<GenreDto>
)

// Cada género individual
data class GenreDto(
    @SerializedName("id")
    val id: Long,
    @SerializedName("name")
    val name: String,
    @SerializedName("picture_medium") // Usamos la imagen mediana para el grid
    val picture: String?
)