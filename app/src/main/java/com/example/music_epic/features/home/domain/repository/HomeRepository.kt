package com.example.music_epic.features.home.domain.repository

import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.home.domain.model.HomeData
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    // Una sola función que trae todo coordinado, o podrías separarlas
    fun getHomeData(): Flow<Resource<HomeData>>
}