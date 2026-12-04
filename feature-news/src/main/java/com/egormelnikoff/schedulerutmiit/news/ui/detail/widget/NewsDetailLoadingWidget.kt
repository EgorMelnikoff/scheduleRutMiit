package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme

@Composable
internal fun NewsDetailLoadingWidget() {
    AppScaffold { paddingValues ->
        ShimmerBox { brush ->
            ScaffoldColumn(
                paddingValues = paddingValues,
            ) {
                AppShimmerCard(
                    brush = brush,
                    height = 200.dp,
                    shape = AppTheme.shapes.small
                )

                AppShimmerCard(
                    brush = brush,
                    width = 220.dp,
                    height = 24.dp,
                    shape = AppTheme.shapes.small
                )

                AppShimmerCard(
                    brush = brush,
                    width = 100.dp,
                    height = 24.dp,
                    shape = AppTheme.shapes.small
                )
                SpacerHeight(20.dp)

                ParagraphShimmer(brush)
                ParagraphShimmer(brush)
                ParagraphShimmer(brush)
            }
        }
    }
}

@Composable
internal fun ParagraphShimmer(brush: Brush) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
    ) {
        AppShimmerCard(
            brush = brush,
            width = 300.dp,
            height = 20.dp,
            shape = AppTheme.shapes.small
        )
        AppShimmerCard(
            brush = brush,
            width = 220.dp,
            height = 20.dp,
            shape = AppTheme.shapes.small
        )
        AppShimmerCard(
            brush = brush,
            width = 270.dp,
            height = 20.dp,
            shape = AppTheme.shapes.small
        )
        AppShimmerCard(
            brush = brush,
            width = 180.dp,
            height = 20.dp,
            shape = AppTheme.shapes.small
        )
        AppShimmerCard(
            brush = brush,
            width = 220.dp,
            height = 20.dp,
            shape = AppTheme.shapes.small
        )
        SpacerHeight(AppTheme.paddings.padding12)
    }
}

@Preview
@Composable
fun NewsDetailLoadingWidgetPreview() {
    PreviewLightTheme {
        NewsDetailLoadingWidget()
    }
}