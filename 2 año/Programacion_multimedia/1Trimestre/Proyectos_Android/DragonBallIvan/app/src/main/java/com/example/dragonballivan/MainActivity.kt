package com.example.dragonballivan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.dragonballivan.ui.MyAppContent
import com.example.dragonballivan.ui.screens.DragonBallScreen

/**
 * Actividad principal de DragonBallIvan. Delega toda la interfaz al paquete `ui`.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppContent {
                DragonBallScreen()
            }
        }
    }
}
