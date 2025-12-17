package com.example.music_epic.features.home.data.model

import com.example.music_epic.features.home.domain.model.Album
import com.example.music_epic.features.home.domain.model.Artist
import com.example.music_epic.features.home.domain.model.Track
import com.google.gson.annotations.SerializedName

// --- WRAPPER GENÉRICO PARA LA RESPUESTA DE DEEZER ---
// Soluciona el error "Type inference failed" al ser explícito con <T>
data class DeezerResponse<T>(
    @SerializedName("data") val data: List<T>
)

// --- DTOs (Data Transfer Objects) ---

data class AlbumDto(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("cover_medium") val coverMedium: String,
    @SerializedName("artist") val artist: ArtistDto?
) {
    fun toDomain() = Album(
        id = id.toString(), // Convertimos Long a String aquí
        title = title,
        coverUrl = coverMedium,
        artistName = artist?.name ?: "Desconocido"
    )
}

data class TrackDto(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("artist") val artist: ArtistDto,
    @SerializedName("album") val album: AlbumDto?
) {
    fun toDomain() = Track(
        id = id.toString(),
        title = title,
        artistName = artist.name,
        coverUrl = album?.coverMedium ?: ""
    )
}

data class ArtistDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("picture_medium") val pictureMedium: String?
) {
    fun toDomain() = Artist(
        id = id.toString(),
        name = name,
        imageUrl = pictureMedium ?: ""
    )
}

// Reutilizamos este DTO para el Home y el Onboarding
data class GenreDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String
)