package com.huzaifa.taskflow.viewmodels.state

data class DashboardUiState(

    val userName: String = "Huzaifa",

    val totalTasks: Int = 10,

    val completedTasks: Int = 8,

    val pendingTasks: Int = 4,

    val totalNotes: Int = 8,

    val pinnedNotes: Int = 2,

    val productivity: Float = 0.78f

)