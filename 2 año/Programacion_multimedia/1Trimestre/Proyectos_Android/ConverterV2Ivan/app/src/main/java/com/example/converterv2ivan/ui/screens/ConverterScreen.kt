package com.example.converterv2ivan.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.converterv2ivan.R
import com.example.converterv2ivan.ui.MyAppContent

/**
 * Pantalla principal del Conversor v2.0 (Actividad 2 - UD4).
 */
@Composable
fun ConverterScreen(modifier: Modifier = Modifier) {
    var entradaTexto by rememberSaveable { mutableStateOf("") }
    var convertirADecimal by rememberSaveable { mutableStateOf(false) }
    var resultadoConversion by rememberSaveable { mutableStateOf("") }
    var tipoBase by rememberSaveable { mutableStateOf("") }
    var mensajeError by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CabeceraAlumno(nombreAlumno = "Ivan")

        TarjetaConversor(
            entradaTexto = entradaTexto,
            convertirADecimal = convertirADecimal,
            tieneError = mensajeError.isNotEmpty(),
            onCambioTexto = { nuevoTexto ->
                entradaTexto = nuevoTexto
                mensajeError = ""
            },
            onCambiarModo = { nuevoModo ->
                convertirADecimal = nuevoModo
                resultadoConversion = ""
                tipoBase = ""
                mensajeError = ""
            },
            onConvertir = {
                val resultado = convertirNumero(
                    entrada = entradaTexto,
                    convertirADecimal = convertirADecimal
                )
                resultadoConversion = resultado.valor
                tipoBase = resultado.tipoBase
                mensajeError = resultado.mensajeError
            },
            onBorrar = {
                entradaTexto = ""
                resultadoConversion = ""
                tipoBase = ""
                mensajeError = ""
            }
        )

        TarjetaResultado(
            resultado = resultadoConversion,
            tipoBase = tipoBase,
            mensajeError = mensajeError
        )
    }
}

/**
 * Cabecera con la foto tipo carnet y el nombre del alumno.
 */
@Composable
fun CabeceraAlumno(
    nombreAlumno: String,
    modifier: Modifier = Modifier
) {
    val formaCarnet = RoundedCornerShape(10.dp)

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
    ) {
        Image(
            painter = painterResource(id = R.drawable.foto),
            contentDescription = "Foto tipo carnet de $nombreAlumno",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 72.dp, height = 92.dp)
                .clip(formaCarnet)
                .border(2.dp, MaterialTheme.colorScheme.primary, formaCarnet)
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Conversor v2.0",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Alumno: $nombreAlumno",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Tarjeta con el campo numérico, el interruptor de modo y los botones de convertir y borrar.
 */
@Composable
fun TarjetaConversor(
    entradaTexto: String,
    convertirADecimal: Boolean,
    tieneError: Boolean,
    onCambioTexto: (String) -> Unit,
    onCambiarModo: (Boolean) -> Unit,
    onConvertir: () -> Unit,
    onBorrar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OutlinedTextField(
                value = entradaTexto,
                onValueChange = onCambioTexto,
                label = {
                    Text(
                        if (convertirADecimal) {
                            "Introduce un número binario (0 y 1)"
                        } else {
                            "Introduce un número decimal"
                        }
                    )
                },
                placeholder = {
                    Text(if (convertirADecimal) "Ej: 1010" else "Ej: 42")
                },
                singleLine = true,
                isError = tieneError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
            ) {
                Text(
                    text = "A Binario",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (!convertirADecimal) FontWeight.Bold else FontWeight.Normal
                )
                Switch(
                    checked = convertirADecimal,
                    onCheckedChange = onCambiarModo
                )
                Text(
                    text = "A Decimal",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (convertirADecimal) FontWeight.Bold else FontWeight.Normal
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onConvertir,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "Convertir")
                }

                OutlinedButton(
                    onClick = onBorrar,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = "Borrar")
                }
            }
        }
    }
}

/**
 * Tarjeta donde se muestra el resultado de la conversión o el mensaje de error.
 */
@Composable
fun TarjetaResultado(
    resultado: String,
    tipoBase: String,
    mensajeError: String,
    modifier: Modifier = Modifier
) {
    val containerColor = when {
        mensajeError.isNotEmpty() -> MaterialTheme.colorScheme.errorContainer
        resultado.isNotEmpty() -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerLow
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            when {
                mensajeError.isNotEmpty() -> {
                    Text(
                        text = mensajeError,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        textAlign = TextAlign.Center
                    )
                }

                resultado.isNotEmpty() -> {
                    Text(
                        text = "Resultado ($tipoBase)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = resultado,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        textAlign = TextAlign.Center
                    )
                }

                else -> {
                    Text(
                        text = "Introduce un número y pulsa Convertir",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConverterScreenPreview() {
    MyAppContent { innerPadding ->
        ConverterScreen(modifier = Modifier.padding(innerPadding))
    }
}

/**
 * Resultado de una operación de conversión numérica entre decimal y binario.
 */
data class ResultadoConversion(
    val valor: String = "",
    val tipoBase: String = "",
    val mensajeError: String = ""
)

/**
 * Valida la entrada del usuario y realiza la conversión entre base decimal y binaria.
 */
fun convertirNumero(entrada: String, convertirADecimal: Boolean): ResultadoConversion {
    val textoLimpio = entrada.trim()
    if (textoLimpio.isEmpty()) {
        return ResultadoConversion(mensajeError = "Error: El campo de texto está vacío.")
    }

    return if (!convertirADecimal) {
        convertirDecimalABinario(textoLimpio)
    } else {
        convertirBinarioADecimal(textoLimpio)
    }
}

private fun convertirDecimalABinario(textoLimpio: String): ResultadoConversion {
    if (!textoLimpio.all { it.isDigit() }) {
        return ResultadoConversion(
            mensajeError = "Error: Introduce un número decimal entero positivo."
        )
    }

    val numero = textoLimpio.toLongOrNull()
        ?: return ResultadoConversion(
            mensajeError = "Error: El número decimal supera el límite máximo permitido."
        )

    return ResultadoConversion(
        valor = numero.toString(2),
        tipoBase = "Binario"
    )
}

private fun convertirBinarioADecimal(textoLimpio: String): ResultadoConversion {
    if (!textoLimpio.all { it == '0' || it == '1' }) {
        return ResultadoConversion(
            mensajeError = "Error: Un número binario válido solo contiene 0 y 1."
        )
    }

    val numeroDecimal = textoLimpio.toLongOrNull(2)
        ?: return ResultadoConversion(
            mensajeError = "Error: El número binario supera el límite máximo permitido."
        )

    return ResultadoConversion(
        valor = numeroDecimal.toString(),
        tipoBase = "Decimal"
    )
}
