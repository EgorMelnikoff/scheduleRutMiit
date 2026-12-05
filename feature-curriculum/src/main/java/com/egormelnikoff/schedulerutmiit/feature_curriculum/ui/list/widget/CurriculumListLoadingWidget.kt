package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun CurriculumListLoadingWidget(
    paddingValues: PaddingValues
) {
    ShimmerBox { brush ->
        ScaffoldColumn(
            paddingValues = paddingValues
        ) {
            AppShimmerCard(
                brush = brush,
                height = 50.dp,
                shape = AppTheme.shapes.small
            )
            repeat(4) {
                AppShimmerCard(
                    brush = brush,
                    height = 200.dp,
                    shape = AppTheme.shapes.small
                )
            }
        }
    }
}