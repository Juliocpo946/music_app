package com.example.music_epic.features.explore.data.repository

import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.explore.data.remote.ExploreApi
import com.example.music_epic.features.explore.domain.model.SearchResults
import com.example.music_epic.features.explore.domain.repository.ExploreRepository
import com.example.music_epic.features.splash.data.remote.SplashApi
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ExploreRepositoryImpl @Inject constructor(
    private val api: ExploreApi,
    private val splashApi: SplashApi
) : ExploreRepository {

    override fun search(query: String): Flow<Resource<SearchResults>> = flow {
        emit(Resource.Loading())
        try {
            // USAMOS coroutineScope PARA EJECUTAR EN PARALELO (ASYNC)
            val results = coroutineScope {
                val tracksDeferred = async { api.searchTracks(query) }
                val artistsDeferred = async { api.searchArtists(query) }
                val albumsDeferred = async { api.searchAlbums(query) }

                // Esperamos a que terminen las 3 llamadas
                SearchResults(
                    tracks = tracksDeferred.await().data.map { it.toDomain() }.take(5), // Top 5
                    artists = artistsDeferred.await().data.map { it.toDomain() }.take(5),
                    albums = albumsDeferred.await().data.map { it.toDomain() }.take(5)
                )
            }
            emit(Resource.Success(results))
        } catch (e: Exception) {
            emit(Resource.Error("Error en la búsqueda: ${e.localizedMessage}"))
        }
    }

    override fun getCategories(): Flow<Resource<List<String>>> = flow {
        try {
            val response = splashApi.getGenres()
            emit(Resource.Success(response.data.map { it.name }))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Error"))
        }
    }
}