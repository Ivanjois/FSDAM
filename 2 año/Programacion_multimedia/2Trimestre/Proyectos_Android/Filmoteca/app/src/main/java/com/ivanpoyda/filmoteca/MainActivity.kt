package com.ivanpoyda.filmoteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ivanpoyda.filmoteca.ui.theme.FilmotecaTheme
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

data class Pellicula(
    val title: String,
    val director: String,
    val releaseDate: String,
    val description: String
)

val pellicules = listOf(
    Pellicula("My Neighbor Totoro", "Hayao Miyazaki", "1988", "Una historia de aventura y amistad."),
    Pellicula("Spirited Away", "Hayao Miyazaki", "2001", "Una historia de aventura y amistad."),
    Pellicula("Princess Mononoke", "Hayao Miyazaki", "1997", "Una historia de aventura y amistad.")
)

@Composable
fun PelliculaFila(pellicula: Pellicula) {
    Card(Modifier.fillMaxWidth().padding(8.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text(pellicula.title)
            Text("${pellicula.releaseDate} · ${pellicula.director}")
            Text(pellicula.description)
        }
    }
}