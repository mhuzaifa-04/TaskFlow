package com.huzaifa.taskflow.ui.screens.tasks.addTask

import com.huzaifa.taskflow.data.local.entity.Category
import com.huzaifa.taskflow.data.local.entity.Priority
import com.huzaifa.taskflow.data.local.entity.TaskStatus

data class AddTaskUiState(

    val title: String = "",

    val description: String = "",

    val priority: Priority = Priority.MEDIUM,

    val category: Category = Category.PERSONAL,
    
    val status: TaskStatus = TaskStatus.TODO,

    val dueDate: Long? = null,

    val hasReminder: Boolean = false
)