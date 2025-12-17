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
import com.example.music_epic.shared.components.* // Tus componentes compartidos

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    onNavigateToAlbum: (String) -> Unit,
    onNavigateToPlayer: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        if (state.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                // 1. HEADER (Nombre Real)
                item {
                    Column(modifier = Modifier.padding(top = 24.dp, start = 16.dp, end = 16.dp)) {
                        Text(
                            text = "Hola, ${state.userName}", // Aquí se verá el nombre real
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                // 2. NUEVOS LANZAMIENTOS
                item {
                    SectionTitle(title = "Nuevos Lanzamientos")
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.newReleases) { album ->
                            AlbumCard(
                                title = album.title,
                                artist = album.artistName,
                                imageUrl = album.coverUrl,
                                onClick = { onNavigateToAlbum(album.id) }
                            )
                        }
                    }
                }

                // 3. PODRÍA GUSTARTE (Recomendaciones basadas en sus géneros)
                if (state.recommendations.isNotEmpty()) {
                    item {
                        SectionTitle(title = "Podría gustarte")
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(state.recommendations) { album ->
                                AlbumCard(
                                    title = album.title,
                                    artist = album.artistName,
                                    imageUrl = album.coverUrl,
                                    onClick = { onNavigateToAlbum(album.id) }
                                )
                            }
                        }
                    }
                }

                // 4. ÉXITOS DEL MOMENTO
                item {
                    SectionTitle(title = "Éxitos del Momento")
                }
                items(state.topTracks) { track ->
                    SongListItem(
                        title = track.title,
                        artist = track.artistName,
                        imageUrl = track.coverUrl,
                        onClick = { onNavigateToPlayer(track.id) },
                        onMoreClick = { }
                    )
                }

                // 5. ARTISTAS
                item {
                    SectionTitle(title = "Artistas del Momento")
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(state.topArtists) { artist ->
                            ArtistCircle(
                                name = artist.name,
                                imageUrl = artist.imageUrl,
                                onClick = { }
                            )
                        }
                    }
                }

                // 6. GÉNEROS
                item {
                    SectionTitle(title = "Explorar Géneros")
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        state.genres.forEach { genreName ->
                            GenreChip(name = genreName, onClick = {})
                        }
                    }
                }
            }
        }
    }
}