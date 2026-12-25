package com.egormelnikoff.schedulerutmiit.core.ui.components.informer

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Blue
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Green
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Red
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Yellow

@Composable
fun AppInformer(
    icon: ImageVector? = null,
    title: String? = null,
    subtitle: String? = null,
    style: AppInformerStyle = AppInformerStyle.NEUTRAL,
    firstButton: (@Composable () -> Unit)? = null,
    secondButton: (@Composable () -> Unit)? = null,
    onCloseClick: (() -> Unit)? = null
) {
    val backgroundColor = when (style) {
        AppInformerStyle.NEUTRAL -> Blue.copy(alpha = 0.17f)
        AppInformerStyle.SUCCESS -> Green.copy(alpha = 0.17f)
        AppInformerStyle.NEGATIVE -> Red.copy(alpha = 0.17f)
        AppInformerStyle.WARNING -> Yellow.copy(alpha = 0.17f)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(AppTheme.shapes.medium)
            .background(backgroundColor)
            .padding(
                AppTheme.paddings.padding12,
            ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding16)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
        ) {
            icon?.let {
                Icon(
                    modifier = Modifier
                        .size(20.dp),
                    tint = AppTheme.colors.onBackground,
                    imageVector = icon,
                    contentDescription = title
                )
            }

            Column(
                modifier = Modifier.weight(1f),
            ) {
                title?.let {
                    Text(
                        text = title,
                        style = AppTheme.typography.titleMedium,
                        color = AppTheme.colors.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2
                    )
                }

                if (title != null && subtitle != null) {
                    SpacerHeight(AppTheme.paddings.padding4)
                }

                subtitle?.let {
                    Text(
                        text = subtitle,
                        style = AppTheme.typography.bodyMedium,
                        color = AppTheme.colors.onPrimaryContainer,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 5
                    )
                }

                if (firstButton != null || secondButton != null) {
                    SpacerHeight(AppTheme.paddings.padding12)

                    FlowRow(
                        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
                        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
                    ) {
                        firstButton?.invoke()
                        secondButton?.invoke()
                    }
                }
            }

            onCloseClick?.let {
                Icon(
                    modifier = Modifier
                        .size(20.dp)
                        .clickable(
                            onClick = onCloseClick,
                            indication = null,
                            interactionSource = null
                        ),
                    tint = AppTheme.colors.onBackground,
                    imageVector = AppTheme.icons.clear,
                    contentDescription = title
                )
            }
        }
    }
}

enum class AppInformerStyle {
    NEUTRAL, SUCCESS, NEGATIVE, WARNING
}