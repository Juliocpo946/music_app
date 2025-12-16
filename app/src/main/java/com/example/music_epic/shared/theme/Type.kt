package com.example.music_epic.shared.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Usamos la fuente por defecto pero con pesos geométricos para imitar a Deezer/Spotify
// Si quisieras importar una fuente (ej. Montserrat), lo harías aquí.
val MusicFontFamily = FontFamily.Default

val AppTypography = Typography(
    // Títulos Grandes (ej. Nombre del Álbum en detalle, o "Inicio")
    displayLarge = TextStyle(
        fontFamily = MusicFontFamily,
        fontWeight = FontWeight.Bold, // Muy grueso, estilo Deezer
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.5).sp // Un poco pegado para verse moderno
    ),
    // Títulos de Secciones (ej. "Escuchado recientemente")
    titleLarge = TextStyle(
        fontFamily = MusicFontFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    // Título de canción en listas
    titleMedium = TextStyle(
        fontFamily = MusicFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp
    ),
    // Texto Normal / Cuerpo
    bodyLarge = TextStyle(
        fontFamily = MusicFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    // Subtítulos (ej. Nombre del artista debajo de la canción)
    bodyMedium = TextStyle(
        fontFamily = MusicFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = EpicLightGrey // Por defecto grisáceo
    ),
    // Etiquetas pequeñas (ej. "EXPLICIT", "LYRICS")
    labelSmall = TextStyle(
        fontFamily = MusicFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
)