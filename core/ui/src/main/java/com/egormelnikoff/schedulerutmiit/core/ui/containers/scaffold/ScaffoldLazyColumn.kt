package com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun ScaffoldLazyColumn(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    enabledSides: Set<ScaffoldPaddingSide> = ScaffoldPaddingSide.All,
    itemSpacing: Dp = AppTheme.paddings.padding12,
    content: LazyListScope.() -> Unit,
) {
    val layoutDirection = LocalLayoutDirection.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .then(
                if (ScaffoldPaddingSide.Top in enabledSides) {
                    Modifier.padding(
                        top = paddingValues.calculateTopPadding()
                    )
                } else {
                    Modifier
                }
            ),
        contentPadding = PaddingValues(
            start = if (ScaffoldPaddingSide.Start in enabledSides) {
                paddingValues.calculateStartPadding(layoutDirection)
            } else {
                0.dp
            },
            end = if (ScaffoldPaddingSide.End in enabledSides) {
                paddingValues.calculateEndPadding(layoutDirection)
            } else {
                0.dp
            },
            top = if (ScaffoldPaddingSide.Top in enabledSides) {
                AppTheme.paddings.padding12
            } else {
                0.dp
            },
            bottom = if (ScaffoldPaddingSide.Bottom in enabledSides) {
                paddingValues.calculateBottomPadding() + AppTheme.paddings.padding12
            } else {
                0.dp
            }
        ),
        verticalArrangement = Arrangement.spacedBy(itemSpacing),
        content = content
    )
}