package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun CurriculumDetailLoadingWidget(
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
            repeat(8) {
                AppShimmerCard(
                    brush = brush,
                    height = 68.dp,
                    shape = AppTheme.shapes.small
                )
            }
        }
    }
}