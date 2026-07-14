package com.huzaifa.taskflow.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.huzaifa.taskflow.data.repository.DashboardRepository
import com.huzaifa.taskflow.viewmodels.state.DashboardUiState

class DashboardViewModel : ViewModel() {

    private val repository = DashboardRepository()

    private val _uiState = mutableStateOf(repository.getDashboardState())

    val uiState: State<DashboardUiState> = _uiState
}