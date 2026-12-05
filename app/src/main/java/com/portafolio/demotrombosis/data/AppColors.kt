package com.portafolio.demotrombosis.data

// AppColors.kt

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

data class AppColors(
    val successContainer: Color,
    val onSuccessContainer: Color
)

@Composable
fun ColorScheme.toAppColors(): AppColors = AppColors(
    successContainer = Color(0xFFA7F3D0), // verde suave (ej. tailwind emerald-300)
    onSuccessContainer = Color(0xFF065F46)  // verde oscuro (emerald-900)
)