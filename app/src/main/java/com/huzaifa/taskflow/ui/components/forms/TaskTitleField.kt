package com.huzaifa.taskflow.ui.components.forms

import androidx.compose.runtime.Composable
import com.huzaifa.taskflow.ui.components.common.TaskInputField


@Composable
fun TaskTitleField(

    value: String,
    
    onValueChange: (String) -> Unit,

//    label: String

) {

    TaskInputField(

        value = value,

        onValueChange = onValueChange,

        label = "Task Title"

    )

}