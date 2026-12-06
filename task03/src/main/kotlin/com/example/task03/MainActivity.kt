package com.example.task03

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

private const val TAG = "Task03Lifecycle"

private data class LifecycleEntry(val number: Int, val activity: Int, val method: String)

private val events = mutableStateListOf<LifecycleEntry>()
private var activityCount = 0
private var eventCount = 0

class MainActivity : ComponentActivity() {
    private val instance = ++activityCount

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        record("onCreate")
        setContent {
            MaterialTheme {
                Scaffold { insets -> LifecycleScreen(Modifier.padding(insets)) }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        record("onStart")
    }

    override fun onResume() {
        super.onResume()
        record("onResume")
    }

    override fun onPause() {
        super.onPause()
        record("onPause")
    }

    override fun onStop() {
        super.onStop()
        record("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        record("onDestroy")
    }

    private fun record(method: String) {
        Log.d(TAG, method)
        events.add(0, LifecycleEntry(++eventCount, instance, method))
        if (events.size > 30) events.removeAt(events.lastIndex)
    }
}

@Composable
private fun LifecycleScreen(modifier: Modifier) {
    Column(modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Text("Жизненный цикл Activity", style = MaterialTheme.typography.headlineMedium)
        Text("Сверните приложение или поверните экран.", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(6.dp))
        Text("Logcat · $TAG", fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(12.dp))
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp),
        ) {
            items(events, key = { it.number }) { event ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${event.number}. ${event.method}()", fontFamily = FontFamily.Monospace)
                        Text("Activity ${event.activity}", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
