package com.egormelnikoff.schedulerutmiit.core.ui.components.badge

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

enum class AppBadgeStyle {
    WARNING, PRIMARY, NEUTRAL
}

@Composable
fun AppBadge(
    icon: ImageVector? = null,
    title: String,
    style: AppBadgeStyle = AppBadgeStyle.NEUTRAL,
    showChevron: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    val backgroundColor = when (style) {
        AppBadgeStyle.WARNING -> AppTheme.semanticColors.warning
        AppBadgeStyle.PRIMARY -> AppTheme.colors.primary
        AppBadgeStyle.NEUTRAL -> AppTheme.colors.primaryContainer
    }

    val contentColor = when (style) {
        AppBadgeStyle.WARNING -> AppTheme.semanticColors.onWarning
        AppBadgeStyle.PRIMARY -> AppTheme.colors.onPrimary
        AppBadgeStyle.NEUTRAL -> AppTheme.colors.onPrimaryContainer
    }

    Row(
        modifier = Modifier
            .clip(AppTheme.shapes.small)
            .let {
                if (onClick != null) {
                    it.clickable(
                        onClick = onClick
                    )
                } else {
                    it
                }
            }
            .background(backgroundColor)
            .padding(
                start = if (icon != null) {
                    AppTheme.paddings.padding4
                } else {
                    AppTheme.paddings.padding8
                },
                end = if (showChevron && onClick != null) {
                    AppTheme.paddings.padding4
                } else {
                    AppTheme.paddings.padding8
                },
                top = AppTheme.paddings.padding4,
                bottom = AppTheme.paddings.padding4
            ),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding2),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(
                modifier = Modifier.size(16.dp),
                imageVector = icon,
                contentDescription = title,
                tint = contentColor,
            )
        }
        Text(
            text = title,
            style = AppTheme.typography.titleSmall,
            color = contentColor,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1
        )

        if (showChevron && onClick != null) {
            Icon(
                modifier = Modifier.size(16.dp),
                imageVector = AppTheme.icons.right,
                contentDescription = null,
                tint = contentColor,
            )
        }
    }
}