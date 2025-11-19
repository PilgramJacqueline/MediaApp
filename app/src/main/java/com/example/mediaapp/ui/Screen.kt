package com.example.mediaapp.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.ui.graphics.vector.ImageVector

// --- 11. Definición de Rutas de Navegación ---
sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Recording : Screen("recording", "Grabar", Icons.Default.Add)
    object AudioList : Screen("audio", "Audios", Icons.Default.Add)
    object ImageList : Screen("images", "Imágenes", Icons.Default.Add)
    object VideoList : Screen("videos", "Videos", Icons.Default.PlayArrow)
    // Pantalla de detalle (no va en la barra de navegación)
    object VideoPlayer : Screen("video_player/{uri}", "Video Player", Icons.Default.PlayArrow) {
        fun createRoute(uri: String) = "video_player/$uri"
    }
}

val navBarItems = listOf(
    Screen.Recording,
    Screen.AudioList,
    Screen.ImageList,
    Screen.VideoList,
)

