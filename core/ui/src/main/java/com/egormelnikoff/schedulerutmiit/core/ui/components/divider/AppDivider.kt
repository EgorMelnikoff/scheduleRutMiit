package com.egormelnikoff.schedulerutmiit.core.ui.components.divider

import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun AppDivider(
    modifier: Modifier = Modifier,
    color: Color = AppTheme.colors.outline
) {
    HorizontalDivider(
        modifier = modifier,
        thickness = 0.5.dp,
        color = color
    )
}