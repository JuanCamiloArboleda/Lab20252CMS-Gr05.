package co.edu.udea.compumovil.gr05_20252.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MainScreen() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val ctx = LocalContext.current
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Lab 1 - UI") }) }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = { ctx.startActivity(Intent(ctx, PersonalDataActivity::class.java)) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Datos personales") }

            Spacer(Modifier.height(12.dp))

            // Si tu clase se llama ContractDataActivity, cambia aquí ContactDataActivity por ContractDataActivity
            Button(
                onClick = { ctx.startActivity(Intent(ctx, ContactDataActivity::class.java)) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Datos de contacto") }
        }
    }
}
