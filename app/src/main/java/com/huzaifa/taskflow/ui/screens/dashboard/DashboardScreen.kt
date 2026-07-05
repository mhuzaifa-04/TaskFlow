package com.huzaifa.taskflow.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.huzaifa.taskflow.ui.components.GreetingCard
import com.huzaifa.taskflow.ui.components.ProgressCard
import com.huzaifa.taskflow.ui.components.TaskSummaryCard
import com.huzaifa.taskflow.viewmodels.DashboardViewModel

@Composable
fun DashboardScreen() {

    val viewModel: DashboardViewModel = viewModel()

    val uiState = viewModel.uiState.value

    Scaffold { padding ->
        Column(

            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())

        ) {

            GreetingCard(
                userName = uiState.userName
            )

            Spacer(modifier = Modifier.height(16.dp))

            ProgressCard(

                progress = uiState.productivity,
                completed = uiState.completedTasks,
                total = uiState.totalTasks

            )

            Spacer(modifier = Modifier.height(18.dp))



            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                TaskSummaryCard(
                    title = "Tasks",
                    value = uiState.totalTasks.toString(),
                    subtitle = "${uiState.pendingTasks} Pending",
                    icon = Icons.Default.CheckCircle,
                    modifier = Modifier.weight(1f)
                )

                TaskSummaryCard(
                    title = "Notes",
                    value = uiState.totalNotes.toString(),
                    subtitle = "${uiState.pinnedNotes} Pinned",
                    icon = Icons.Default.EditNote,
                    modifier = Modifier.weight(1f)
                )

            }

        }

    }

}