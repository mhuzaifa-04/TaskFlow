package com.huzaifa.taskflow.data.repository

import com.huzaifa.taskflow.viewmodels.state.DashboardUiState

class DashboardRepository {

    fun getDashboardState(): DashboardUiState {

        return DashboardUiState(
            userName = "Huzaifa",
            totalTasks = 12,
            completedTasks = 8,
            pendingTasks = 4,
            totalNotes = 8,
            pinnedNotes = 2,
            productivity = 0.78f
        )

    }
}