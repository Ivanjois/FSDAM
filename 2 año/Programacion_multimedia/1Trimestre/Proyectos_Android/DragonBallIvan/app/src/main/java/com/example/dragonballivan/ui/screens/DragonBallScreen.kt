package com.example.dragonballivan.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dragonballivan.R
import com.example.dragonballivan.data.CharacterRepository
import com.example.dragonballivan.model.DragonBallCharacter
import com.example.dragonballivan.ui.CharacterItem
import com.example.dragonballivan.ui.MyAppContent
import kotlinx.coroutines.launch

/**
 * Filtra los personajes según el buscador, los ordena por nombre y los agrupa por su letra inicial.
 */
fun agruparPersonajes(
    personajes: List<DragonBallCharacter>,
    consulta: String
): Map<Char, List<DragonBallCharacter>> {
    val filtro = consulta.trim()
    return personajes
        .filter { personaje ->
            filtro.isEmpty() || personaje.name.contains(filtro, ignoreCase = true)
        }
        .sortedBy { it.name }
        .groupBy { it.name.first().uppercaseChar() }
}

/**
 * Pantalla principal de la agenda de personajes de Dragon Ball (Actividad 4 - UD4).
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun DragonBallScreen() {
    var textoBusqueda by rememberSaveable { mutableStateOf("") }

    val personajes = remember { CharacterRepository.getCharacters() }
    val personajesAgrupados = remember(personajes, textoBusqueda) {
        agruparPersonajes(personajes, textoBusqueda)
    }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val mostrarBotonSubir by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 0 }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperiorDragonBall() },
        floatingActionButton = {
            if (mostrarBotonSubir) {
                FloatingActionButton(
                    onClick = {
                        coroutineScope.launch {
                            listState.animateScrollToItem(0)
                        }
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_keyboard_arrow_up),
                        contentDescription = "Volver arriba"
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            OutlinedTextField(
                value = textoBusqueda,
                onValueChange = { textoBusqueda = it },
                label = { Text("Buscar personaje") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            )

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                if (personajesAgrupados.isEmpty()) {
                    item(key = "sin_resultados") {
                        Text(
                            text = "No se encontraron personajes.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp)
                        )
                    }
                } else {
                    personajesAgrupados.forEach { (letra, listaGrupo) ->
                        stickyHeader(key = "cabecera_$letra") {
                            CabeceraLetra(letra = letra)
                        }

                        items(
                            items = listaGrupo,
                            key = { personaje -> personaje.name }
                        ) { personaje ->
                            CharacterItem(
                                character = personaje,
                                onClick = { },
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Pie de la lista con el nombre del alumno como último elemento.
                item(key = "pie_alumno") {
                    PieListaAlumno(nombreAlumno = "Ivan")
                }
            }
        }
    }
}

/**
 * Barra superior con el logo de Dragon Ball y el título de la aplicación.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperiorDragonBall() {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.dragonball_logo),
                    contentDescription = "Logo de Dragon Ball",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.height(34.dp)
                )
                Text(
                    text = "Dragon Ball",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    )
}

/**
 * Cabecera fija por letra que ocupa todo el ancho con fondo diferenciado.
 */
@Composable
fun CabeceraLetra(
    letra: Char,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Text(
            text = letra.toString(),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )
        HorizontalDivider()
    }
}

/**
 * Pie final de la lista con el nombre del alumno.
 */
@Composable
fun PieListaAlumno(
    nombreAlumno: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        HorizontalDivider(modifier = Modifier.padding(horizontal = 32.dp))
        Text(
            text = "Alumno: $nombreAlumno",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DragonBallScreenPreview() {
    MyAppContent {
        DragonBallScreen()
    }
}
