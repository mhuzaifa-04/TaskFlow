package com.huzaifa.taskflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.huzaifa.taskflow.navigation.TaskFlowNavGraph
import com.huzaifa.taskflow.ui.theme.TaskFlowTheme

//import com.huzaifa.taskflow.ui.screens.dashboard.DashboardScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TaskFlowTheme {
                TaskFlowNavGraph()

            }
        }
    }
}