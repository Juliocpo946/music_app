package com.example.music_epic.features.explore.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.music_epic.shared.components.* // Tus componentes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    onNavigateToPlayer: (String) -> Unit,
    viewModel: ExploreViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        // --- 1. HEADER (Título y Buscador) ---
        Text("Explorar", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))

        SearchBar(
            query = state.query,
            onQueryChange = viewModel::onQueryChanged
        )

        Spacer(modifier = Modifier.height(12.dp))

        // --- 2. FILTROS (Solo visibles si hay búsqueda o resultados) ---
        if (state.query.isNotEmpty() || !state.results.isEmpty()) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = state.selectedFilter == SearchFilter.ALL,
                        onClick = { viewModel.onFilterSelected(SearchFilter.ALL) },
                        label = { Text("Todo") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }
                item {
                    FilterChip(
                        selected = state.selectedFilter == SearchFilter.TRACKS,
                        onClick = { viewModel.onFilterSelected(SearchFilter.TRACKS) },
                        label = { Text("Canciones") }
                    )
                }
                item {
                    FilterChip(
                        selected = state.selectedFilter == SearchFilter.ARTISTS,
                        onClick = { viewModel.onFilterSelected(SearchFilter.ARTISTS) },
                        label = { Text("Artistas") }
                    )
                }
                item {
                    FilterChip(
                        selected = state.selectedFilter == SearchFilter.ALBUMS,
                        onClick = { viewModel.onFilterSelected(SearchFilter.ALBUMS) },
                        label = { Text("Álbumes") }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- 3. CONTENIDO PRINCIPAL ---
        if (state.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else if (state.query.isNotEmpty()) {
            // Lógica de visualización según el filtro
            if (state.results.isEmpty()) {
                EmptyState()
            } else {
                when (state.selectedFilter) {
                    SearchFilter.ALL -> AllResultsView(state, onNavigateToPlayer)
                    SearchFilter.TRACKS -> TracksResultsView(state, onNavigateToPlayer)
                    SearchFilter.ARTISTS -> ArtistsResultsView(state)
                    SearchFilter.ALBUMS -> AlbumsResultsView(state)
                }
            }
        } else {
            // Estado inicial (Categorías)
            CategoriesGrid(state.categories)
        }
    }
}

// --- VISTAS ESPECÍFICAS PARA CADA FILTRO ---

@Composable
private fun AllResultsView(state: ExploreUiState, onNavigateToPlayer: (String) -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // Top Canciones
        if (state.results.tracks.isNotEmpty()) {
            item { SectionTitle(title = "Canciones") }
            items(state.results.tracks.take(4)) { track -> // Solo mostramos 4
                SongListItem(
                    title = track.title,
                    artist = track.artistName,
                    imageUrl = track.coverUrl,
                    onClick = { onNavigateToPlayer(track.id) },
                    onMoreClick = {}
                )
            }
        }
        // Artistas
        if (state.results.artists.isNotEmpty()) {
            item {
                SectionTitle(title = "Artistas")
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(state.results.artists) { artist ->
                        ArtistCircle(name = artist.name, imageUrl = artist.imageUrl, onClick = {})
                    }
                }
            }
        }
        // Álbumes
        if (state.results.albums.isNotEmpty()) {
            item {
                SectionTitle(title = "Álbumes")
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.results.albums) { album ->
                        AlbumCard(title = album.title, artist = album.artistName, imageUrl = album.coverUrl, onClick = {})
                    }
                }
            }
        }
    }
}

@Composable
private fun TracksResultsView(state: ExploreUiState, onNavigateToPlayer: (String) -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(state.results.tracks) { track -> // Mostramos TODOS
            SongListItem(
                title = track.title,
                artist = track.artistName,
                imageUrl = track.coverUrl,
                onClick = { onNavigateToPlayer(track.id) },
                onMoreClick = {}
            )
        }
    }
}

@Composable
private fun ArtistsResultsView(state: ExploreUiState) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(state.results.artists) { artist ->
            ArtistCircle(name = artist.name, imageUrl = artist.imageUrl, onClick = {})
        }
    }
}

@Composable
private fun AlbumsResultsView(state: ExploreUiState) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(140.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(state.results.albums) { album ->
            AlbumCard(title = album.title, artist = album.artistName, imageUrl = album.coverUrl, onClick = {})
        }
    }
}

@Composable
private fun EmptyState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("No encontramos resultados", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun CategoriesGrid(categories: List<String>) {
    Column {
        Text("Explorar por género", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(12.dp))
        LazyVerticalGrid(
            columns = GridCells.Adaptive(150.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                CategoryCard(name = category)
            }
        }
    }
}

// ... SearchBar y CategoryCard se mantienen igual ...
@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("¿Qué quieres escuchar?") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(Icons.Default.Close, contentDescription = "Borrar")
                }
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.extraLarge),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun CategoryCard(name: String) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.height(80.dp).clickable { }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                fontWeight = FontWeight.Bold
            )
        }
    }
}