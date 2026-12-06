package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class LocalTodoRepository(
    private val loadTodos: suspend () -> List<TodoItemDto>,
) : TodoRepository {
    private val mutex = Mutex()
    private var todos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        currentTodos()
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            todos = currentTodos().map { todo ->
                if (todo.id == id) todo.copy(isCompleted = !todo.isCompleted) else todo
            }
        }
    }

    private suspend fun currentTodos(): List<TodoItem> =
        todos ?: loadTodos().map(TodoItemDto::toDomain).also { todos = it }
}
