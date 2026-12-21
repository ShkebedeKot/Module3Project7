package com.example.myapplication.presentation.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.domain.model.TodoItem

@Composable
fun TodoDetailScreen(
    todo: TodoItem?,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextButton(onClick = onBackClick) {
            Text(text = "← Назад", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (todo != null) {
            Text(
                text = todo.title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = todo.description,
                fontSize = 18.sp,
                color = Color.DarkGray
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (todo.isCompleted) "Выполнено" else "Не выполнено",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = if (todo.isCompleted) Color(0xFF2E7D32) else Color.Red
            )
        }
    }
}
