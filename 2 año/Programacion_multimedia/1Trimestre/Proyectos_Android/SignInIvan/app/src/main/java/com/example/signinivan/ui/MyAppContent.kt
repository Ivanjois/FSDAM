package com.example.signinivan.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.signinivan.ui.theme.SignInIvanTheme

/**
 * Contenedor base de la aplicación que aplica el tema y el Scaffold principal.
 */
@Composable
fun MyAppContent(content: @Composable (PaddingValues) -> Unit) {
    SignInIvanTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            content(innerPadding)
        }
    }
}
