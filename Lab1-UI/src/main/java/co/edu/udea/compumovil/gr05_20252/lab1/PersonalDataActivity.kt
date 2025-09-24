@file:OptIn(ExperimentalMaterial3Api::class)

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
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.material3.CenterAlignedTopAppBar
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
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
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
    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    var nombres by rememberSaveable { mutableStateOf("") }
    var apellidos by rememberSaveable { mutableStateOf("") }
    var sexo by rememberSaveable { mutableStateOf<String?>(null) }
    var escolaridad by rememberSaveable { mutableStateOf<String?>(null) }

    var showDate by rememberSaveable { mutableStateOf(false) }
    var fecha by rememberSaveable { mutableStateOf<LocalDate?>(null) }

    var eNom by remember { mutableStateOf(false) }
    var eApe by remember { mutableStateOf(false) }
    var eFec by remember { mutableStateOf(false) }

    val niveles = stringArrayResource(id = R.array.education_levels_array).toList()
    var menuEscolaridad by remember { mutableStateOf(false) }

    val fmt = remember { DateTimeFormatter.ofPattern("dd/MM/yyyy") }
    val dp = rememberDatePickerState()

    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(id = R.string.personal_info_title)) }) }) { innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(scroll)
                .imePadding()
        ) {
            // -------- Nombres y Apellidos --------
            if (isPortrait) {
                OutlinedTextField(
                    value = nombres,
                    onValueChange = { nombres = it; if (eNom && it.isNotBlank()) eNom = false },
                    label = { Text(stringResource(id = R.string.first_name_label)) },
                    leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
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
                if (eNom) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = apellidos,
                    onValueChange = { apellidos = it; if (eApe && it.isNotBlank()) eApe = false },
                    label = { Text(stringResource(id = R.string.last_name_label)) },
                    leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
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
                if (eApe) Text(stringResource(id = R.string.required_field_error), color = MaterialTheme.colorScheme.error)

            } else {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = nombres,
                        onValueChange = { nombres = it; if (eNom && it.isNotBlank()) eNom = false },
                        label = { Text(stringResource(id = R.string.first_name_label)) },
                        leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                        singleLine = true,
                        isError = eNom,
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words,
                            autoCorrect = false,
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Right) }),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = apellidos,
                        onValueChange = { apellidos = it; if (eApe && it.isNotBlank()) eApe = false },
                        label = { Text(stringResource(id = R.string.last_name_label)) },
                        leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                        singleLine = true,
                        isError = eApe,
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words,
                            autoCorrect = false,
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) }),
                        modifier = Modifier.weight(1f)
                    )
                }
                if (eNom) Text(stringResource(id = R.string.first_name_required_error_landscape), color = MaterialTheme.colorScheme.error)
                if (eApe) Text(stringResource(id = R.string.last_name_required_error_landscape), color = MaterialTheme.colorScheme.error)
            }

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(8.dp))

            // -------- Sexo --------
            if (isPortrait) {
                Text(stringResource(id = R.string.gender_section_label), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Start)
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) { 
                    val maleText = stringResource(id = R.string.gender_male)
                    val femaleText = stringResource(id = R.string.gender_female)
                    val otherText = stringResource(id = R.string.gender_other)

                    RadioWithLabel(selected = sexo == maleText, onClick = { sexo = maleText }, text = maleText)
                    Spacer(Modifier.width(24.dp))
                    RadioWithLabel(selected = sexo == femaleText, onClick = { sexo = femaleText }, text = femaleText)
                    Spacer(Modifier.width(24.dp))
                    RadioWithLabel(selected = sexo == otherText, onClick = { sexo = otherText }, text = otherText)
                }
            } else { 
                Text(stringResource(id = R.string.gender_section_label), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
                Spacer(Modifier.height(6.dp))
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val maleText = stringResource(id = R.string.gender_male)
                        val femaleText = stringResource(id = R.string.gender_female)
                        val otherText = stringResource(id = R.string.gender_other)

                        RadioWithLabel(selected = sexo == maleText, onClick = { sexo = maleText }, text = maleText)
                        Spacer(Modifier.width(24.dp))
                        RadioWithLabel(selected = sexo == femaleText, onClick = { sexo = femaleText }, text = femaleText)
                        Spacer(Modifier.width(24.dp))
                        RadioWithLabel(selected = sexo == otherText, onClick = { sexo = otherText }, text = otherText)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(8.dp))

            // -------- Fecha de nacimiento --------
            if (isPortrait) {
                OutlinedTextField(
                    value = fecha?.format(fmt) ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(stringResource(id = R.string.birth_date_label)) },
                    leadingIcon = { Icon(Icons.Filled.Cake, contentDescription = null) },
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
                if (eFec) Text(stringResource(id = R.string.birth_date_select_error), color = MaterialTheme.colorScheme.error)
            } else { 
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        OutlinedTextField(
                            value = fecha?.format(fmt) ?: "",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(stringResource(id = R.string.birth_date_label)) },
                            leadingIcon = { Icon(Icons.Filled.Cake, contentDescription = null) },
                            trailingIcon = {
                                IconButton(onClick = { showDate = true }) {
                                    Icon(Icons.Filled.DateRange, contentDescription = null)
                                }
                            },
                            singleLine = true,
                            isError = eFec,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Down) }),
                            modifier = Modifier.width(300.dp)
                        )
                        if (eFec) Text(stringResource(id = R.string.birth_date_select_error), color = MaterialTheme.colorScheme.error)
                    }
                }
            }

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
                        }) { Text(stringResource(id = R.string.dialog_ok_button)) }
                    },
                    dismissButton = { Button(onClick = { showDate = false }) { Text(stringResource(id = R.string.dialog_cancel_button)) } },
                    properties = DialogProperties(usePlatformDefaultWidth = true)
                ) {
                    DatePicker(state = dp)
                }
            }

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(8.dp))

            // -------- Escolaridad --------
            var fieldText by rememberSaveable { mutableStateOf(escolaridad ?: "") }
            LaunchedEffect(escolaridad, niveles) {
                val currentEscolaridad = escolaridad
                if (currentEscolaridad != null && niveles.contains(currentEscolaridad)) {
                     fieldText = currentEscolaridad
                } else if (currentEscolaridad != null) {
                    // If currentEscolaridad is in a different language, try to find its equivalent or default
                }
            }

            if (isPortrait) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = fieldText, 
                        onValueChange = {}, 
                        readOnly = true,
                        label = { Text(stringResource(id = R.string.education_level_label)) },
                        leadingIcon = { Icon(Icons.Filled.School, contentDescription = null) },
                        trailingIcon = {
                            IconButton(onClick = { menuEscolaridad = true }) {
                                Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    DropdownMenu(
                        expanded = menuEscolaridad,
                        onDismissRequest = { menuEscolaridad = false },
                        modifier = Modifier.fillMaxWidth() 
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
            } else { // Landscape
                Box(modifier = Modifier.width(300.dp)) {
                    OutlinedTextField(
                        value = fieldText, 
                        onValueChange = {}, 
                        readOnly = true,
                        label = { Text(stringResource(id = R.string.education_level_label)) },
                        leadingIcon = { Icon(Icons.Filled.School, contentDescription = null) },
                        trailingIcon = {
                            IconButton(onClick = { menuEscolaridad = true }) {
                                Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    DropdownMenu(
                        expanded = menuEscolaridad,
                        onDismissRequest = { menuEscolaridad = false },
                        modifier = Modifier.width(300.dp) 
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
            }

            Spacer(Modifier.height(24.dp))

            // -------- Botón --------
            val onButtonClick = {
                eNom = nombres.isBlank()
                eApe = apellidos.isBlank()
                eFec = (fecha == null)

                if (!eNom && !eApe && !eFec) {
                    Log.i("Lab1", "Información personal:")
                    Log.i("Lab1", "${nombres.trim()} ${apellidos.trim()}")
                    if (!sexo.isNullOrBlank()) Log.i("Lab1", sexo!!)
                    Log.i("Lab1", "Nació el ${fecha!!.format(fmt)}")
                    if (!escolaridad.isNullOrBlank()) Log.i("Lab1", escolaridad!!)
                    Toast.makeText(ctx, ctx.getString(R.string.validation_success_toast), Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(ctx, ctx.getString(R.string.validation_error_toast), Toast.LENGTH_SHORT).show()
                }
            }

            if (isPortrait) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Button(onClick = onButtonClick) { Text(stringResource(id = R.string.next_button)) }
                }
            } else { // Landscape
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                    Button(
                        onClick = onButtonClick,
                        modifier = Modifier.widthIn(min = 120.dp, max = 200.dp)
                    ) { Text(stringResource(id = R.string.next_button)) }
                }
            }

            Spacer(Modifier.height(12.dp))
            Text(stringResource(id = R.string.required_fields_asterisk_note), style = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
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
