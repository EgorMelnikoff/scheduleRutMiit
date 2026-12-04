package com.egormelnikoff.schedulerutmiit.news.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyStaggeredGrid

@Composable
internal fun NewsListLoadingWidget(
    paddingValues: PaddingValues
) {
    ShimmerBox { brush ->
        ScaffoldLazyStaggeredGrid(
            paddingValues = paddingValues
        ) {
            items(20) {
                AppShimmerCard(
                    brush = brush,
                    height = 200.dp
                )
            }
        }
    }
}