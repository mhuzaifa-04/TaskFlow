package com.huzaifa.taskflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.huzaifa.taskflow.navigation.AppNavGraph
import com.huzaifa.taskflow.ui.TaskFlowApp
import com.huzaifa.taskflow.ui.theme.TaskFlowTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TaskFlowTheme {
                TaskFlowApp()
            }
        }
    }
}