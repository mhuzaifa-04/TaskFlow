package com.huzaifa.taskflow.navigation

sealed class Screen(val route: String) {

    object Home : Screen("home")

    object AddTask : Screen("add_task")

    object EditTask : Screen("edit_task")

    object Notes : Screen("notes")

    object Statistics : Screen("statistics")

    object Settings : Screen("settings")

    object Completed : Screen("completed")
}