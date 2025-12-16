package com.example.music_epic.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_epic.core.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// Datos simples para la vista (Mock)
data class SimpleItem(val id: String, val title: String, val subtitle: String, val imageUrl: String?)

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(HomeState())
    val uiState = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            delay(1000) // Simulamos carga de red

            // Datos Mockeados para ver el diseño
            _uiState.value = HomeState(
                isLoading = false,
                newReleases = listOf(
                    SimpleItem("1", "Motomami", "Rosalía", "https://e-cdns-images.dzcdn.net/images/cover/5e9c063f8202526543b57ce648b26569/500x500-000000-80-0-0.jpg"),
                    SimpleItem("2", "Un Verano Sin Ti", "Bad Bunny", "https://e-cdns-images.dzcdn.net/images/cover/2e018122cb56c54751f7d54972d0752d/500x500-000000-80-0-0.jpg"),
                    SimpleItem("3", "Harry's House", "Harry Styles", "https://e-cdns-images.dzcdn.net/images/cover/90793b86925567b524cb613f36a56c4d/500x500-000000-80-0-0.jpg")
                ),
                topArtists = listOf(
                    SimpleItem("1", "Shakira", "", "https://e-cdns-images.dzcdn.net/images/artist/5d2fa7f140a6bdc2c864c3465a61fc71/500x500-000000-80-0-0.jpg"),
                    SimpleItem("2", "The Weeknd", "", "https://e-cdns-images.dzcdn.net/images/artist/114620025cb7c258ce874b2164478d17/500x500-000000-80-0-0.jpg"),
                    SimpleItem("3", "Karol G", "", "https://e-cdns-images.dzcdn.net/images/artist/d4b31495b6c9b33a0058b8813589b90c/500x500-000000-80-0-0.jpg")
                ),
                hits = listOf(
                    SimpleItem("1", "Flowers", "Miley Cyrus", "https://e-cdns-images.dzcdn.net/images/cover/5b74e642cb323d46387067d589d8916d/500x500-000000-80-0-0.jpg"),
                    SimpleItem("2", "As It Was", "Harry Styles", "https://e-cdns-images.dzcdn.net/images/cover/90793b86925567b524cb613f36a56c4d/500x500-000000-80-0-0.jpg")
                )
            )
        }
    }
}

data class HomeState(
    val isLoading: Boolean = false,
    val newReleases: List<SimpleItem> = emptyList(),
    val topArtists: List<SimpleItem> = emptyList(),
    val hits: List<SimpleItem> = emptyList(),
    val error: String? = null
)