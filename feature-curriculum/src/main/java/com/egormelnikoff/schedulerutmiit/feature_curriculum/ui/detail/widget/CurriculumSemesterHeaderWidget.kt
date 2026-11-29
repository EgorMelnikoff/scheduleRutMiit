package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.RoundedBox
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R

@Composable
internal fun CurriculumSemesterHeaderWidget(
    title: String,
    disciplinesCount: Int,
    expanded: Boolean,
    onClick: () -> Unit
) {
    val rotationAngle by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
    )
    val backgroundColor by animateColorAsState(
        targetValue = if (expanded) AppTheme.colors.primary else AppTheme.colors.secondaryContainer,
        animationSpec = tween(durationMillis = 300),
        label = "BackgroundColorAnimation"
    )
    val contentColor by animateColorAsState(
        targetValue = if (expanded) AppTheme.colors.onPrimary else AppTheme.colors.onBackground,
        animationSpec = tween(durationMillis = 300),
        label = "ContentColorAnimation"
    )
    val secondaryContentColor by animateColorAsState(
        targetValue = if (expanded) AppTheme.colors.onPrimary else AppTheme.colors.onSecondaryContainer,
        animationSpec = tween(durationMillis = 300),
        label = "SecondaryContentColorAnimation"
    )
    RoundedBox(
        backgroundColor = backgroundColor
    ) {
        AppCell(
            showChevron = false,
            onClick = onClick,
            end = {
                Icon(
                    modifier = Modifier.graphicsLayer(
                        rotationZ = rotationAngle
                    ),
                    icon = AppTheme.icons.down,
                    iconSize = 20.dp,
                    iconColor = secondaryContentColor
                )
            },
            center = {
                CenterContent(
                    title = {
                        TextBlock(
                            text = title,
                            typography = AppTheme.typography.titleMedium,
                            color = contentColor,
                        )
                    },
                    subtitle = {
                        TextBlock(
                            text = pluralStringResource(
                                R.plurals.curriculum_detail_disciplines_count,
                                disciplinesCount,
                                disciplinesCount
                            ),
                            typography = AppTheme.typography.bodyMedium,
                            color = secondaryContentColor,
                        )
                    }
                )
            }
        )
    }
}
