package com.example.todolist

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCasesTest {
    private val repository = LocalTodoRepository {
        listOf(
            TodoItemDto(1, "Купить молоко", "2 литра, обезжиренное", false),
            TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false),
        )
    }
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeItems() = runTest {
        val todos = getTodos()
        assertEquals(3, todos.size)
        assertEquals(listOf(1, 2, 3), todos.map { it.id })
    }

    @Test
    fun toggleTodoChangesOnlySelectedItem() = runTest {
        val before = getTodos()
        assertFalse(before.first().isCompleted)

        toggleTodo(1)
        val after = getTodos()
        assertTrue(after.first().isCompleted)
        assertEquals(before.drop(1), after.drop(1))

        toggleTodo(1)
        assertEquals(before, getTodos())
    }
}
