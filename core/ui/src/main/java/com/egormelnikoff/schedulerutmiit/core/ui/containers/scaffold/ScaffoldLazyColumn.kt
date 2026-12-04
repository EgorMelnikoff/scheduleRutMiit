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
    disableHorizontalPadding: Boolean = false,
    disableTopPadding: Boolean = false,
    itemSpacing: Dp = AppTheme.paddings.padding12,
    content: LazyListScope.() -> Unit,
) {
    val layoutDirection = LocalLayoutDirection.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .let {
                if (disableTopPadding) {
                    it
                } else {
                    it.padding(
                        top = paddingValues.calculateTopPadding() + AppTheme.paddings.padding12
                    )
                }
            },
        contentPadding = PaddingValues(
            start = if (disableHorizontalPadding) {
                0.dp
            } else {
                paddingValues.calculateStartPadding(layoutDirection)
            },
            end = if (disableHorizontalPadding) {
                0.dp
            } else {
                paddingValues.calculateEndPadding(layoutDirection)
            },
            bottom = paddingValues.calculateBottomPadding()
        ),
        verticalArrangement = Arrangement.spacedBy(itemSpacing),
        content = content
    )
}