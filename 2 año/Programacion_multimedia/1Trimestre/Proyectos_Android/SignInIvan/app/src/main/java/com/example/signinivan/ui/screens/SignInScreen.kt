package com.example.signinivan.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.signinivan.R
import com.example.signinivan.ui.MyAppContent
import java.util.Calendar

/**
 * Pantalla del formulario de registro (Actividad 3 - UD4).
 */
@Composable
fun SignInScreen(modifier: Modifier = Modifier) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var apellidos by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var telefono by rememberSaveable { mutableStateOf("") }
    var fechaNacimiento by rememberSaveable { mutableStateOf("") }
    var aficionesGuardadas by rememberSaveable { mutableStateOf("") }

    var errorNombre by rememberSaveable { mutableStateOf("") }
    var errorApellidos by rememberSaveable { mutableStateOf("") }
    var errorEmail by rememberSaveable { mutableStateOf("") }
    var errorTelefono by rememberSaveable { mutableStateOf("") }
    var errorFecha by rememberSaveable { mutableStateOf("") }
    var errorAficiones by rememberSaveable { mutableStateOf("") }

    var mostrarDialogoResumen by rememberSaveable { mutableStateOf(false) }
    var resumenEnviado by rememberSaveable { mutableStateOf("") }

    val aficionesSeleccionadas = if (aficionesGuardadas.isEmpty()) {
        emptySet()
    } else {
        aficionesGuardadas.split("|").toSet()
    }

    fun limpiarFormulario() {
        nombre = ""
        apellidos = ""
        email = ""
        telefono = ""
        fechaNacimiento = ""
        aficionesGuardadas = ""
        errorNombre = ""
        errorApellidos = ""
        errorEmail = ""
        errorTelefono = ""
        errorFecha = ""
        errorAficiones = ""
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Formulario de Registro",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CampoFormulario(
                    valor = nombre,
                    etiqueta = "Nombre",
                    ejemplo = "Ej: Ivan",
                    error = errorNombre,
                    onCambio = {
                        nombre = it
                        errorNombre = ""
                    }
                )

                CampoFormulario(
                    valor = apellidos,
                    etiqueta = "Apellidos",
                    ejemplo = "Ej: García López",
                    error = errorApellidos,
                    onCambio = {
                        apellidos = it
                        errorApellidos = ""
                    }
                )

                CampoFormulario(
                    valor = email,
                    etiqueta = "Email",
                    ejemplo = "Ej: ivan@correo.com",
                    error = errorEmail,
                    tipoTeclado = KeyboardType.Email,
                    onCambio = {
                        email = it
                        errorEmail = ""
                    }
                )

                CampoFormulario(
                    valor = telefono,
                    etiqueta = "Número de teléfono",
                    ejemplo = "Ej: 612345678",
                    error = errorTelefono,
                    tipoTeclado = KeyboardType.Phone,
                    onCambio = {
                        telefono = it
                        errorTelefono = ""
                    }
                )

                CampoFormulario(
                    valor = fechaNacimiento,
                    etiqueta = "Fecha de nacimiento",
                    ejemplo = "DD/MM/AAAA",
                    error = errorFecha,
                    onCambio = {
                        fechaNacimiento = it
                        errorFecha = ""
                    }
                )

                SeccionAficiones(
                    opciones = OPCIONES_AFICIONES,
                    seleccionadas = aficionesSeleccionadas,
                    error = errorAficiones,
                    onAlternarOpcion = { opcion ->
                        val nuevas = if (opcion in aficionesSeleccionadas) {
                            aficionesSeleccionadas - opcion
                        } else {
                            aficionesSeleccionadas + opcion
                        }
                        aficionesGuardadas = nuevas.joinToString("|")
                        errorAficiones = ""
                    }
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { limpiarFormulario() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Borrar")
                    }

                    Button(
                        onClick = {
                            val errores = validarFormularioRegistro(
                                nombre = nombre,
                                apellidos = apellidos,
                                email = email,
                                telefono = telefono,
                                fechaNacimiento = fechaNacimiento,
                                aficionesSeleccionadas = aficionesSeleccionadas
                            )
                            errorNombre = errores.nombre
                            errorApellidos = errores.apellidos
                            errorEmail = errores.email
                            errorTelefono = errores.telefono
                            errorFecha = errores.fechaNacimiento
                            errorAficiones = errores.aficiones

                            if (errores.esValido) {
                                resumenEnviado = construirResumenRegistro(
                                    nombre = nombre,
                                    apellidos = apellidos,
                                    email = email,
                                    telefono = telefono,
                                    fechaNacimiento = fechaNacimiento,
                                    aficionesSeleccionadas = aficionesSeleccionadas
                                )
                                limpiarFormulario()
                                mostrarDialogoResumen = true
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Enviar")
                    }
                }
            }
        }

        HorizontalDivider()

        PieAlumno(nombreAlumno = "Ivan")
    }

    if (mostrarDialogoResumen) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoResumen = false },
            title = { Text("Registro completado") },
            text = { Text(resumenEnviado) },
            confirmButton = {
                TextButton(onClick = { mostrarDialogoResumen = false }) {
                    Text("Aceptar")
                }
            }
        )
    }
}

/**
 * Campo de texto reutilizable con etiqueta, ejemplo y mensaje de error.
 */
@Composable
fun CampoFormulario(
    valor: String,
    etiqueta: String,
    ejemplo: String,
    error: String,
    onCambio: (String) -> Unit,
    modifier: Modifier = Modifier,
    tipoTeclado: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        placeholder = { Text(ejemplo) },
        singleLine = true,
        isError = error.isNotEmpty(),
        supportingText = if (error.isNotEmpty()) {
            { Text(error) }
        } else {
            null
        },
        keyboardOptions = KeyboardOptions(keyboardType = tipoTeclado),
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * Grupo de 6 FilterChips con scroll horizontal para seleccionar aficiones.
 */
@Composable
fun SeccionAficiones(
    opciones: List<String>,
    seleccionadas: Set<String>,
    error: String,
    onAlternarOpcion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Selecciona tus aficiones",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            opciones.forEach { opcion ->
                FilterChip(
                    selected = opcion in seleccionadas,
                    onClick = { onAlternarOpcion(opcion) },
                    label = { Text(opcion) }
                )
            }
        }

        if (error.isNotEmpty()) {
            Text(
                text = error,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

/**
 * Pie con el nombre del alumno y su foto tipo carnet.
 */
@Composable
fun PieAlumno(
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
                .size(width = 64.dp, height = 82.dp)
                .clip(formaCarnet)
                .border(2.dp, MaterialTheme.colorScheme.primary, formaCarnet)
        )

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = "Alumno",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = nombreAlumno,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignInScreenPreview() {
    MyAppContent { innerPadding ->
        SignInScreen(modifier = Modifier.padding(innerPadding))
    }
}

/**
 * Opciones disponibles para los 6 FilterChips del formulario de registro.
 */
val OPCIONES_AFICIONES = listOf(
    "Fútbol",
    "Pádel",
    "Videojuegos",
    "Anime",
    "Música",
    "Cine"
)

/**
 * Errores de validación por cada campo del formulario de registro.
 */
data class ErroresRegistro(
    val nombre: String = "",
    val apellidos: String = "",
    val email: String = "",
    val telefono: String = "",
    val fechaNacimiento: String = "",
    val aficiones: String = ""
) {
    val esValido: Boolean
        get() = nombre.isEmpty() &&
            apellidos.isEmpty() &&
            email.isEmpty() &&
            telefono.isEmpty() &&
            fechaNacimiento.isEmpty() &&
            aficiones.isEmpty()
}

private val REGEX_NOMBRE = Regex("^[\\p{L}][\\p{L}\\s'-]{1,49}$")
private val REGEX_EMAIL = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
private val REGEX_TELEFONO = Regex("^(\\+\\d{1,3})?\\d{9}$")
private val REGEX_FECHA = Regex("^(\\d{2})/(\\d{2})/(\\d{4})$")

/**
 * Valida todos los campos del formulario de registro según el formato esperado de cada dato.
 */
fun validarFormularioRegistro(
    nombre: String,
    apellidos: String,
    email: String,
    telefono: String,
    fechaNacimiento: String,
    aficionesSeleccionadas: Set<String>
): ErroresRegistro {
    val nombreLimpio = nombre.trim()
    val apellidosLimpios = apellidos.trim()
    val emailLimpio = email.trim()
    val telefonoLimpio = telefono.trim().replace(" ", "")
    val fechaLimpia = fechaNacimiento.trim()

    val errorNombre = when {
        nombreLimpio.isEmpty() -> "El nombre es obligatorio."
        !REGEX_NOMBRE.matches(nombreLimpio) -> "Introduce un nombre válido (solo letras)."
        else -> ""
    }

    val errorApellidos = when {
        apellidosLimpios.isEmpty() -> "Los apellidos son obligatorios."
        !REGEX_NOMBRE.matches(apellidosLimpios) -> "Introduce apellidos válidos (solo letras)."
        else -> ""
    }

    val errorEmail = when {
        emailLimpio.isEmpty() -> "El email es obligatorio."
        !REGEX_EMAIL.matches(emailLimpio) -> "Formato de email no válido (ej: usuario@correo.com)."
        else -> ""
    }

    val errorTelefono = when {
        telefonoLimpio.isEmpty() -> "El teléfono es obligatorio."
        !REGEX_TELEFONO.matches(telefonoLimpio) -> "Introduce 9 dígitos (opcional prefijo +34)."
        else -> ""
    }

    val errorFecha = validarFechaNacimiento(fechaLimpia)

    val errorAficiones = if (aficionesSeleccionadas.isEmpty()) {
        "Selecciona al menos una afición."
    } else {
        ""
    }

    return ErroresRegistro(
        nombre = errorNombre,
        apellidos = errorApellidos,
        email = errorEmail,
        telefono = errorTelefono,
        fechaNacimiento = errorFecha,
        aficiones = errorAficiones
    )
}

/**
 * Comprueba que la fecha siga el formato DD/MM/AAAA, exista en el calendario y no sea futura.
 */
fun validarFechaNacimiento(fechaLimpia: String): String {
    if (fechaLimpia.isEmpty()) return "La fecha de nacimiento es obligatoria."

    val coincidencia = REGEX_FECHA.matchEntire(fechaLimpia)
        ?: return "Usa el formato DD/MM/AAAA (ej: 15/03/2004)."

    val dia = coincidencia.groupValues[1].toInt()
    val mes = coincidencia.groupValues[2].toInt()
    val anio = coincidencia.groupValues[3].toInt()

    val hoy = Calendar.getInstance()
    val anioActual = hoy.get(Calendar.YEAR)

    if (anio < 1900 || anio > anioActual) {
        return "El año debe estar entre 1900 y $anioActual."
    }
    if (mes !in 1..12) {
        return "El mes debe estar entre 01 y 12."
    }

    val calendario = Calendar.getInstance().apply {
        isLenient = false
        set(Calendar.YEAR, anio)
        set(Calendar.MONTH, mes - 1)
        set(Calendar.DAY_OF_MONTH, dia)
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }

    return try {
        val fechaIngresada = calendario.time
        if (fechaIngresada.after(hoy.time)) {
            "La fecha de nacimiento no puede ser futura."
        } else {
            ""
        }
    } catch (_: IllegalArgumentException) {
        "La fecha introducida no existe en el calendario."
    }
}

/**
 * Construye el texto de resumen que se muestra en el AlertDialog al enviar el formulario.
 */
fun construirResumenRegistro(
    nombre: String,
    apellidos: String,
    email: String,
    telefono: String,
    fechaNacimiento: String,
    aficionesSeleccionadas: Set<String>
): String {
    val listaOrdenada = OPCIONES_AFICIONES.filter { it in aficionesSeleccionadas }
    return buildString {
        appendLine("Nombre: ${nombre.trim()}")
        appendLine("Apellidos: ${apellidos.trim()}")
        appendLine("Email: ${email.trim()}")
        appendLine("Teléfono: ${telefono.trim()}")
        appendLine("Fecha de nacimiento: ${fechaNacimiento.trim()}")
        append("Aficiones: ${listaOrdenada.joinToString(", ")}")
    }
}
