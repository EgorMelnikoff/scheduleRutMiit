package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun CurriculumDetailLoadingWidget(
    paddingValues: PaddingValues
) {
    ShimmerBox { brush ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues
        ) {
            items(8){
                AppShimmerCard(
                    brush = brush,
                    height = 68.dp,
                    shape = AppTheme.shapes.small
                )
            }
        }
    }
}