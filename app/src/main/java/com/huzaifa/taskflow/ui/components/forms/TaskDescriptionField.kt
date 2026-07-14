package com.huzaifa.taskflow.ui.components.forms

import androidx.compose.runtime.Composable
import com.huzaifa.taskflow.ui.components.common.TaskInputField

@Composable
fun TaskDescriptionField(
    value: String,
    onValueChange: (String) -> Unit
) {

    TaskInputField(

        value = value,

        onValueChange = onValueChange,

        label = "Description",

        singleLine = false,

        minLines = 5

    )

}