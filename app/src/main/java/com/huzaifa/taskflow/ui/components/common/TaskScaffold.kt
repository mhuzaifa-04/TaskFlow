package com.huzaifa.taskflow.ui.components.common

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable

@Composable
fun TaskScaffold(
    topBar: @Composable (() -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit
) {

    Scaffold(
        topBar = {
            topBar?.invoke()
        }
    ) { padding ->

        content(padding)

    }

}