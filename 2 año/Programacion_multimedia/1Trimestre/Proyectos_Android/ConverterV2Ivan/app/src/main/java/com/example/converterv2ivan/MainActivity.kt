package com.example.converterv2ivan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import com.example.converterv2ivan.ui.MyAppContent
import com.example.converterv2ivan.ui.screens.ConverterScreen

/**
 * Actividad principal de entrada de ConverterV2Ivan.
 * Mantiene la Activity libre de componentes visuales y delega la interfaz al paquete `ui`.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppContent { innerPadding ->
                ConverterScreen(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}
