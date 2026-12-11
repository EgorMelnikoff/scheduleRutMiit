package com.egormelnikoff.schedulerutmiit.core.ui.components.badge

import androidx.compose.material3.Badge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme

@Composable
fun AppCountBadge(
    count: Int,
    containerColor: Color = AppTheme.colors.primaryContainer,
    contentColor: Color = AppTheme.colors.onPrimaryContainer
) {
    Badge(
        containerColor = containerColor,
        contentColor = contentColor
    ) {
        Text(
            text = count.toString()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppCountBadgePreview() {
    PreviewLightTheme {
        AppCountBadge(
            count = 1
        )
    }
}