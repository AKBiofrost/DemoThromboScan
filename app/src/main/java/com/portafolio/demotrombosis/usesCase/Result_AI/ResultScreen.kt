package com.portafolio.demotrombosis.usesCase.Result_AI

// ResultScreen.kt

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import com.portafolio.demotrombosis.data.toAppColors


@Composable
fun ResultScreen(
    navController: NavController,
    imageUri: String
) {
    val context = LocalContext.current
    val uri = Uri.parse(imageUri)
    val appColors = MaterialTheme.colorScheme.toAppColors() // ✅

    fun simulateThrombosisDetection(): Boolean {
        return true // ✅ devuelve Boolean
    }
    val isThrombosisDetected by remember { mutableStateOf(simulateThrombosisDetection()) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Image(
            painter = rememberAsyncImagePainter(uri),
            contentDescription = "Imagen ecográfica",
            modifier = Modifier
                .size(280.dp)
                .padding(bottom = 24.dp),
            contentScale = ContentScale.Fit
        )

        if (isThrombosisDetected) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "ECO: Trombosis detectada",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Recomendación: Ir a flebólogo",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        } else {
            // ✅ Usamos appColors.successContainer
            Card(
                colors = CardDefaults.cardColors(containerColor = appColors.successContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "No se detectó trombosis",
                        style = MaterialTheme.typography.titleLarge,
                        color = appColors.onSuccessContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Sin hallazgos relevantes",
                        style = MaterialTheme.typography.bodyMedium,
                        color = appColors.onSuccessContainer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF1789EA) // Color de fondo personalizado
        ),
            onClick = { navController.popBackStack() }) {
            Text("Volver al inicio")
        }
    }

}