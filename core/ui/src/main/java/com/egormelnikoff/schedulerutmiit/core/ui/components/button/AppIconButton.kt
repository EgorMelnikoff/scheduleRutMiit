package com.egormelnikoff.schedulerutmiit.core.ui.components.button

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

enum class AppIconButtonStyle {
    ERROR, ACTION, ACTION_PRIMARY, ACTION_PRIMARY_CONTAINER, PRIMARY, PRIMARY_CONTAINER, SECONDARY_CONTAINER
}

enum class AppIconButtonSize {
    SMALL, MEDIUM, LARGE
}

@Composable
fun AppIconButton(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    withBadge: Boolean = false,
    shape: CornerBasedShape = CircleShape,
    style: AppIconButtonStyle = AppIconButtonStyle.ACTION,
    size: AppIconButtonSize = AppIconButtonSize.MEDIUM,
    onClick: () -> Unit,
) {
    val buttonSize = remember(size) {
        when (size) {
            AppIconButtonSize.SMALL -> 40.dp
            AppIconButtonSize.MEDIUM -> 40.dp
            AppIconButtonSize.LARGE -> 48.dp
        }
    }

    val iconSize = remember(size) {
        when (size) {
            AppIconButtonSize.SMALL -> 20.dp
            AppIconButtonSize.MEDIUM -> 24.dp
            AppIconButtonSize.LARGE -> 24.dp
        }
    }

    val colors = when (style) {
        AppIconButtonStyle.ERROR -> IconButtonDefaults.iconButtonColors().copy(
            containerColor = AppTheme.semanticColors.error,
            contentColor = AppTheme.semanticColors.onError
        )

        AppIconButtonStyle.ACTION -> IconButtonDefaults.iconButtonColors().copy(
            containerColor = Color.Unspecified,
            contentColor = AppTheme.colors.onBackground
        )

        AppIconButtonStyle.ACTION_PRIMARY -> IconButtonDefaults.iconButtonColors().copy(
            containerColor = Color.Unspecified,
            contentColor = AppTheme.colors.primary
        )

        AppIconButtonStyle.ACTION_PRIMARY_CONTAINER -> IconButtonDefaults.iconButtonColors().copy(
            containerColor = Color.Unspecified,
            contentColor = AppTheme.colors.onPrimaryContainer
        )

        AppIconButtonStyle.PRIMARY -> IconButtonDefaults.iconButtonColors().copy(
            containerColor = AppTheme.colors.primary,
            contentColor = AppTheme.colors.onPrimary,
        )
        AppIconButtonStyle.SECONDARY_CONTAINER -> IconButtonDefaults.iconButtonColors().copy(
            containerColor = AppTheme.colors.secondaryContainer,
            contentColor = AppTheme.colors.onSecondaryContainer,
        )
        AppIconButtonStyle.PRIMARY_CONTAINER -> IconButtonDefaults.iconButtonColors().copy(
            containerColor = AppTheme.colors.primaryContainer,
            contentColor = AppTheme.colors.onPrimaryContainer,
        )
    }


    IconButton(
        modifier = modifier.size(buttonSize),
        shape = shape,
        onClick = onClick,
        colors = colors
    ) {
        BadgedBox(
            badge = {
                if (withBadge) {
                    Badge(
                        containerColor = AppTheme.colors.error
                    )
                }
            }
        ) {
            Icon(
                modifier = Modifier.size(iconSize),
                imageVector = icon,
                contentDescription = null
            )
        }
    }
}