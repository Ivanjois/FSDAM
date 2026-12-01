package com.example.signinivan

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Prueba instrumentada básica para verificar el paquete de SignInIvan.
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun usarContextoAplicacion() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.example.signinivan", appContext.packageName)
    }
}
