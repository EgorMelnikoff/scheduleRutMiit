package com.egormelnikoff.schedulerutmiit.core.ui.containers

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun RoundedBox(
    modifier: Modifier = Modifier,
    title: String? = null,
    backgroundColor: Color = AppTheme.colors.background,
    shape: CornerBasedShape? = AppTheme.shapes.medium,
    onClick: () -> Unit = {},
    content: @Composable () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
    ) {
        title?.let {
            Text(
                modifier = Modifier.padding(horizontal = AppTheme.paddings.padding4),
                text = it,
                style = AppTheme.typography.titleSmall,
                color = AppTheme.colors.onPrimaryContainer,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Box(
            modifier = modifier
                .let {
                    if (shape != null) it.clip(shape) else it
                }
                .clickable {
                    onClick()
                }
                .background(backgroundColor)
        ) {
            content.invoke()
        }
    }

}