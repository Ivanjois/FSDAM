package com.example.converterv2ivan

import com.example.converterv2ivan.ui.screens.convertirNumero
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pruebas unitarias de validación y conversión decimal <-> binario en Kotlin puro.
 */
class ConversorLogicaTest {

    @Test
    fun decimalABinario_convierteCorrectamente() {
        val resultado = convertirNumero("42", convertirADecimal = false)
        assertEquals("101010", resultado.valor)
        assertEquals("Binario", resultado.tipoBase)
        assertEquals("", resultado.mensajeError)
    }

    @Test
    fun decimalABinario_ceroYEspacios_convierteCorrectamente() {
        val cero = convertirNumero("  0  ", convertirADecimal = false)
        assertEquals("0", cero.valor)
        assertEquals("Binario", cero.tipoBase)
        assertEquals("", cero.mensajeError)
    }

    @Test
    fun binarioADecimal_convierteCorrectamente() {
        val resultado = convertirNumero("101010", convertirADecimal = true)
        assertEquals("42", resultado.valor)
        assertEquals("Decimal", resultado.tipoBase)
        assertEquals("", resultado.mensajeError)
    }

    @Test
    fun entradaVaciaOConEspacios_devuelveError() {
        val vacia = convertirNumero("   ", convertirADecimal = false)
        assertEquals("", vacia.valor)
        assertTrue(vacia.mensajeError.isNotEmpty())
    }

    @Test
    fun decimalNegativoONoNumerico_devuelveError() {
        val negativo = convertirNumero("-15", convertirADecimal = false)
        val letras = convertirNumero("12a", convertirADecimal = false)
        assertTrue(negativo.mensajeError.contains("decimal entero positivo"))
        assertTrue(letras.mensajeError.contains("decimal entero positivo"))
    }

    @Test
    fun binarioConDigitosInvalidos_devuelveError() {
        val invalido = convertirNumero("1021", convertirADecimal = true)
        assertEquals("", invalido.valor)
        assertTrue(invalido.mensajeError.contains("0 y 1"))
    }

    @Test
    fun numeroMayorQueLong_devuelveErrorDeLimite() {
        val decimalGigante = convertirNumero("99999999999999999999999", convertirADecimal = false)
        val binarioGigante = convertirNumero("1".repeat(70), convertirADecimal = true)
        assertTrue(decimalGigante.mensajeError.contains("límite máximo"))
        assertTrue(binarioGigante.mensajeError.contains("límite máximo"))
    }
}
