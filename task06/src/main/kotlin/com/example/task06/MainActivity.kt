package com.example.task06

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class Route(val name: String, val distance: String, val description: String)
private val routes = listOf(
    Route("Озёрная тропа", "3 км", "Короткая прогулка по берегу. На середине маршрута есть смотровая площадка."),
    Route("Сосновый бор", "5 км", "Тропа по лесу с выходом на поляну. Большая часть маршрута проходит в тени."),
    Route("Каменный холм", "8 км", "Подъём на обзорную точку. На последнем участке есть каменистые ступени."),
)

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            val widthClass = calculateWindowSizeClass(this).widthSizeClass
            MaterialTheme {
                Scaffold { insets -> RoutesScreen(widthClass, Modifier.padding(insets)) }
            }
        }
    }
}

@Composable
private fun RoutesScreen(widthClass: WindowWidthSizeClass, modifier: Modifier) {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val sizeLabel = when (widthClass) {
        WindowWidthSizeClass.Compact -> "Compact · одна колонка"
        WindowWidthSizeClass.Medium -> "Medium · две колонки"
        WindowWidthSizeClass.Expanded -> "Expanded · две колонки"
        else -> "Две колонки"
    }
    Column(modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Text("Пешие маршруты", style = MaterialTheme.typography.headlineMedium)
        Text(sizeLabel, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(12.dp))
        when (widthClass) {
            WindowWidthSizeClass.Compact -> Column(
                Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                RouteList(selected, { selected = it }, Modifier.fillMaxWidth())
                RouteDetails(routes[selected], Modifier.fillMaxWidth())
            }
            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> Row(
                Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                RouteList(selected, { selected = it }, Modifier.weight(1f))
                RouteDetails(routes[selected], Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun RouteList(selected: Int, onSelect: (Int) -> Unit, modifier: Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        routes.forEachIndexed { index, route ->
            Card(
                onClick = { onSelect(index) },
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (index == selected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceContainerHighest,
                ),
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text(route.name, style = MaterialTheme.typography.titleMedium)
                    Text(route.distance, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun RouteDetails(route: Route, modifier: Modifier) {
    OutlinedCard(modifier) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(route.name, style = MaterialTheme.typography.titleLarge)
            Text(route.distance, color = MaterialTheme.colorScheme.primary)
            Text(route.description, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
