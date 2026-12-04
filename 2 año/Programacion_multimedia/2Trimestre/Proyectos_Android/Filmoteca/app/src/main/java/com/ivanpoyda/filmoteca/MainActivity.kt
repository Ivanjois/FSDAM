package com.ivanpoyda.filmoteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ivanpoyda.filmoteca.ui.theme.FilmotecaTheme
import kotlin.toString

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FilmotecaTheme {
                Scaffold(
                    topBar = { TopAppBar(title = { Text("Prueba de la lista") }) }
                ) { innerPadding ->
                    Column(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(20.dp)
                    ) {
                        for (pellicula in pellicules) {
                            PelliculaFila(pellicula)
                        }
                    }
                }
            }
        }
    }

}

data class Pellicula(val title: String)

val pellicules = listOf(
    Pellicula("My Neighbor Totoro"),
    Pellicula("Spirited Away"),
    Pellicula("Princess Mononoke")
)
@Composable
fun PelliculaFila(pellicula: Pellicula) {
    Text(pellicula.title)
}