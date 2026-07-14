package com.huzaifa.taskflow.ui.components.selectors

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.FilterChip
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.huzaifa.taskflow.data.local.entity.Category
import com.huzaifa.taskflow.ui.components.common.TaskTypography
import com.huzaifa.taskflow.ui.theme.Dimens

@Composable
fun CategorySelector(

    selected: Category,

    onSelected: (Category) -> Unit

) {

    TaskTypography(

        text = "📂 Category"

    )


    Spacer(

        modifier = Modifier.height(
            Dimens.Medium
        )
    )


    LazyVerticalGrid(

        columns = GridCells.Fixed(2),

        horizontalArrangement =

            Arrangement.spacedBy(
                Dimens.Small
            ),

        verticalArrangement =

            Arrangement.spacedBy(
                Dimens.Small
            )

    ) {


        items(

            Category.values()

        ) { category ->


            FilterChip(

                selected =
                    selected == category,

                onClick = {

                    onSelected(category)

                },

                label = {

                    TaskTypography(

                        text =

                            "${category.emoji} ${category.title}"

                    )

                }

            )


        }


    }

}