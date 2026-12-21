package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.myapplication.presentation.ui.screen.TodoDetailScreen
import com.example.myapplication.presentation.ui.screen.TodoListScreen
import com.example.myapplication.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavigation(viewModel: TodoViewModel) {
    var selectedTodoId by remember { mutableStateOf<Int?>(null) }

    if (selectedTodoId == null) {
        TodoListScreen(
            viewModel = viewModel,
            onTodoClick = { todoId -> selectedTodoId = todoId }
        )
    } else {
        TodoDetailScreen(
            todo = viewModel.getTodoById(selectedTodoId!!),
            onBackClick = { selectedTodoId = null }
        )
    }
}
