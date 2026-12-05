package com.portafolio.demotrombosis.usesCase.splashScreen

data class OnboardingScreen(
    val title: String,
    val description: String,
    val icon: Int // Puedes usar un drawable resource o un Composable si prefieres
)