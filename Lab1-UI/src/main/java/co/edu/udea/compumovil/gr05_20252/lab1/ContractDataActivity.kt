package co.edu.udea.compumovil.gr05_20252.lab1

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class ContactDataActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ContactDataScreen() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDataScreen() {
    val ctx = LocalContext.current

    var telefono by rememberSaveable { mutableStateOf("") }
    var direccion by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var pais by rememberSaveable { mutableStateOf("") }
    var ciudad by rememberSaveable { mutableStateOf("") }

    var eTel by remember { mutableStateOf(false) }
    var eEmail by remember { mutableStateOf(false) }
    var ePais by remember { mutableStateOf(false) }

    val paisesLatam = listOf("Argentina","Bolivia","Brasil","Chile","Colombia","Costa Rica","Cuba","Ecuador","El Salvador","Guatemala","Honduras","México","Nicaragua","Panamá","Paraguay","Perú","República Dominicana","Uruguay","Venezuela")
    val ciudadesCO = listOf("Bogotá","Medellín","Cali","Barranquilla","Cartagena","Bucaramanga","Pereira","Cúcuta","Santa Marta","Manizales","Ibagué","Villavicencio","Pasto")

    var showPaisMenu by remember { mutableStateOf(false) }
    var showCiudadMenu by remember { mutableStateOf(false) }

    Scaffold(topBar = { TopAppBar(title = { Text("Información de contacto") }) }) { inner ->
        Column(Modifier.padding(inner).padding(16.dp)) {

            OutlinedTextField(
                value = telefono, onValueChange = { telefono = it; if (eTel && it.isNotBlank()) eTel=false },
                label = { Text("Teléfono *") }, singleLine = true, isError = eTel,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )
            if (eTel) Text("Campo obligatorio", color = MaterialTheme.colorScheme.error)

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = direccion, onValueChange = { direccion = it },
                label = { Text("Dirección") }, singleLine = true,
                keyboardOptions = KeyboardOptions(autoCorrect = false, imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = email, onValueChange = { email = it; if (eEmail && it.isNotBlank()) eEmail=false },
                label = { Text("Email *") }, singleLine = true, isError = eEmail,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )
            if (eEmail) Text("Campo obligatorio", color = MaterialTheme.colorScheme.error)

            Spacer(Modifier.height(12.dp))

            // País (Autocomplete simple con menú)
            ExposedDropdownMenuBox(expanded = showPaisMenu, onExpandedChange = { showPaisMenu = it }) {
                OutlinedTextField(
                    value = pais, onValueChange = { }, readOnly = true,
                    label = { Text("País *") }, isError = ePais,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showPaisMenu) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = showPaisMenu, onDismissRequest = { showPaisMenu = false }) {
                    paisesLatam.forEach { p ->
                        DropdownMenuItem(text = { Text(p) }, onClick = { pais = p; ePais=false; showPaisMenu=false })
                    }
                }
            }
            if (ePais) Text("Campo obligatorio", color = MaterialTheme.colorScheme.error)

            Spacer(Modifier.height(12.dp))

            // Ciudad (Autocomplete simple)
            ExposedDropdownMenuBox(expanded = showCiudadMenu, onExpandedChange = { showCiudadMenu = it }) {
                OutlinedTextField(
                    value = ciudad, onValueChange = { }, readOnly = true,
                    label = { Text("Ciudad") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCiudadMenu) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = showCiudadMenu, onDismissRequest = { showCiudadMenu = false }) {
                    ciudadesCO.forEach { c ->
                        DropdownMenuItem(text = { Text(c) }, onClick = { ciudad = c; showCiudadMenu=false })
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    eTel = telefono.isBlank()
                    eEmail = email.isBlank()
                    ePais = pais.isBlank()

                    if (!eTel && !eEmail && !ePais) {
                        Log.i("Lab1", "Información de contacto:")
                        Log.i("Lab1", "Teléfono: ${telefono.trim()}")
                        if (direccion.isNotBlank()) Log.i("Lab1", "Dirección: ${direccion.trim()}")
                        Log.i("Lab1", "Email: ${email.trim()}")
                        Log.i("Lab1", "País: $pais")
                        if (ciudad.isNotBlank()) Log.i("Lab1", "Ciudad: $ciudad")
                        Toast.makeText(ctx, "Validado. Revisa Logcat (tag: Lab1)", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(ctx, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Guardar") }
        }
    }
}
