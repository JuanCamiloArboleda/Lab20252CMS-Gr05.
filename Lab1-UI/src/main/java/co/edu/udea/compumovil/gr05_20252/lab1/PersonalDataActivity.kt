@file:OptIn(ExperimentalMaterial3Api::class)

package co.edu.udea.compumovil.gr05_20252.lab1

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class PersonalDataActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PersonalDataScreen() }
    }
}

@Composable
fun PersonalDataScreen() {
    val ctx = LocalContext.current
    val focus = LocalFocusManager.current
    val scroll = rememberScrollState()

    var nombres by rememberSaveable { mutableStateOf("") }
    var apellidos by rememberSaveable { mutableStateOf("") }
    var sexo by rememberSaveable { mutableStateOf<String?>(null) }
    var escolaridad by rememberSaveable { mutableStateOf<String?>(null) }

    var showDate by rememberSaveable { mutableStateOf(false) }
    var fecha by rememberSaveable { mutableStateOf<LocalDate?>(null) }

    var eNom by remember { mutableStateOf(false) }
    var eApe by remember { mutableStateOf(false) }
    var eFec by remember { mutableStateOf(false) }

    val niveles = listOf("Primaria","Secundaria","Técnica","Tecnológica","Pregrado","Posgrado")
    var menuEscolaridad by remember { mutableStateOf(false) }

    val fmt = remember { DateTimeFormatter.ofPattern("dd/MM/yyyy") }
    val dp = rememberDatePickerState()

    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text("Información personal") }) }) { inner ->
        Column(
            Modifier
                .padding(inner)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(scroll)
                .imePadding(),
            horizontalAlignment = Alignment.Start
        ) {
            OutlinedTextField(
                value = nombres,
                onValueChange = { nombres = it; if (eNom && it.isNotBlank()) eNom = false },
                label = { Text("Nombres *") },
                singleLine = true,
                isError = eNom,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    autoCorrect = false,
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) }),
                modifier = Modifier.fillMaxWidth()
            )
            if (eNom) Text("Este campo es obligatorio", color = MaterialTheme.colorScheme.error)

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = apellidos,
                onValueChange = { apellidos = it; if (eApe && it.isNotBlank()) eApe = false },
                label = { Text("Apellidos *") },
                singleLine = true,
                isError = eApe,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    autoCorrect = false,
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) }),
                modifier = Modifier.fillMaxWidth()
            )
            if (eApe) Text("Este campo es obligatorio", color = MaterialTheme.colorScheme.error)

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(8.dp))

            Text("Sexo (opcional)")
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioWithLabel(selected = sexo == "Masculino", onClick = { sexo = "Masculino" }, text = "Masculino")
                Spacer(Modifier.weight(1f))
                RadioWithLabel(selected = sexo == "Femenino", onClick = { sexo = "Femenino" }, text = "Femenino")
                Spacer(Modifier.weight(1f))
                RadioWithLabel(selected = sexo == "Otro", onClick = { sexo = "Otro" }, text = "Otro")
            }

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = fecha?.format(fmt) ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Fecha de nacimiento *") },
                trailingIcon = {
                    IconButton(onClick = { showDate = true }) {
                        Icon(Icons.Filled.DateRange, contentDescription = null)
                    }
                },
                singleLine = true,
                isError = eFec,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) }),
                modifier = Modifier.fillMaxWidth()
            )
            if (eFec) Text("Selecciona la fecha", color = MaterialTheme.colorScheme.error)

            if (showDate) {
                DatePickerDialog(
                    onDismissRequest = { showDate = false },
                    confirmButton = {
                        Button(onClick = {
                            dp.selectedDateMillis?.let {
                                fecha = Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
                                eFec = false
                            }
                            showDate = false
                        }) { Text("OK") }
                    },
                    dismissButton = { Button(onClick = { showDate = false }) { Text("Cancelar") } },
                    properties = DialogProperties(usePlatformDefaultWidth = true)
                ) {
                    DatePicker(state = dp)
                }
            }

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(8.dp))

            // Dropdown de escolaridad (sin ExposedDropdownMenu/menuAnchor)
            var fieldText by rememberSaveable { mutableStateOf(escolaridad ?: "") }
            Box {
                OutlinedTextField(
                    value = fieldText,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Grado de escolaridad (opcional)") },
                    trailingIcon = {
                        IconButton(onClick = { menuEscolaridad = true }) {
                            Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                DropdownMenu(
                    expanded = menuEscolaridad,
                    onDismissRequest = { menuEscolaridad = false }
                ) {
                    niveles.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item) },
                            onClick = {
                                escolaridad = item
                                fieldText = item
                                menuEscolaridad = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    eNom = nombres.isBlank()
                    eApe = apellidos.isBlank()
                    eFec = (fecha == null)

                    if (!eNom && !eApe && !eFec) {
                        Log.i("Lab1", "Información personal:")
                        Log.i("Lab1", "${nombres.trim()} ${apellidos.trim()}")
                        if (!sexo.isNullOrBlank()) Log.i("Lab1", sexo!!)
                        Log.i("Lab1", "Nació el ${fecha!!.format(fmt)}")
                        if (!escolaridad.isNullOrBlank()) Log.i("Lab1", escolaridad!!)
                        Toast.makeText(ctx, "Validado. Revisa Logcat (tag: Lab1).", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(ctx, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Siguiente") }

            Spacer(Modifier.height(12.dp))
            Text("Campos con * son obligatorios", style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RadioWithLabel(
    selected: Boolean,
    onClick: () -> Unit,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = selected, onClick = onClick)
        Text(text)
    }
}
