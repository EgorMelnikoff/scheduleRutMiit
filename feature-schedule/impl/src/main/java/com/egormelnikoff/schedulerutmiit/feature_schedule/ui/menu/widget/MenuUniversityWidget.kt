package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.widget

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Badge
import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.MenuAction

internal fun LazyListScope.menuUniversityWidget(
    onAction: (MenuAction) -> Unit
) {
    item {
        AppColumnIslands(
            items = listOf(
                {
                    AppCell(
                        start = {
                            Icon(
                                icon = AppTheme.icons.news,
                                iconSize = 16.dp,
                                iconColor = AppTheme.colors.onPrimaryContainer
                            )
                        },
                        center = {
                            TextBlock(
                                text = stringResource(R.string.schedule_news),
                            )
                        },
                        onClick = {
                            onAction(MenuAction.OnNewsCLicked)
                        }
                    )
                }, {
                    AppCell(
                        start = {
                            Icon(
                                icon = AppTheme.icons.person,
                                iconSize = 16.dp,
                                iconColor = AppTheme.colors.onPrimaryContainer
                            )
                        },
                        center = {
                            TextBlock(
                                text = stringResource(R.string.schedule_curriculum_list),
                            )
                        },
                        onClick = {
                            onAction(MenuAction.OnCurriculumClicked)
                        }
                    )
                }, {
                    AppCell(
                        start = {
                            Icon(
                                icon = AppTheme.icons.tasks,
                                iconSize = 16.dp,
                                iconColor = AppTheme.colors.onPrimaryContainer
                            )
                        },
                        center = {
                            TextBlock(
                                text = stringResource(R.string.schedule_tasks),
                            )
                        },
                        onClick = {
                            onAction(MenuAction.OnTasksClicked)
                        }
                    )
                }, {
                    AppCell(
                        start = {
                            Icon(
                                icon = AppTheme.icons.schema,
                                iconSize = 16.dp,
                                iconColor = AppTheme.colors.onPrimaryContainer
                            )
                        },
                        center = {
                            TextBlock(
                                text = stringResource(R.string.schedule_structure),
                                label = {
                                    Badge(
                                        containerColor = AppTheme.colors.primary,
                                        contentColor = AppTheme.colors.onPrimary
                                    ) {
                                        Text(
                                            text = stringResource(R.string.schedule_soon),
                                            style = AppTheme.typography.bodySmall
                                        )
                                    }
                                }
                            )
                        },
                    )
                }
            )
        )
    }
}