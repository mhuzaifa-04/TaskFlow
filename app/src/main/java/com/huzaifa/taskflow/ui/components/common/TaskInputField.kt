package com.huzaifa.taskflow.ui.components.common

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun TaskInputField(

    value: String,

    onValueChange: (String) -> Unit,

    label: String,

    modifier: Modifier = Modifier,

    singleLine: Boolean = true,

    minLines: Int = 1

) {

    OutlinedTextField(

        value = value,

        onValueChange = onValueChange,

        label = {

            Text(label)

        },

        modifier = modifier.fillMaxWidth(),

        singleLine = singleLine,

        minLines = minLines

    )

}