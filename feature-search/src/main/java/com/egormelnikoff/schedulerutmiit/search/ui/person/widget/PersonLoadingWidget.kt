package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun PersonLoadingWidget(
    paddingValues: PaddingValues
) {
    ShimmerBox { brush ->
        ScaffoldColumn(
            itemSpacing = AppTheme.paddings.none,
            paddingValues = paddingValues
        ) {
            SpacerHeight(AppTheme.paddings.padding12)
            AppShimmerCard(
                brush = brush,
                height = 100.dp
            )
            SpacerHeight(AppTheme.paddings.padding12)
            AppShimmerCard(
                brush = brush,
                height = 50.dp
            )
            SpacerHeight(AppTheme.paddings.padding4)
            AppShimmerCard(
                brush = brush,
                height = 50.dp
            )
            SpacerHeight(AppTheme.paddings.padding12)
            AppShimmerCard(
                brush = brush,
                height = 150.dp
            )
            SpacerHeight(AppTheme.paddings.padding12)
            AppShimmerCard(
                brush = brush,
                height = 150.dp
            )
            SpacerHeight(AppTheme.paddings.padding12)
        }
    }
}