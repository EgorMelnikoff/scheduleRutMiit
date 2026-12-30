package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
internal fun DeptDetailShimmerWidget(
    paddingValues: PaddingValues
) {
    ShimmerBox { brush ->
        ScaffoldColumn(
            paddingValues = paddingValues
        ) {
            AppShimmerCard(
                brush = brush,
                height = 48.dp,
                shape = AppTheme.shapes.small
            )

            AppShimmerCard(
                brush = brush,
                height = 64.dp,
                shape = AppTheme.shapes.small
            )

            AppShimmerCard(
                brush = brush,
                height = 48.dp,
                shape = AppTheme.shapes.small
            )

            AppShimmerCard(
                brush = brush,
                height = 36.dp,
                shape = AppTheme.shapes.small
            )

            AppShimmerCard(
                brush = brush,
                height = 36.dp,
                shape = AppTheme.shapes.small
            )
        }
    }
}