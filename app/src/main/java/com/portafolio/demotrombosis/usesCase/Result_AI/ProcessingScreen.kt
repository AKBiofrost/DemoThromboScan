package com.portafolio.demotrombosis.usesCase.Result_AI

// ProcessingScreen.kt

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
// ProcessingScreen.kt
fun ProcessingScreen(
    navController: NavController,
    imageUri: String
) {
    LaunchedEffect(imageUri) {
        delay(3000) // Simular procesamiento

        // 👉 Ir a la pantalla de resultado, no al dashboard
        navController.navigate("result?imageUri=$imageUri") {
            popUpTo("processing") { inclusive = true }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Analizando eco con IA...",
            style = MaterialTheme.typography.titleMedium
        )
    }
}