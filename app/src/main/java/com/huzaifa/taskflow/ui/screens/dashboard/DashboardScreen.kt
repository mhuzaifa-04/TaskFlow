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
import androidx.navigation.NavController
import com.huzaifa.taskflow.navigation.Screen
import com.huzaifa.taskflow.ui.components.cards.GreetingCard
import com.huzaifa.taskflow.ui.components.cards.ProgressCard
import com.huzaifa.taskflow.ui.components.cards.QuickActionSection
import com.huzaifa.taskflow.ui.components.cards.RecentTaskCard
import com.huzaifa.taskflow.ui.components.cards.TaskSummaryCard
import com.huzaifa.taskflow.viewmodels.DashboardViewModel

@Composable
fun DashboardScreen(
    navController: NavController

) {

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
            Spacer(modifier = Modifier.height(24.dp))

            QuickActionSection(

                onAddTask = {
                    navController.navigate(Screen.AddTask.route)
                },

                onAddNote = {
                    navController.navigate(Screen.Notes.route)
                }

            )


            Spacer(modifier = Modifier.height(16.dp))

            RecentTaskCard(
                title = "Complete Android Dashboard",
                priority = "High Priority • Today",
                completed = false
            )

            Spacer(modifier = Modifier.height(12.dp))

            RecentTaskCard(
                title = "Push Code to GitHub",
                priority = "Completed",
                completed = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            RecentTaskCard(
                title = "Study Jetpack Compose",
                priority = "Medium Priority • 8 PM",
                completed = false
            )

        }

    }

}