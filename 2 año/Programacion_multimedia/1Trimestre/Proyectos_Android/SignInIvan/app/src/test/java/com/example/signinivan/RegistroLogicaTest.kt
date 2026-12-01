package com.example.signinivan

import com.example.signinivan.ui.screens.OPCIONES_AFICIONES
import com.example.signinivan.ui.screens.construirResumenRegistro
import com.example.signinivan.ui.screens.validarFormularioRegistro
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas unitarias de validación y resumen del formulario de registro.
 */
class RegistroLogicaTest {

    @Test
    fun formularioCompletoYValido_noDevuelveErrores() {
        val errores = validarFormularioRegistro(
            nombre = "Ivan",
            apellidos = "Alonso García",
            email = "ivan.alonso@ejemplo.com",
            telefono = "612345678",
            fechaNacimiento = "15/03/2004",
            aficionesSeleccionadas = setOf("Pádel", "Anime")
        )
        assertTrue(errores.esValido)
    }

    @Test
    fun camposVacios_devuelveTodosLosErrores() {
        val errores = validarFormularioRegistro(
            nombre = "",
            apellidos = "  ",
            email = "",
            telefono = "",
            fechaNacimiento = "",
            aficionesSeleccionadas = emptySet()
        )
        assertFalse(errores.esValido)
        assertTrue(errores.nombre.isNotEmpty())
        assertTrue(errores.apellidos.isNotEmpty())
        assertTrue(errores.email.isNotEmpty())
        assertTrue(errores.telefono.isNotEmpty())
        assertTrue(errores.fechaNacimiento.isNotEmpty())
        assertTrue(errores.aficiones.isNotEmpty())
    }

    @Test
    fun formatosInvalidos_sonRechazados() {
        val errores = validarFormularioRegistro(
            nombre = "123",
            apellidos = "456",
            email = "correo-sin-arroba",
            telefono = "12345",
            fechaNacimiento = "31/02/2004",
            aficionesSeleccionadas = setOf("Cine")
        )
        assertFalse(errores.esValido)
        assertTrue(errores.nombre.isNotEmpty())
        assertTrue(errores.apellidos.isNotEmpty())
        assertTrue(errores.email.isNotEmpty())
        assertTrue(errores.telefono.isNotEmpty())
        assertTrue(errores.fechaNacimiento.isNotEmpty())
        assertEquals("", errores.aficiones)
    }

    @Test
    fun opcionesAficiones_contieneSeisElementos() {
        assertEquals(6, OPCIONES_AFICIONES.size)
    }

    @Test
    fun resumenRegistro_incluyeDatosYAficiones() {
        val resumen = construirResumenRegistro(
            nombre = "Ivan",
            apellidos = "Alonso",
            email = "ivan@ejemplo.com",
            telefono = "+34612345678",
            fechaNacimiento = "15/03/2004",
            aficionesSeleccionadas = setOf("Cine", "Fútbol")
        )
        assertTrue(resumen.contains("Nombre: Ivan"))
        assertTrue(resumen.contains("Aficiones: Fútbol, Cine"))
    }
}
