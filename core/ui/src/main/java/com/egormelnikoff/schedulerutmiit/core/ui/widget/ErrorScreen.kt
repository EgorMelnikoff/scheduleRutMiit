package com.egormelnikoff.schedulerutmiit.core.ui.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun ErrorScreen(
    title: String? = null,
    subtitle: String? = null,
    button: @Composable (() -> Unit)? = null,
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
            verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
        ) {
            title?.let {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = it,
                    style = AppTheme.typography.titleLarge,
                    color = AppTheme.colors.onBackground,
                    textAlign = TextAlign.Center
                )
            }
            subtitle?.let {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = it,
                    style = AppTheme.typography.bodyMedium,
                    color = AppTheme.colors.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )
            }
        }

        Box(
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            button?.invoke()
        }
    }
}