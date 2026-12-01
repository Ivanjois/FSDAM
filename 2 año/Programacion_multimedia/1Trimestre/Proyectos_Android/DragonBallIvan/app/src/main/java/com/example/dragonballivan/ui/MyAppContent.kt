package com.example.dragonballivan.ui

import androidx.compose.runtime.Composable
import com.example.dragonballivan.ui.theme.DragonBallIvanTheme

/**
 * Contenedor base que aplica el tema de la aplicación al contenido principal.
 */
@Composable
fun MyAppContent(content: @Composable () -> Unit) {
    DragonBallIvanTheme {
        content()
    }
}
