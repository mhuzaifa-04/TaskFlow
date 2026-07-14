package com.huzaifa.taskflow.ui.components.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProgressCard(
    progress: Float,
    completed: Int,
    total: Int
) {

    PremiumCard(

        gradient = Brush.horizontalGradient(

            colors = listOf(
                Color(0xFF5B5FEF),
                Color(0xFF7C83FD)
            )

        )

    ) { padding ->

        Column(
            modifier = Modifier.padding(padding)
        ) {

            Text(
                "Today's Progress",
                color = Color.White,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                trackColor = Color.White.copy(alpha = 0.25f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "${(progress * 100).toInt()}% Completed",
                color = Color.White,
//                text = "$completed / $total Tasks Completed",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )

        }

    }

}