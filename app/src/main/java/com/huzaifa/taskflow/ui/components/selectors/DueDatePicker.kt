package com.huzaifa.taskflow.ui.components.selectors

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DueDatePicker(

    selectedDate: Long?,

    onDateSelected: (Long?) -> Unit

) {

    var showDialog by remember {

        mutableStateOf(false)

    }


    val datePickerState = rememberDatePickerState()


    val formattedDate = selectedDate?.let {

        SimpleDateFormat(

            "dd MMM yyyy",
            Locale.getDefault()

        ).format(

            Date(it)

        )

    } ?: "Select Due Date"



    OutlinedTextField(

        value = formattedDate,

        onValueChange = {},

        readOnly = true,

        modifier = Modifier
            .fillMaxWidth()
            .clickable {

                showDialog = true

            },

        label = {

            Text("📅 Due Date")

        },

        trailingIcon = {

            Icon(

                imageVector =
                    Icons.Default.DateRange,

                contentDescription = null

            )

        }

    )


    if (showDialog) {

        DatePickerDialog(

            onDismissRequest = {

                showDialog = false

            },

            confirmButton = {

                TextButton(

                    onClick = {

                        onDateSelected(

                            datePickerState.selectedDateMillis

                        )

                        showDialog = false

                    }

                ) {

                    Text("OK")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showDialog = false

                    }

                ) {

                    Text("Cancel")

                }

            }

        ) {


            DatePicker(

                state = datePickerState

            )


        }


    }

}