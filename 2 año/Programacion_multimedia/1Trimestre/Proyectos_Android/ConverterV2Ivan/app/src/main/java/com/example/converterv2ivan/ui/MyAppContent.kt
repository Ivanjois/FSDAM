package com.example.converterv2ivan.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.converterv2ivan.ui.theme.ConverterV2IvanTheme

/**
 * Contenedor base reutilizable que envuelve las pantallas con el tema de la aplicación
 * y un [Scaffold] para respetar las barras del sistema (edge-to-edge).
 */
@Composable
fun MyAppContent(content: @Composable (PaddingValues) -> Unit) {
    ConverterV2IvanTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            content(innerPadding)
        }
    }
}
