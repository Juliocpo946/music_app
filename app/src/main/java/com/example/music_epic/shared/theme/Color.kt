package com.example.music_epic.shared.theme

import androidx.compose.ui.graphics.Color

// --- 1. Colores Base (Neutros) ---
// Estos casi nunca cambian, son el "lienzo" de la app
val EpicBlack = Color(0xFF121212)        // Fondo General Dark
val EpicDarkGrey = Color(0xFF1E1E1E)     // Fondo de Tarjetas/Botones secundarios
val EpicLightGrey = Color(0xFFB3B3B3)    // Texto secundario (subtítulos)
val EpicWhite = Color(0xFFFFFFFF)        // Texto principal
val EpicError = Color(0xFFCF6679)        // Errores

// --- 2. Colores Neón (Tus "Primary" dinámicos) ---
// Agrega aquí todos los que quieras en el futuro
val NeonGreen = Color(0xFF1DB954)   // Tipo Spotify
val NeonPurple = Color(0xFFA238FF)  // Tipo Deezer
val NeonBlue = Color(0xFF2E77D0)    // Azul Eléctrico
val NeonRed = Color(0xFFFF3D00)     // Rojo Intenso
val NeonCyan = Color(0xFF00E5FF)    // Cyan Futuro

// --- 3. Enumeración de Temas ---
// Esto es lo que guardarás en las preferencias del usuario (ej: "theme": "GREEN")
enum class AppThemeColor(val primary: Color, val secondary: Color) {
    GREEN(primary = NeonGreen, secondary = NeonGreen.copy(alpha = 0.7f)),
    PURPLE(primary = NeonPurple, secondary = NeonPurple.copy(alpha = 0.7f)),
    BLUE(primary = NeonBlue, secondary = NeonBlue.copy(alpha = 0.7f)),
    RED(primary = NeonRed, secondary = NeonRed.copy(alpha = 0.7f)),
    CYAN(primary = NeonCyan, secondary = NeonCyan.copy(alpha = 0.7f));

    // Método para obtener el siguiente tema (útil para un botón de "Cambiar Color")
    fun next(): AppThemeColor {
        val values = values()
        return values[(this.ordinal + 1) % values.size]
    }
}