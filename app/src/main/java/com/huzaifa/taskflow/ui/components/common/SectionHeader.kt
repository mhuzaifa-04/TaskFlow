package com.huzaifa.taskflow.ui.components.common

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SectionHeader(
    emoji: String,
    title: String
) {

    Row {

        TaskTypography(emoji)

        Spacer(modifier = Modifier.width(8.dp))

        TaskTypography(title)

    }

}