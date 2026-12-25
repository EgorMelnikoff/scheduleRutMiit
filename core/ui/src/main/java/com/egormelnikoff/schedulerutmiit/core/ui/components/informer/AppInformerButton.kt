package com.egormelnikoff.schedulerutmiit.core.ui.components.informer

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Blue
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Green
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Red
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Yellow

@Composable
fun AppInformerButton(
    text: String,
    style: AppInformerStyle = AppInformerStyle.NEUTRAL,
    onClick: () -> Unit
) {
    val backgroundColor = when (style) {
        AppInformerStyle.NEUTRAL -> Blue.copy(alpha = 0.1f)
        AppInformerStyle.SUCCESS -> Green.copy(alpha = 0.05f)
        AppInformerStyle.NEGATIVE -> Red.copy(alpha = 0.09f)
        AppInformerStyle.WARNING -> Yellow.copy(alpha = 0.15f)
    }

    Box(
        modifier = Modifier
            .clip(AppTheme.shapes.extraSmall)
            .clickable(
                onClick = onClick
            )
            .background(backgroundColor)
            .padding(
                horizontal = AppTheme.paddings.padding10,
                vertical = AppTheme.paddings.padding6
            ),
    ) {
        Text(
            text = text,
            style = AppTheme.typography.titleSmall,
            color = AppTheme.colors.onBackground,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1
        )
    }
}