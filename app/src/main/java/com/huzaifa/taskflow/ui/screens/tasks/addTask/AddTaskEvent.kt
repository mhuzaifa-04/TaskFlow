package com.huzaifa.taskflow.ui.screens.tasks.addTask

import com.huzaifa.taskflow.data.local.entity.Category
import com.huzaifa.taskflow.data.local.entity.Priority

sealed interface AddTaskEvent {

    data class TitleChanged(val title: String) : AddTaskEvent

    data class DescriptionChanged(val description: String) : AddTaskEvent

    data class PriorityChanged(val priority: Priority) : AddTaskEvent

    data class CategoryChanged(val category: Category) : AddTaskEvent

    data class DueDateChanged(val dueDate: Long?) : AddTaskEvent
    
    data class ReminderChanged(val enabled: Boolean) : AddTaskEvent

    object SaveTask : AddTaskEvent
}