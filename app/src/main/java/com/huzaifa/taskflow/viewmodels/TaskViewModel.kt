package com.huzaifa.taskflow.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.huzaifa.taskflow.data.local.entity.TaskEntity
import com.huzaifa.taskflow.data.repository.TaskRepository
import com.huzaifa.taskflow.ui.screens.tasks.addTask.AddTaskEvent
import com.huzaifa.taskflow.ui.screens.tasks.addTask.AddTaskUiState
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    var uiState by mutableStateOf(AddTaskUiState())
        private set

    fun onEvent(event: AddTaskEvent) {

        when (event) {

            is AddTaskEvent.TitleChanged ->
                uiState = uiState.copy(title = event.title)

            is AddTaskEvent.DescriptionChanged ->
                uiState = uiState.copy(description = event.description)

            is AddTaskEvent.ReminderChanged ->
                uiState = uiState.copy(hasReminder = event.enabled)

            is AddTaskEvent.PriorityChanged ->

                uiState = uiState.copy(

                    priority = event.priority

                )

            is AddTaskEvent.CategoryChanged -> {

                uiState = uiState.copy(

                    category = event.category

                )

            }

            AddTaskEvent.SaveTask -> {
                saveTask()
            }

            else -> {}
        }
    }


    private fun saveTask() {

        viewModelScope.launch {

            repository.insertTask(
                TaskEntity(
                    title = uiState.title,
                    description = uiState.description,
                    priority = uiState.priority,
                    category = uiState.category,
                    status = uiState.status,
                    dueDate = uiState.dueDate,
                    hasReminder = uiState.hasReminder
                )
            )

        }
    }
}




