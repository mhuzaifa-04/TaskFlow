package com.huzaifa.taskflow.ui.screens.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.huzaifa.taskflow.ui.components.GreetingCard
import com.huzaifa.taskflow.ui.components.ProgressCard

@Composable
fun DashboardScreen() {

    Scaffold {

            padding ->

        Column(

            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())

        ) {

            GreetingCard()

            Spacer(modifier = Modifier.height(16.dp))

            ProgressCard()

        }

    }

}