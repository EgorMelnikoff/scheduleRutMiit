package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Blue
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Green
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Red
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Violet
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.MenuAction

internal fun LazyListScope.menuFeaturesWidget(
    onAction: (MenuAction) -> Unit
) {
    item {
        AppIsland(
            modifier = Modifier.fillMaxWidth(),
            shape = AppTheme.shapes.large,
            backgroundColor = AppTheme.colors.surface
        ) {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        vertical = AppTheme.paddings.padding8,
                        horizontal = AppTheme.paddings.padding12
                    ),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
                maxItemsInEachRow = 3
            ) {
                AppActionItem(
                    title = stringResource(R.string.schedule_find),
                    icon = AppTheme.icons.search,
                    color = Blue.copy(alpha = 0.5f),
                    onClick = {
                        onAction(MenuAction.OnFindScheduleClicked)
                    }
                )

                AppActionItem(
                    title = stringResource(R.string.schedule_create_schedule),
                    icon = AppTheme.icons.create,
                    color = Green.copy(alpha = 0.5f),
                    onClick = {
                        onAction(MenuAction.OnCreateScheduleClicked)
                    }
                )

                AppActionItem(
                    title = stringResource(R.string.schedule_your_schedules),
                    icon = AppTheme.icons.list,
                    color = Violet.copy(alpha = 0.5f),
                    onClick = {
                        onAction(MenuAction.OnSavedSchedulesClicked)
                    }
                )

                AppActionItem(
                    title = stringResource(R.string.schedule_tasks),
                    icon = AppTheme.icons.tasks,
                    color = Red.copy(alpha = 0.5f),
                    onClick = {
                        onAction(MenuAction.OnTasksClicked)
                    }
                )

                Box(
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
internal fun FlowRowScope.AppActionItem(
    badgeText: String? = null,
    title: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .width(72.dp)
            .clip(
                AppTheme.shapes.medium
            )
            .clickable(
                onClick = onClick
            )
            .padding(AppTheme.paddings.padding8),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BadgedBox(
            badge = {
                badgeText?.let {
                    Badge(
                        containerColor = AppTheme.colors.primary,
                        contentColor = AppTheme.colors.onPrimary
                    ) {
                        Text(
                            text = it,
                            style = AppTheme.typography.bodySmall
                        )
                    }
                }
            }
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(
                        color = AppTheme.colors.primaryContainer,
                        shape = AppTheme.shapes.medium
                    )
                    .padding(AppTheme.paddings.padding8)
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(42.dp)
                        .background(
                            color = color,
                            shape = AppTheme.shapes.small
                        )
                        .padding(AppTheme.paddings.padding8)
                ) {
                    Icon(
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.Center),
                        imageVector = icon,
                        contentDescription = title,
                        tint = AppTheme.colors.onPrimary

                    )
                }
            }
        }


        Text(
            modifier = Modifier.width(88.dp),
            text = title,
            textAlign = TextAlign.Center,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
            color = AppTheme.colors.onBackground,
            style = AppTheme.typography.bodyMedium,
        )
    }
}