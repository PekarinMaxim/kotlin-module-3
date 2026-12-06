package com.example.task01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

data class Planet(
    @DrawableRes val image: Int,
    val title: String,
    val description: String,
)

private val planets = listOf(
    Planet(R.drawable.mercury, "Меркурий", "Ближайшая к Солнцу и самая маленькая планета."),
    Planet(R.drawable.venus, "Венера", "Плотная атмосфера удерживает тепло, а облака скрывают поверхность."),
    Planet(R.drawable.earth, "Земля", "Большую часть поверхности нашей планеты занимают океаны."),
    Planet(R.drawable.mars, "Марс", "Красный оттенок поверхности связан с оксидами железа."),
    Planet(R.drawable.jupiter, "Юпитер", "Крупнейшая планета и дом Большого Красного Пятна."),
    Planet(R.drawable.saturn, "Сатурн", "Его кольца состоят преимущественно из частиц льда."),
    Planet(R.drawable.uranus, "Уран", "Ледяной гигант вращается вокруг сильно наклонённой оси."),
    Planet(R.drawable.neptune, "Нептун", "Самая далёкая от Солнца планета с очень сильными ветрами."),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Color(0xFF285B83),
                surface = Color(0xFFF7F9FC),
                surfaceContainerHighest = Color(0xFFE8EFF6),
            )) {
                Scaffold { insets -> PlanetList(Modifier.padding(insets)) }
            }
        }
    }
}

@Composable
private fun PlanetList(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text("Солнечная система", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(4.dp))
            Text("Планеты по порядку от Солнца", color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
        }
        items(planets, key = { it.image }) { planet ->
            Card(Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Image(
                        painter = painterResource(planet.image),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(80.dp).clip(RoundedCornerShape(14.dp)).background(Color.Black),
                    )
                    Column {
                        Text(planet.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(planet.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
