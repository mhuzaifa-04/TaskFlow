package com.huzaifa.taskflow.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.huzaifa.taskflow.ui.screens.dashboard.DashboardScreen
import com.huzaifa.taskflow.ui.screens.notepad.NotesScreen
import com.huzaifa.taskflow.ui.screens.settings.SettingsScreen
import com.huzaifa.taskflow.ui.screens.statistics.StatisticsScreen
import com.huzaifa.taskflow.ui.screens.tasks.addTask.AddTaskScreen

@Composable
fun TaskFlowNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {

        composable(Screen.Dashboard.route) {
            DashboardScreen(navController)
        }

        composable(Screen.AddTask.route) {
            AddTaskScreen()
        }

        composable(Screen.Notes.route) {
            NotesScreen()
        }

        composable(Screen.Statistics.route) {
            StatisticsScreen()
        }

        composable(Screen.Settings.route) {
            SettingsScreen()
        }

    }
}