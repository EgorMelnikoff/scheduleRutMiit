package com.egormelnikoff.schedulerutmiit.core.ui.widget.error

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun ErrorScreen(
    appError: AppErrorVo,
    retryText: String? = null,
    onRetry: () -> Unit = {},
    paddingValues: PaddingValues = PaddingValues(AppTheme.paddings.none)
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.surface)
            .padding(
                start = AppTheme.paddings.padding32,
                end = AppTheme.paddings.padding32,
                top = paddingValues.calculateTopPadding(),
                bottom = paddingValues.calculateBottomPadding()
            ),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(82.dp)
                    .background(
                        color = AppTheme.colors.primaryContainer,
                        shape = AppTheme.shapes.medium
                    )
                    .padding(AppTheme.paddings.padding8)
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(58.dp)
                        .background(
                            color = when (appError) {
                                is AppErrorVo.Error -> AppTheme.semanticColors.error
                                is AppErrorVo.Warning -> AppTheme.semanticColors.warning
                                is AppErrorVo.Info -> AppTheme.colors.primary
                            },
                            shape = AppTheme.shapes.small
                        )
                        .padding(AppTheme.paddings.padding8)
                ) {
                    Icon(
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.Center),
                        imageVector = when (appError) {
                            is AppErrorVo.Error -> AppTheme.icons.error
                            is AppErrorVo.Warning -> AppTheme.icons.warning
                            is AppErrorVo.Info -> AppTheme.icons.info
                        },
                        contentDescription = null,
                        tint = AppTheme.colors.onPrimary

                    )
                }
            }
            SpacerHeight(AppTheme.paddings.padding24)
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = appError.title.resolve(),
                style = AppTheme.typography.titleLarge,
                color = AppTheme.colors.onBackground,
                textAlign = TextAlign.Center
            )
            SpacerHeight(AppTheme.paddings.padding12)
            appError.subtitle?.let { subtitle ->
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = subtitle.resolve(),
                    style = AppTheme.typography.bodyMedium,
                    color = AppTheme.colors.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )
            }
        }

        if (retryText != null) {
            AppButton(
                modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter),
                buttonTitle = retryText,
                onClick = onRetry,
            )
        }
    }
}