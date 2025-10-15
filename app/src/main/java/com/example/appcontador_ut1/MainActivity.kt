package com.example.appcontador_ut1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF85002E),
                    onPrimary = Color.White,
                    primaryContainer = Color(0xFFC80147),
                    onPrimaryContainer = Color.White,
                    secondary = Color(0xFF03DAC5),
                    onSecondary = Color.Black,
                    secondaryContainer = Color(0xFF80EDE2),
                    onSecondaryContainer = Color.Black
                )
            ) {
                ContadorApp()
            }
        }
    }
}

@Composable
fun ContadorApp() {
    var contador by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Contador: $contador",
            fontSize = 32.sp,
            color = Color.Black
        )

        if (contador >= 10) {
            Text(
                text = "Meta alcanzada!",
                fontSize = 24.sp,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            // Botón - (carmesí)
            Button(
                onClick = { contador-- },
                modifier = Modifier.padding(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text("−")
            }

            // Botón + (carmesí)
            Button(
                onClick = { contador++ },
                modifier = Modifier.padding(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text("+")
            }

            // Botón Reset (turquesa)
            Button(
                onClick = { contador = 0 },
                modifier = Modifier.padding(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    disabledContainerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Text("Reset")
            }
        }
    }
}