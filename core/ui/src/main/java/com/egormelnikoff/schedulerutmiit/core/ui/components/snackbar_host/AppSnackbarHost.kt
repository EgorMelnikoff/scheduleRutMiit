package com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun AppSnackbarHost(
    snackBarHostState: SnackbarHostState,
) {
    SnackbarHost(
        modifier = Modifier.padding(horizontal = AppTheme.paddings.padding16),
        hostState = snackBarHostState
    ) { data ->
        val visuals = data.visuals as? AppSnackbarVisuals
        val type = visuals?.type ?: SnackBarType.INFO

        val contentColor = when (type) {
            SnackBarType.INFO -> AppTheme.colors.onPrimary
            SnackBarType.ERROR -> AppTheme.semanticColors.onError
            SnackBarType.SUCCESS -> AppTheme.semanticColors.onSuccess
            SnackBarType.WARNING -> AppTheme.semanticColors.onSuccess
        }

        val backgroundColor = when (type) {
            SnackBarType.INFO -> AppTheme.colors.primary
            SnackBarType.ERROR -> AppTheme.semanticColors.error
            SnackBarType.SUCCESS -> AppTheme.semanticColors.success
            SnackBarType.WARNING -> AppTheme.semanticColors.warning
        }

        val icon = when (type) {
            SnackBarType.INFO -> AppTheme.icons.info
            SnackBarType.ERROR -> AppTheme.icons.error
            SnackBarType.SUCCESS -> AppTheme.icons.success
            SnackBarType.WARNING -> AppTheme.icons.warning
        }

        Row(
            modifier = Modifier
                .clip(AppTheme.shapes.large)
                .background(
                    color = AppTheme.colors.onPrimaryContainer
                )
                .padding(
                    AppTheme.paddings.padding12
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
        ) {
            Box(
                modifier = Modifier
                    .background(
                        color = backgroundColor,
                        shape = AppTheme.shapes.small
                    )
                    .padding(
                        AppTheme.paddings.padding8
                    )
            ) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    imageVector = icon,
                    tint = contentColor,
                    contentDescription = null
                )
            }

            Text(
                modifier = Modifier.weight(1f),
                text = data.visuals.message,
                style = AppTheme.typography.titleMedium,
                color = AppTheme.colors.primaryContainer
            )

            if (data.visuals.withDismissAction) {
                CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 0.dp) {
                    IconButton(
                        onClick = {
                            data.dismiss()
                        }
                    ) {
                        Icon(
                            imageVector = AppTheme.icons.clear,
                            contentDescription = null,
                            tint = AppTheme.colors.primaryContainer
                        )
                    }
                }
            }
        }
    }
}