package com.portafolio.demotrombosis.usesCase.splashScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.portafolio.demotrombosis.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_logo), // Asegúrate de tener un logo en res/drawable
            contentDescription = "Logo",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxSize(),
        )
    }

    LaunchedEffect(Unit) {
        delay(2000) // 2 segundos
        navController.navigate("login") {
            popUpTo("splash") { inclusive = true }
        }
    }
}