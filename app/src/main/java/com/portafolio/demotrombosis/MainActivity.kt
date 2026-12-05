package com.portafolio.demotrombosis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.portafolio.demotrombosis.usesCase.Result_AI.CameraScreen
import com.portafolio.demotrombosis.usesCase.Result_AI.ProcessingScreen
import com.portafolio.demotrombosis.usesCase.Result_AI.ResultScreen
import com.portafolio.demotrombosis.usesCase.dashboard.DashboardScreen
import com.portafolio.demotrombosis.usesCase.login.LoginScreen
import com.portafolio.demotrombosis.usesCase.splashScreen.OnboardingCarousel
import com.portafolio.demotrombosis.usesCase.splashScreen.OnboardingScreen
import com.portafolio.demotrombosis.usesCase.splashScreen.SplashScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MyApp()
            }
        }
    }

    @Composable
    fun MyApp() {
        var showOnboarding by remember { mutableStateOf(true) }

        if (showOnboarding) {
            OnboardingScreenContent(
                onFinish = { showOnboarding = false }
            )
        } else {
            MainAppContent() // Tu app principal
        }
    }

    @Composable
    fun OnboardingScreenContent(onFinish: () -> Unit) {
        val onboardingData = listOf(
            OnboardingScreen(
                title = "Gestión Avanzada de Trombosis",
                description = "Accede a herramientas clínicas especializadas para la identificación rápida de riesgos y protocolos actualizados.",
                icon = R.drawable.venas // Asegúrate de tener este drawable
            ),
            OnboardingScreen(
                title = "Evaluación y Alertas en Tiempo Real",
                description = "Utiliza algoritmos médicos y guías clínicas para un seguimiento preciso y seguro de tus pacientes.",
                icon = R.drawable.venas
            ),
            OnboardingScreen(
                title = "Listo para optimizar la atención",
                description = "Comienza a mejorar los resultados clínicos y la educación del paciente desde la palma de tu mano.",
                icon = R.drawable.venas
            )
        )

        OnboardingCarousel(
            onboardingScreens = onboardingData,
            onFinish = onFinish
        )
    }

    @Composable
    fun MainAppContent() {
        // Tu contenido principal aquí
        MaterialTheme {
            Surface(modifier = Modifier.fillMaxSize()) {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "splash") {
                    composable("splash") { SplashScreen(navController) }
                    composable("login") { LoginScreen(navController) }
                    composable("dashboard") { DashboardScreen(navController) }
                    composable("camera") { CameraScreen(navController) }
                    composable("processing?imageUri={imageUri}") { backStackEntry ->
                        val imageUri =
                            checkNotNull(backStackEntry.arguments?.getString("imageUri"))
                        ProcessingScreen(navController, imageUri)
                    }
                    composable("result?imageUri={imageUri}") { backStackEntry ->
                        val imageUri =
                            checkNotNull(backStackEntry.arguments?.getString("imageUri"))
                        ResultScreen(navController, imageUri)
                    }
                }
            }
        }
    }
}
