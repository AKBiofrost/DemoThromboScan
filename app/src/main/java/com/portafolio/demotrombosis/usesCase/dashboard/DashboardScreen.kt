package com.portafolio.demotrombosis.usesCase.dashboard

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandIn
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.google.accompanist.permissions.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import android.Manifest
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.ui.graphics.vector.ImageVector

// En DashboardScreen.kt
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    initialImageUri: String? = null
) {
    val context = LocalContext.current

    var imageUri by remember { mutableStateOf<Uri?>(initialImageUri?.let { Uri.parse(it) }) }

    val cameraPermissionState = rememberPermissionState(
        permission = Manifest.permission.CAMERA
    )

    val pickImageLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            navController.navigate("processing?imageUri=$it")
        }
    }

    // 👇 Ahora con múltiples tabs
    val tabs = listOf(
        BottomTab(0, "Inicio", Icons.Default.Home),
        BottomTab(1, "Escanear", Icons.Default.PhotoCamera),
        BottomTab(2, "Historial", Icons.Default.History),
        BottomTab(3, "Perfil", Icons.Default.Person)
    )

    var selectedTab by remember { mutableStateOf(0) }


    Scaffold(
        bottomBar = {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                tabs.forEach { tab ->
                    val isSelected = selectedTab == tab.id
                    IconButton(
                        onClick = { selectedTab = tab.id },
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(36.dp)
                        ) {
                            // ✨ Animación líquida: círculo suave al seleccionar
                            this@BottomAppBar.AnimatedVisibility(
                                visible = isSelected,
                                enter = fadeIn() + expandIn(expandFrom = Alignment.Center),
                                exit = fadeOut() + shrinkOut(shrinkTowards = Alignment.Center)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        // Forzamos directamente tu color exacto con transparencia
                                        .background(Color(0xFF1789EA).copy(alpha = 0.2f))
                                )
                            }

                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.label,
                                tint = if (isSelected) {
                                    // Forzamos directamente tu color exacto para el icono seleccionado
                                    Color(0xFF1789EA)
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }
        }

    ) { paddingValues ->

        // Contenido principal (solo mostramos algo en "Inicio" por ahora)
        when (selectedTab) {
            0 -> {
                // Pantalla principal (tu contenido actual)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Text(
                        text = "¡Bienvenido!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    // Card: Subir imagen
                    Card(
                        onClick = {
                            pickImageLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                       // tonalElevation = 10.dp
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Icon(
                                imageVector = Icons.Default.UploadFile,
                                contentDescription = null,
                                tint = Color(0xFF4285F4),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Subir imagen",
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF4285F4),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }

                    // Card: Tomar foto
                    Card(
                        onClick = {
                            if (cameraPermissionState.status.isGranted) {
                                navController.navigate("camera")
                            } else {
                                cameraPermissionState.launchPermissionRequest()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                       // tonalElevation = 10.dp
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Icon(
                                imageVector = Icons.Default.PhotoCamera,
                                contentDescription = null,
                                tint = Color(0xFF4285F4),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Tomar foto",
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF4285F4),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }

                    imageUri?.let { uri ->
                        Image(
                            painter = rememberAsyncImagePainter(uri),
                            contentDescription = "Imagen procesada",
                            modifier = Modifier
                                .size(200.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }
            1 -> {
                // Escanear → redirigir o mostrar cámara
                LaunchedEffect(Unit) {
                    if (cameraPermissionState.status.isGranted) {
                        navController.navigate("camera")
                    } else {
                        cameraPermissionState.launchPermissionRequest()
                    }
                }
            }
            2 -> {
                // Historial
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Historial de análisis", style = MaterialTheme.typography.titleLarge)
                }
            }
            3 -> {
                // Perfil
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Tu perfil", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

// Clase auxiliar para organizar las pestañas
data class BottomTab(
    val id: Int,
    val label: String,
    val icon: ImageVector
)