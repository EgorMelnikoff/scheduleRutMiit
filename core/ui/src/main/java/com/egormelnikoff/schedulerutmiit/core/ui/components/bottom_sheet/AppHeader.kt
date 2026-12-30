package com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun AppHeader(
    modifier: Modifier = Modifier,
    title: String?,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    end: (@Composable () -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
        verticalAlignment = verticalAlignment
    ) {
        if (title != null) {
            Text(
                modifier = Modifier.weight(1f),
                text = title,
                style = AppTheme.typography.titleLarge,
                color = AppTheme.colors.onBackground,
                maxLines = 2
            )
        } else {
            Spacer(
                modifier = Modifier.weight(1f)
            )
        }

        end?.invoke()

        onDismiss?.let {
            AppIconButton(
                icon = AppTheme.icons.clear,
                style = AppIconButtonStyle.SECONDARY_CONTAINER,
                size = AppIconButtonSize.MEDIUM,
                onClick = onDismiss,
            )
        }
    }
}