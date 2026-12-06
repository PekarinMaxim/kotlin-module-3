package com.example.task02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.task02.ui.theme.PaletteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val systemDarkTheme = isSystemInDarkTheme()
            var darkTheme by rememberSaveable { mutableStateOf(systemDarkTheme) }
            SideEffect {
                WindowCompat.getInsetsController(window, window.decorView).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
            PaletteTheme(darkTheme) {
                Scaffold { insets ->
                    ThemeScreen(darkTheme, { darkTheme = it }, Modifier.padding(insets))
                }
            }
        }
    }
}

@Composable
private fun ThemeScreen(darkTheme: Boolean, onThemeChange: (Boolean) -> Unit, modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Лесная палитра", style = MaterialTheme.typography.headlineLarge)
        Text("Цвета, шрифт Manrope и формы компонентов", style = MaterialTheme.typography.bodyLarge)
        Card(shape = MaterialTheme.shapes.large) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Роли цвета", style = MaterialTheme.typography.titleLarge)
                listOf(
                    Triple("Основной", colors.primary, colors.onPrimary),
                    Triple("Дополнительный", colors.secondaryContainer, colors.onSecondaryContainer),
                    Triple("Акцентный", colors.tertiaryContainer, colors.onTertiaryContainer),
                ).forEach { (name, background, foreground) ->
                    Box(
                        Modifier.fillMaxWidth().background(background, MaterialTheme.shapes.small).padding(14.dp),
                    ) {
                        Text(name, color = foreground, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
        Surface(color = colors.surfaceContainerHigh, shape = MaterialTheme.shapes.medium) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("Тёмная тема", style = MaterialTheme.typography.titleMedium)
                Switch(checked = darkTheme, onCheckedChange = onThemeChange)
            }
        }
    }
}
