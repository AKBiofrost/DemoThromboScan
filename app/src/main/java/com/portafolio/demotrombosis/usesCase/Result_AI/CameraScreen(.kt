package com.portafolio.demotrombosis.usesCase.Result_AI

// CameraScreen.kt

import android.content.ContentValues
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun CameraScreen(navController: NavController) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var imageCapture by remember { mutableStateOf<ImageCapture?>(null) }

    val previewView = remember { PreviewView(context) }

    // Inicializar cámara
    LaunchedEffect(Unit) {
        try {
            val cameraProvider = ProcessCameraProvider.getInstance(context).get()
            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(previewView.surfaceProvider)
            }

            val imageCaptureUseCase = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()

            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

            cameraProvider.unbindAll()
            cameraProvider.bindToLifecycle(
                lifecycleOwner,
                cameraSelector,
                preview,
                imageCaptureUseCase
            )

            imageCapture = imageCaptureUseCase

        } catch (e: Exception) {
            Log.e("CameraScreen", "Error al inicializar cámara", e)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        AndroidView(
            factory = { previewView },
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF1789EA) // Color de fondo personalizado
        ),onClick = {
            imageCapture?.let { capture ->
                // ✅ Tomar foto y manejar resultado
                takePhoto(context, capture) { uriString ->
                    uriString?.let { uri ->
                        navController.navigate("processing?imageUri=$uri") {
                            popUpTo("dashboard") { inclusive = false }
                        }
                    }
                }
            }
        }) {
            Text("Tomar foto")
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

// ✅ Función fuera del composable (mejor práctica)
private fun takePhoto(
    context: android.content.Context,
    imageCapture: ImageCapture,
    onPhotoTaken: (String?) -> Unit
) {
    val name = SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US).format(Date())

    val outputOptions = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        // Android 10+
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, name)
            put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
            put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/MiApp")
        }
        ImageCapture.OutputFileOptions.Builder(
            context.contentResolver,
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            contentValues
        ).build()
    } else {
        // Android 9-
        val file = File(
            context.getExternalFilesDir(Environment.DIRECTORY_PICTURES),
            "$name.jpg"
        )
        ImageCapture.OutputFileOptions.Builder(file).build()
    }

    imageCapture.takePicture(
        outputOptions,
        ContextCompat.getMainExecutor(context),
        object : ImageCapture.OnImageSavedCallback {
            override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                // ✅ Obtener URI de la imagen guardada
                val savedUri = output.savedUri
                val uriString = savedUri?.toString()

                // Regresar al hilo principal (aunque onImageSaved ya está en main)
                onPhotoTaken(uriString)
            }

            override fun onError(exception: ImageCaptureException) {
                Log.e("CameraScreen", "Error al guardar la foto", exception)
                onPhotoTaken(null)
            }
        }
    )
}