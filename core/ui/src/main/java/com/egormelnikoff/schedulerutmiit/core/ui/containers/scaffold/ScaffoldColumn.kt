package com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun ScaffoldColumn(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    enabledSides: Set<ScaffoldPaddingSide> = ScaffoldPaddingSide.All,
    itemSpacing: Dp = AppTheme.paddings.padding12,
    content: @Composable ColumnScope.() -> Unit,
) {
    val layoutDirection = LocalLayoutDirection.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = if (ScaffoldPaddingSide.Start in enabledSides) {
                    0.dp
                } else {
                    paddingValues.calculateStartPadding(
                        layoutDirection
                    )
                },
                end = if (ScaffoldPaddingSide.End in enabledSides) {
                    0.dp
                } else {
                    paddingValues.calculateEndPadding(layoutDirection)
                },
            ),
        verticalArrangement = Arrangement.spacedBy(itemSpacing)
    ) {
        if (ScaffoldPaddingSide.Top in enabledSides) {
            SpacerHeight(paddingValues.calculateTopPadding() + AppTheme.paddings.padding12)
        }
        content.invoke(this)
        if (ScaffoldPaddingSide.Bottom in enabledSides) {
            SpacerHeight(paddingValues.calculateBottomPadding() + AppTheme.paddings.padding12)
        }
    }
}