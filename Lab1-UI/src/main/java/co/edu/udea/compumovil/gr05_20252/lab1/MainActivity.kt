package co.edu.udea.compumovil.gr05_20252.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
        topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(id = R.string.lab1_ui_title)) }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.androidlab),
                contentDescription = stringResource(id = R.string.app_logo_content_description),
                modifier = Modifier.size(150.dp)
            )

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = { ctx.startActivity(Intent(ctx, PersonalDataActivity::class.java)) },
                modifier = Modifier.fillMaxWidth()
            ) { Text(stringResource(id = R.string.personal_data)) }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = { ctx.startActivity(Intent(ctx, ContactDataActivity::class.java)) },
                modifier = Modifier.fillMaxWidth()
            ) { Text(stringResource(id = R.string.contact_data)) }
        }
    }
}
