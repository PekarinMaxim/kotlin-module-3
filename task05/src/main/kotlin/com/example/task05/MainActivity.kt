package com.example.task05

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private const val HOME = "Home"
private const val DETAILS = "Details"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            MaterialTheme {
                Scaffold { insets -> AppNavigation(Modifier.padding(insets)) }
            }
        }
    }
}

@Composable
private fun AppNavigation(modifier: Modifier) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = HOME, modifier = modifier.fillMaxSize()) {
        composable(HOME) {
            Page("Главная", "Отсюда можно перейти к информационному экрану.", "Открыть детали") {
                navController.navigate(DETAILS) { launchSingleTop = true }
            }
        }
        composable(DETAILS) {
            Page("Детали", "У каждого экрана свой маршрут. Этот экран открыт по маршруту Details.", "Назад") {
                navController.popBackStack()
            }
        }
    }
}

@Composable
private fun Page(title: String, description: String, action: String, onAction: () -> Unit) {
    Box(Modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
        Card(Modifier.widthIn(max = 390.dp).fillMaxWidth()) {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(title, style = MaterialTheme.typography.headlineMedium)
                Text(description, style = MaterialTheme.typography.bodyLarge)
                Button(onClick = onAction) { Text(action) }
            }
        }
    }
}
