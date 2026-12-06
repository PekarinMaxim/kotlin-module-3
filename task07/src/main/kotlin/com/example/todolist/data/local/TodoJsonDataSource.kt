package com.example.todolist.data.local

import android.content.res.AssetManager
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(private val assets: AssetManager) {
    suspend fun getTodos(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        assets.open("todos.json").bufferedReader().use { reader ->
            Gson().fromJson<List<TodoItemDto>>(reader, type)
        }
    }
}
