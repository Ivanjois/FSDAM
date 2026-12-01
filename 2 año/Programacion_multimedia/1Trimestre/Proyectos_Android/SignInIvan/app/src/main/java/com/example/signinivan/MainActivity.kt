package com.example.signinivan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import com.example.signinivan.ui.MyAppContent
import com.example.signinivan.ui.screens.SignInScreen

/**
 * Actividad principal de SignInIvan. Delega la interfaz al paquete `ui`.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppContent { innerPadding ->
                SignInScreen(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}
