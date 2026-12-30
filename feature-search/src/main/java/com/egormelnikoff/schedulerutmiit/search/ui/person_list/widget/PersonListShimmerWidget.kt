package com.egormelnikoff.schedulerutmiit.search.ui.person_list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
internal fun PersonListShimmerWidget(
    paddingValues: PaddingValues
) {
    ShimmerBox { brush ->
        ScaffoldColumn(
            paddingValues = paddingValues
        ) {
            repeat(8) {
                AppShimmerCard(
                    brush = brush,
                    height = 48.dp,
                    shape = AppTheme.shapes.small
                )
            }
        }
    }
}