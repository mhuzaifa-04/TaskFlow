package com.huzaifa.taskflow.ui.components.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddTask
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.huzaifa.taskflow.ui.components.buttons.QuickActionButton


@Composable
fun QuickActionSection(
    onAddTask: () -> Unit,
    onAddNote: () -> Unit
) {

    Column {

        Text(
            text = "⚡ Quick Actions",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        QuickActionButton(
            title = "Add Task",
            icon = Icons.Default.AddTask,
            onClick = onAddTask
        )

        Spacer(modifier = Modifier.height(12.dp))

        QuickActionButton(
            title = "Add Note",
            icon = Icons.Default.EditNote,
            onClick = onAddNote
        )
    }
}