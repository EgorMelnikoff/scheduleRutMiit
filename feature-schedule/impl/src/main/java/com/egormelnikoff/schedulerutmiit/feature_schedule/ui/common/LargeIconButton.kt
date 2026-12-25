package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
internal fun LargeIconButton(
    onClick: () -> Unit,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors().copy(
        containerColor = AppTheme.colors.secondaryContainer,
        contentColor = AppTheme.colors.onBackground
    ),
    icon: ImageVector,
    contentDescription: String
) {
    IconButton(
        modifier = Modifier.size(44.dp),
        onClick = onClick,
        colors = colors
    ) {
        Icon(
            modifier = Modifier.size(20.dp),
            imageVector = icon,
            contentDescription = contentDescription
        )
    }
}