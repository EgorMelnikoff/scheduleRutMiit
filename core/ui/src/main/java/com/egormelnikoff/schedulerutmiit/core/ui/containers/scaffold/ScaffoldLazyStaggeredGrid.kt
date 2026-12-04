package com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun ScaffoldLazyStaggeredGrid(
    modifier: Modifier = Modifier,
    state: LazyStaggeredGridState = rememberLazyStaggeredGridState(),
    paddingValues: PaddingValues = PaddingValues(0.dp),
    enabledSides: Set<ScaffoldPaddingSide> = ScaffoldPaddingSide.All,
    itemSpacing: Dp = AppTheme.paddings.padding12,
    content: LazyStaggeredGridScope.() -> Unit,
) {
    val layoutDirection = LocalLayoutDirection.current

    LazyVerticalStaggeredGrid(
        modifier = modifier.fillMaxSize(),
        columns = StaggeredGridCells.Adaptive(minSize = 300.dp),
        verticalItemSpacing = itemSpacing,
        horizontalArrangement = Arrangement.spacedBy(itemSpacing),
        contentPadding = PaddingValues(
            start = if (ScaffoldPaddingSide.Start in enabledSides) {
                paddingValues.calculateStartPadding(layoutDirection)
            } else {
                0.dp
            },
            end =if (ScaffoldPaddingSide.End in enabledSides) {
                paddingValues.calculateEndPadding(layoutDirection)
            } else {
                0.dp
            },
            top = if (ScaffoldPaddingSide.Top in enabledSides) {
                paddingValues.calculateTopPadding() + AppTheme.paddings.padding12
            } else {
                0.dp
            },

            bottom = if (ScaffoldPaddingSide.Bottom in enabledSides) {
                paddingValues.calculateBottomPadding() + AppTheme.paddings.padding12
            } else {
                0.dp
            }
        ),
        state = state,
        content = content
    )
}