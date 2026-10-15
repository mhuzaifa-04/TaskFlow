package com.huzaifa.taskflow.ui.screens.tasks.addTask


//import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.huzaifa.taskflow.TaskFlowApplication
import com.huzaifa.taskflow.ui.components.forms.SaveTaskButton
import com.huzaifa.taskflow.ui.components.forms.TaskDescriptionField
import com.huzaifa.taskflow.ui.components.forms.TaskTitleField
import com.huzaifa.taskflow.ui.components.selectors.CategorySelector
import com.huzaifa.taskflow.ui.components.selectors.DueDatePicker
import com.huzaifa.taskflow.ui.components.selectors.PrioritySelector
import com.huzaifa.taskflow.ui.theme.Dimens
import com.huzaifa.taskflow.viewmodels.TaskViewModel
import com.huzaifa.taskflow.viewmodels.TaskViewModelFactory

//import com.huzaifa.taskflow.viewmodels.TaskViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen() {

    val application = LocalContext.current.applicationContext as TaskFlowApplication

    val taskViewModel: TaskViewModel = viewModel(
        factory = TaskViewModelFactory(
            application.container.taskRepository
        )
    )

    val state = taskViewModel.uiState

//    val state = taskViewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Add New Task")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            TaskTitleField(
                value = state.title,
                onValueChange = {
                    taskViewModel.onEvent(
                        AddTaskEvent.TitleChanged(it)
                    )
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TaskDescriptionField(
                value = state.description,
                onValueChange = {
                    taskViewModel.onEvent(
                        AddTaskEvent.DescriptionChanged(it)
                    )
                }
            )
            Spacer(

                modifier = Modifier.height(24.dp)

            )

            PrioritySelector(

                selected = state.priority,

                onPrioritySelected = {

                    taskViewModel.onEvent(

                        AddTaskEvent.PriorityChanged(it)

                    )

                }

            )
            Spacer(

                modifier = Modifier.height(
                    Dimens.Large
                )

            )

            CategorySelector(

                selected = state.category,

                onSelected = {

                    taskViewModel.onEvent(

                        AddTaskEvent
                            .CategoryChanged(it)

                    )

                }

            )
//
            Spacer(

                modifier = Modifier.height(
                    Dimens.Large
                )

            )


            DueDatePicker(

                selectedDate =
                    state.dueDate,

                onDateSelected = {

                    taskViewModel.onEvent(

                        AddTaskEvent
                            .DueDateChanged(it)

                    )

                }

            )


            Spacer(modifier = Modifier.height(32.dp))

            SaveTaskButton {

                taskViewModel.onEvent(
                    AddTaskEvent.SaveTask
                )

            }

        }
    }

}