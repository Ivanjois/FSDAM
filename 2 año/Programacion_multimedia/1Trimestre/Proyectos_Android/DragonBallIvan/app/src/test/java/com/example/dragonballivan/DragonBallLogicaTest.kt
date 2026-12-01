package com.example.dragonballivan

import com.example.dragonballivan.data.CharacterRepository
import com.example.dragonballivan.ui.screens.agruparPersonajes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas unitarias sobre el repositorio, la agrupación alfabética y el buscador de personajes.
 */
class DragonBallLogicaTest {

    @Test
    fun repositorio_contiene40PersonajesY22LetrasDistintas() {
        val personajes = CharacterRepository.getCharacters()
        val agrupados = agruparPersonajes(personajes, "")

        assertEquals(40, personajes.size)
        assertEquals(22, agrupados.keys.size)
        assertEquals(agrupados.keys.sorted(), agrupados.keys.toList())
    }

    @Test
    fun agrupacion_ordenaNombresAlfabeticamenteDentroDeCadaLetra() {
        val agrupados = agruparPersonajes(CharacterRepository.getCharacters(), "")
        val grupoG = agrupados['G']?.map { it.name }

        assertEquals(listOf("Gohan", "Goku", "Goten"), grupoG)
    }

    @Test
    fun buscador_filtraYEliminaCabecerasSinResultados() {
        val agrupados = agruparPersonajes(CharacterRepository.getCharacters(), "go")

        assertTrue(agrupados.containsKey('G'))
        assertFalse(agrupados.containsKey('F'))
        assertFalse(agrupados.containsKey('Z'))
    }

    @Test
    fun buscador_sinCoincidencias_devuelveMapaVacio() {
        val agrupados = agruparPersonajes(CharacterRepository.getCharacters(), "personaje_inexistente")
        assertTrue(agrupados.isEmpty())
    }
}
