package com.huzaifa.taskflow.ui.components.common

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import com.huzaifa.taskflow.ui.theme.UrduFont


@Composable
fun TaskTypography(

    text: String,

    modifier: Modifier = Modifier,

    style: TextStyle =
        MaterialTheme.typography.bodyLarge

) {

    val updatedStyle = when {

        text.any {

            it in '\u0600'..'\u06FF'

        } -> {

            style.copy(

                fontFamily = UrduFont

            )

        }


        else -> style

    }


    Text(

        text = text,

        modifier = modifier,

        style = updatedStyle

    )


}