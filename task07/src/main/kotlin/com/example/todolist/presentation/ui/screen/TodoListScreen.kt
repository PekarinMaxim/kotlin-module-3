package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.ui.component.TodoRow
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(state: TodoUiState, onOpen: (Int) -> Unit, onToggle: (Int) -> Unit, onRetry: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp).testTag("todo_list_screen")) {
        Text("Список дел", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        when (state) {
            TodoUiState.Loading -> CircularProgressIndicator()
            TodoUiState.Error -> {
                Text("Не удалось загрузить задачи.")
                Button(onClick = onRetry) { Text("Повторить") }
            }
            is TodoUiState.Content -> {
                Text(
                    "Выполнено ${state.todos.count { it.isCompleted }} из ${state.todos.size}",
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(12.dp))
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 16.dp),
                ) {
                    items(state.todos, key = { it.id }) { todo ->
                        TodoRow(todo, onOpen = { onOpen(todo.id) }, onToggle = { onToggle(todo.id) })
                    }
                }
            }
        }
    }
}
