package com.huzaifa.taskflow.navigation

sealed class Screen(val route: String, val title: String) {

    object Dashboard : Screen("dashboard", "Dashboard")

    object Tasks : Screen("tasks", "Tasks")

    object Notes : Screen("notes", "Notes")

    object Statistics : Screen("statistics", "Statistics")

    object Settings : Screen("settings", "Settings")

    object AddTask : Screen("add_task", "Add Task")

    object EditTask : Screen("edit_task", "Edit Task")
}