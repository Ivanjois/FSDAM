package com.example.converterv2ivan

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Prueba instrumentada básica para verificar el paquete de la aplicación en dispositivo.
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun usarContextoAplicacion() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.example.converterv2ivan", appContext.packageName)
    }
}
