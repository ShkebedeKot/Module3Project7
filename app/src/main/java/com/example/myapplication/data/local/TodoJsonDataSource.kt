package com.example.myapplication.data.local

import android.content.Context
import com.example.myapplication.data.model.TodoItemDto
import org.json.JSONArray

class TodoJsonDataSource(private val context: Context) {
    fun getTodos(): List<TodoItemDto> {
        val json = context.assets.open("todos.json").bufferedReader().use { it.readText() }
        val jsonArray = JSONArray(json)
        val result = mutableListOf<TodoItemDto>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            result.add(
                TodoItemDto(
                    id = obj.getInt("id"),
                    title = obj.getString("title"),
                    description = obj.getString("description"),
                    isCompleted = obj.getBoolean("isCompleted")
                )
            )
        }
        return result
    }
}
