package com.huzaifa.taskflow.ui.components.selectors

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.huzaifa.taskflow.data.local.entity.Priority
import com.huzaifa.taskflow.ui.components.common.TaskTypography

@Composable
fun PrioritySelector(

    selected: Priority,

    onPrioritySelected: (Priority) -> Unit

) {

    TaskTypography("🔥 Priority")

    Row(

        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement = Arrangement.spacedBy(12.dp)

    ) {

        Priority.values().forEach { priority ->

            FilterChip(

                selected = selected == priority,

                onClick = {

                    onPrioritySelected(priority)

                },

                label = {

                    TaskTypography(

                        "${priority.emoji} ${priority.title}"

                    )
                },

                colors = FilterChipDefaults.filterChipColors()

            )

        }

    }

}