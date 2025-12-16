package com.example.music_epic.features.home.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.music_epic.shared.components.AlbumCard
import com.example.music_epic.shared.components.ArtistCircle
import com.example.music_epic.shared.components.SectionTitle
import com.example.music_epic.shared.components.SongListItem

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        // Aquí podrías agregar una BottomBar si la tuvieras definida
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 1. Header "Podría gustarte"
            item {
                Text(
                    text = "¡Hola! Podría gustarte...",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(16.dp)
                )
            }

            // 2. Carrusel: Artistas del Momento
            item {
                SectionTitle(title = "Artistas del Momento")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.topArtists) { artist ->
                        ArtistCircle(
                            name = artist.title,
                            imageUrl = artist.imageUrl,
                            onClick = { /* Navegar a detalle de artista */ }
                        )
                    }
                }
            }

            // 3. Carrusel: Nuevos Lanzamientos (Cuadrados)
            item {
                SectionTitle(title = "Nuevos Lanzamientos")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.newReleases) { album ->
                        AlbumCard(
                            title = album.title,
                            artist = album.subtitle,
                            imageUrl = album.imageUrl,
                            onClick = { /* Navegar a detalle de album */ }
                        )
                    }
                }
            }

            // 4. Lista Vertical: Éxitos (Con botón de 3 puntos)
            item {
                SectionTitle(title = "Éxitos Globales")
            }
            items(state.hits) { song ->
                SongListItem(
                    title = song.title,
                    artist = song.subtitle,
                    imageUrl = song.imageUrl,
                    onClick = { /* Reproducir canción */ },
                    onMoreClick = { /* Mostrar menú opciones */ }
                )
            }

            // Espacio al final para que no tape el contenido
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}