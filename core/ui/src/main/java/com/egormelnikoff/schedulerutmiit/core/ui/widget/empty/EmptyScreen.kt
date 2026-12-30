package com.egormelnikoff.schedulerutmiit.core.ui.widget.empty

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun EmptyScreen(
    modifier: Modifier = Modifier,
    background: Color = AppTheme.colors.surface,
    paddingValues: PaddingValues = PaddingValues(AppTheme.paddings.none),

    icon: ImageVector? = null,
    title: String? = null,
    subtitle: String? = null,
    content: (@Composable () -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(background)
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
            icon?.let {
                Box(
                    modifier = Modifier
                        .size(82.dp)
                        .background(
                            color = AppTheme.colors.primaryContainer,
                            shape = AppTheme.shapes.medium
                        )
                        .padding(AppTheme.paddings.padding8)
                ) {
                    Icon(
                        modifier = Modifier
                            .size(36.dp)
                            .align(Alignment.Center),
                        imageVector = icon,
                        contentDescription = null,
                        tint = AppTheme.colors.onPrimaryContainer

                    )
                }
            }
            SpacerHeight(AppTheme.paddings.padding24)
            title?.let {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = it,
                    style = AppTheme.typography.titleLarge,
                    color = AppTheme.colors.onBackground,
                    textAlign = TextAlign.Center
                )
                SpacerHeight(AppTheme.paddings.padding12)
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

            content?.let {
                SpacerHeight(AppTheme.paddings.padding20)
                content()
            }

        }
    }
}