package co.edu.udea.compumovil.gr05_20252.lab1

import android.content.res.Configuration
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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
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
    val focusManager = LocalFocusManager.current
    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT
    val scrollState = rememberScrollState()

    var telefono by rememberSaveable { mutableStateOf("") }
    var direccion by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var pais by rememberSaveable { mutableStateOf("") }
    var ciudad by rememberSaveable { mutableStateOf("") }

    var eTel by remember { mutableStateOf(false) }
    var eEmail by remember { mutableStateOf(false) }
    var ePais by remember { mutableStateOf(false) }

    val paisesLatam = stringArrayResource(id = R.array.countries_latam_array).toList()
    val ciudadesCO = stringArrayResource(id = R.array.cities_co_array).toList()

    var showPaisMenu by remember { mutableStateOf(false) }
    var showCiudadMenu by remember { mutableStateOf(false) }

    val validationErrorToastText = stringResource(id = R.string.validation_error_toast)
    val validationSuccessToastText = stringResource(id = R.string.validation_success_toast)

    val onSaveClick = {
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
            Toast.makeText(ctx, validationSuccessToastText, Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(ctx, validationErrorToastText, Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(id = R.string.contact_info_title)) }) }) { innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(scrollState)
                .fillMaxSize()
        ) {
            if (isPortrait) {
                // -------- Teléfono --------
                OutlinedTextField(
                    value = telefono, onValueChange = { telefono = it; if (eTel && it.isNotBlank()) eTel=false },
                    label = { Text(stringResource(id = R.string.phone_label)) }, singleLine = true, isError = eTel,
                    leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth()
                )
                if (eTel) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)

                Spacer(Modifier.height(12.dp))

                // -------- Dirección --------
                OutlinedTextField(
                    value = direccion, onValueChange = { direccion = it },
                    label = { Text(stringResource(id = R.string.address_label)) }, singleLine = true,
                    leadingIcon = { Icon(Icons.Filled.Home, contentDescription = null) },
                    keyboardOptions = KeyboardOptions(autoCorrect = false, imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                // -------- Email --------
                OutlinedTextField(
                    value = email, onValueChange = { email = it; if (eEmail && it.isNotBlank()) eEmail=false },
                    label = { Text(stringResource(id = R.string.email_label)) }, singleLine = true, isError = eEmail,
                    leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth()
                )
                if (eEmail) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)

                Spacer(Modifier.height(12.dp))

                // -------- País --------
                ExposedDropdownMenuBox(expanded = showPaisMenu, onExpandedChange = { showPaisMenu = !showPaisMenu }) {
                    OutlinedTextField(
                        value = pais, onValueChange = { }, readOnly = true,
                        label = { Text(stringResource(id = R.string.country_label)) }, isError = ePais,
                        leadingIcon = { Icon(Icons.Filled.Public, contentDescription = null) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showPaisMenu) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(expanded = showPaisMenu, onDismissRequest = { showPaisMenu = false }) {
                        paisesLatam.forEach { p ->
                            DropdownMenuItem(text = { Text(p) }, onClick = { pais = p; ePais=false; showPaisMenu=false; focusManager.moveFocus(FocusDirection.Down) })
                        }
                    }
                }
                if (ePais) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)

                Spacer(Modifier.height(12.dp))

                // -------- Ciudad --------
                ExposedDropdownMenuBox(expanded = showCiudadMenu, onExpandedChange = { showCiudadMenu = !showCiudadMenu }) {
                    OutlinedTextField(
                        value = ciudad, onValueChange = { }, readOnly = true,
                        label = { Text(stringResource(id = R.string.city_label)) },
                        leadingIcon = { Icon(Icons.Filled.LocationCity, contentDescription = null) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCiudadMenu) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(expanded = showCiudadMenu, onDismissRequest = { showCiudadMenu = false }) {
                        ciudadesCO.forEach { c ->
                            DropdownMenuItem(text = { Text(c) }, onClick = { ciudad = c; showCiudadMenu=false; focusManager.clearFocus() })
                        }
                    }
                }
            } else { // Landscape Mode
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(Modifier.weight(1f)) {
                        OutlinedTextField(
                            value = telefono, onValueChange = { telefono = it; if (eTel && it.isNotBlank()) eTel=false },
                            label = { Text(stringResource(id = R.string.phone_label)) }, singleLine = true, isError = eTel,
                            leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
                            keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Right) }),
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (eTel) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)
                    }
                    Column(Modifier.weight(1f)) {
                        OutlinedTextField(
                            value = email, onValueChange = { email = it; if (eEmail && it.isNotBlank()) eEmail=false },
                            label = { Text(stringResource(id = R.string.email_label)) }, singleLine = true, isError = eEmail,
                            leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                            keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (eEmail) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)
                    }
                }

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = direccion, onValueChange = { direccion = it },
                    label = { Text(stringResource(id = R.string.address_label)) }, singleLine = true,
                    leadingIcon = { Icon(Icons.Filled.Home, contentDescription = null) },
                    keyboardOptions = KeyboardOptions(autoCorrect = false, imeAction = ImeAction.Next),
                     keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(Modifier.weight(1f)) {
                        ExposedDropdownMenuBox(expanded = showPaisMenu, onExpandedChange = { showPaisMenu = !showPaisMenu }) {
                            OutlinedTextField(
                                value = pais, onValueChange = { }, readOnly = true,
                                label = { Text(stringResource(id = R.string.country_label)) }, isError = ePais,
                                leadingIcon = { Icon(Icons.Filled.Public, contentDescription = null) },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showPaisMenu) },
                                modifier = Modifier.menuAnchor().fillMaxWidth()
                            )
                            ExposedDropdownMenu(expanded = showPaisMenu, onDismissRequest = { showPaisMenu = false }) {
                                paisesLatam.forEach { p ->
                                    DropdownMenuItem(text = { Text(p) }, onClick = { pais = p; ePais=false; showPaisMenu=false; focusManager.moveFocus(FocusDirection.Right) })
                                }
                            }
                        }
                        if (ePais) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)
                    }
                    Column(Modifier.weight(1f)) {
                        ExposedDropdownMenuBox(expanded = showCiudadMenu, onExpandedChange = { showCiudadMenu = !showCiudadMenu }) {
                            OutlinedTextField(
                                value = ciudad, onValueChange = { }, readOnly = true,
                                label = { Text(stringResource(id = R.string.city_label)) },
                                leadingIcon = { Icon(Icons.Filled.LocationCity, contentDescription = null) },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCiudadMenu) },
                                modifier = Modifier.menuAnchor().fillMaxWidth()
                            )
                            ExposedDropdownMenu(expanded = showCiudadMenu, onDismissRequest = { showCiudadMenu = false }) {
                                ciudadesCO.forEach { c ->
                                    DropdownMenuItem(text = { Text(c) }, onClick = { ciudad = c; showCiudadMenu=false; focusManager.clearFocus() })
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            if (isPortrait) {
                Button(onClick = onSaveClick, modifier = Modifier.fillMaxWidth()) { Text(stringResource(id = R.string.save_button)) }
            } else {
                 Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                    Button(onClick = onSaveClick, modifier = Modifier.widthIn(min = 120.dp)) { Text(stringResource(id = R.string.save_button)) }
                }
            }
        }
    }
}
