package com.example.myapplication.data.repository

import com.example.myapplication.data.local.TodoJsonDataSource
import com.example.myapplication.domain.model.TodoItem
import com.example.myapplication.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        if (cachedTodos == null) {
            cachedTodos = dataSource.getTodos().map { it.toDomain() }.toMutableList()
        }
        return cachedTodos!!.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val list = cachedTodos ?: return
        val index = list.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = list[index]
            list[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}
