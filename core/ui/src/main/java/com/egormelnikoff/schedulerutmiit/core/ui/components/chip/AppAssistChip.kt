package com.egormelnikoff.schedulerutmiit.core.ui.components.chip

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults.assistChipColors
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme

@Composable
fun AppAssistChip(
    title: String,
    imageVector: ImageVector? = null,
    hasBorder: Boolean = false,
    style: AppChipStyle = AppChipStyle.SURFACE,
    enabled: Boolean = true,
    isUnspecifiedIconColor: Boolean = false,
    onClick: () -> Unit,
) {
    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 0.dp) {
        AssistChip(
            border = if (hasBorder) {
                BorderStroke(
                    0.5.dp,
                    AppTheme.colors.outline
                )
            } else {
                null
            },
            colors = when (style) {
                AppChipStyle.SURFACE -> assistChipColors(
                    containerColor = AppTheme.colors.surface,
                    labelColor = AppTheme.colors.onSurface,
                    leadingIconContentColor = AppTheme.colors.onPrimaryContainer,
                    trailingIconContentColor = AppTheme.colors.onPrimaryContainer
                )
                
                AppChipStyle.SURFACE_ACTION -> assistChipColors(
                    containerColor = AppTheme.colors.surface,
                    labelColor = AppTheme.colors.onBackground,
                    leadingIconContentColor = AppTheme.colors.onPrimaryContainer,
                    trailingIconContentColor = AppTheme.colors.onPrimaryContainer
                )

                AppChipStyle.ON_SURFACE -> assistChipColors(
                    containerColor = AppTheme.colors.primaryContainer,
                    labelColor = AppTheme.colors.onBackground,
                    leadingIconContentColor = AppTheme.colors.onPrimaryContainer,
                    trailingIconContentColor = AppTheme.colors.onPrimaryContainer
                )

                AppChipStyle.TRANSPARENT -> assistChipColors(
                    containerColor = Color.Transparent,
                    labelColor = AppTheme.colors.onBackground,
                    leadingIconContentColor = AppTheme.colors.onPrimaryContainer,
                    trailingIconContentColor = AppTheme.colors.onPrimaryContainer
                )

                AppChipStyle.UNSPECIFIED -> assistChipColors(
                    containerColor = Color.Transparent,
                    labelColor = AppTheme.colors.onBackground,
                    leadingIconContentColor = Color.Unspecified,
                    trailingIconContentColor = Color.Unspecified
                )
            },
            onClick = onClick,
            leadingIcon = imageVector?.let {
                {
                    Icon(
                        modifier = Modifier.size(16.dp),
                        imageVector = imageVector,
                        contentDescription = null,
                        tint = if (isUnspecifiedIconColor) Color.Unspecified else LocalContentColor.current
                    )
                }
            },
            label = {
                Text(
                    text = title,
                    style = AppTheme.typography.titleSmall
                )
            },
            enabled = enabled
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppAssistChipPreview() {
    PreviewLightTheme {
        AppAssistChip(
            title = "Тест"
        ) {}
    }
}