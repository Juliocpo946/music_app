package com.example.music_epic.features.splash.data.model

import com.google.gson.annotations.SerializedName

data class GenreDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("picture") val picture: String? = null
)