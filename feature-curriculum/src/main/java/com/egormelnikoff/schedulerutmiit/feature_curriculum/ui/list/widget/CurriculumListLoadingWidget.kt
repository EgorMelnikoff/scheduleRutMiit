package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun CurriculumListLoadingWidget(
    contentPadding: PaddingValues
) {
    ShimmerBox(
        modifier = Modifier.padding(
            top = contentPadding.calculateTopPadding(),
            start = AppTheme.paddings.padding16,
            end = AppTheme.paddings.padding16
        )
    ) { brush ->
        Column(
            verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(3) {
                    AppShimmerCard(
                        brush = brush,
                        width = 54.dp,
                        height = 24.dp,
                        shape = AppTheme.shapes.small
                    )
                }
            }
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