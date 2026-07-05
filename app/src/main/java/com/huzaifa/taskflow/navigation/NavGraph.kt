package com.huzaifa.taskflow.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.huzaifa.taskflow.ui.screens.dashboard.DashboardScreen
import com.huzaifa.taskflow.ui.screens.notepad.NotesScreen
import com.huzaifa.taskflow.ui.screens.settings.SettingsScreen
import com.huzaifa.taskflow.ui.screens.statistics.StatisticsScreen
import com.huzaifa.taskflow.ui.screens.tasks.TasksScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {

        composable(Screen.Dashboard.route) {
            DashboardScreen()
        }

        composable(Screen.Tasks.route) {
            TasksScreen()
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