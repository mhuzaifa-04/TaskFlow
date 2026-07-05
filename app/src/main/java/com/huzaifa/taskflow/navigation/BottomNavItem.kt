package com.huzaifa.taskflow.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Dashboard : BottomNavItem(
        Screen.Dashboard.route,
        "Home",
        Icons.Default.Home
    )

    object Tasks : BottomNavItem(
        Screen.Tasks.route,
        "Tasks",
        Icons.Default.CheckCircle
    )

    object Notes : BottomNavItem(
        Screen.Notes.route,
        "Notes",
        Icons.Default.EditNote
    )

    object Statistics : BottomNavItem(
        Screen.Statistics.route,
        "Stats",
        Icons.Default.BarChart
    )

    object Settings : BottomNavItem(
        Screen.Settings.route,
        "Settings",
        Icons.Default.Settings
    )
}