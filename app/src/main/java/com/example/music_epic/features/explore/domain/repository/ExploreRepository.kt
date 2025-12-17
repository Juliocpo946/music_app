package com.example.music_epic.features.explore.domain.repository

import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.explore.domain.model.SearchResults
import kotlinx.coroutines.flow.Flow

interface ExploreRepository {
    // Ahora devuelve SearchResults con las 3 listas
    fun search(query: String): Flow<Resource<SearchResults>>
    fun getCategories(): Flow<Resource<List<String>>>
}