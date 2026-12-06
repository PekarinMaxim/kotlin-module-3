package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
fun TodoDetailScreen(state: TodoUiState, id: Int, onBack: () -> Unit, onRetry: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)
            .testTag("todo_detail_screen"),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        OutlinedButton(onClick = onBack, modifier = Modifier.testTag("todo_back")) { Text("Назад") }
        when (state) {
            TodoUiState.Loading -> CircularProgressIndicator()
            TodoUiState.Error -> {
                Text("Не удалось загрузить задачу.")
                Button(onClick = onRetry) { Text("Повторить") }
            }
            is TodoUiState.Content -> {
                val todo = state.todos.firstOrNull { it.id == id }
                if (todo == null) {
                    Text("Задача не найдена.")
                } else {
                    Text(todo.title, style = MaterialTheme.typography.headlineMedium)
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Описание", style = MaterialTheme.typography.titleMedium)
                            Text(todo.description, style = MaterialTheme.typography.bodyLarge)
                            Text(
                                if (todo.isCompleted) "Статус: выполнено" else "Статус: в работе",
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                }
            }
        }
    }
}
