package com.example.music_epic.features.splash.data.repository

import android.content.SharedPreferences
import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.splash.data.model.GenreDto
import com.example.music_epic.features.splash.data.remote.SplashApi
import com.example.music_epic.features.splash.domain.repository.SplashRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SplashRepositoryImpl @Inject constructor(
    private val api: SplashApi,
    private val prefs: SharedPreferences
) : SplashRepository {

    override suspend fun getDeezerGenres(): Resource<List<GenreDto>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getGenres()
                Resource.Success(response.data)
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error desconocido")
            }
        }
    }

    override suspend fun saveUserPreferences(nickname: String, favoriteGenreIds: List<Long>) {
        withContext(Dispatchers.IO) {
            prefs.edit().apply {
                putString("user_nickname", nickname)
                // Guardamos los IDs como una cadena separada por comas "123,456,789"
                putString("user_genres", favoriteGenreIds.joinToString(","))
                putBoolean("is_registered", true)
                apply()
            }
        }
    }

    override suspend fun isUserRegistered(): Boolean {
        return withContext(Dispatchers.IO) {
            prefs.getBoolean("is_registered", false)
        }
    }
}