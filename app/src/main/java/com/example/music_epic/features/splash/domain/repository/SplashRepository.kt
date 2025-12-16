package com.example.music_epic.features.splash.domain.repository

import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.splash.data.model.GenreDto

interface SplashRepository {
    // Obtener géneros de internet
    suspend fun getDeezerGenres(): Resource<List<GenreDto>>

    // Guardar los datos del usuario localmente
    suspend fun saveUserPreferences(nickname: String, favoriteGenreIds: List<Long>)

    // Verificar si ya existe un usuario (para saltar el splash si ya entró antes)
    suspend fun isUserRegistered(): Boolean
}