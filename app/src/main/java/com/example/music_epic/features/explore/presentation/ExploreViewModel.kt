package com.example.music_epic.features.explore.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_epic.core.util.Resource
import com.example.music_epic.features.explore.domain.model.SearchResults
import com.example.music_epic.features.explore.domain.repository.ExploreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// Enum para los filtros
enum class SearchFilter { ALL, TRACKS, ARTISTS, ALBUMS }

data class ExploreUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val results: SearchResults = SearchResults(),
    val categories: List<String> = emptyList(),
    val selectedFilter: SearchFilter = SearchFilter.ALL, // Nuevo estado
    val errorMessage: String? = null
)

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val repository: ExploreRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExploreUiState())
    val uiState = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            repository.getCategories().collect { result ->
                if (result is Resource.Success) {
                    _uiState.value = _uiState.value.copy(categories = result.data ?: emptyList())
                }
            }
        }
    }

    fun onQueryChanged(newQuery: String) {
        _uiState.value = _uiState.value.copy(query = newQuery)
        searchJob?.cancel()
        if (newQuery.isNotEmpty()) {
            searchJob = viewModelScope.launch {
                delay(500)
                performSearch(newQuery)
            }
        } else {
            _uiState.value = _uiState.value.copy(results = SearchResults())
        }
    }

    fun onFilterSelected(filter: SearchFilter) {
        _uiState.value = _uiState.value.copy(selectedFilter = filter)
    }

    private fun performSearch(query: String) {
        viewModelScope.launch {
            repository.search(query).collect { result ->
                when(result) {
                    is Resource.Loading -> _uiState.value = _uiState.value.copy(isLoading = true)
                    is Resource.Success -> _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        results = result.data ?: SearchResults()
                    )
                    is Resource.Error -> _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.message
                    )
                }
            }
        }
    }
}