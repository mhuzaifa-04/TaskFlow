package com.huzaifa.taskflow.ui.components.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.huzaifa.taskflow.utils.DateUtils

@Composable
fun GreetingCard(
    userName: String = "Huzaifa"
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {

        Text(
            text = "${DateUtils.getGreeting()}",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = userName,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "📅 ${DateUtils.getGregorianDate()}"
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "🌙 ${DateUtils.getHijriDate()}"
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Let's make today productive 🚀"
        )
    }
}