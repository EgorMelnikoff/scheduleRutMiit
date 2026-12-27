package com.egormelnikoff.schedulerutmiit.tasks.ui.list.widget

import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Custom
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.check_box.AppCheckBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.getColorByIndex
import com.egormelnikoff.schedulerutmiit.tasks.R
import com.egormelnikoff.schedulerutmiit.tasks.domain.model.Task
import com.egormelnikoff.schedulerutmiit.tasks.ui.list.TaskListAction

@Composable
internal fun SingleTaskWidget(
    task: Task,
    onAction: (TaskListAction) -> Unit
) {
    var showExpandedMenu by remember { mutableStateOf(false) }

    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large
    ) {
        AppCell(
            start = {
                if (task.tag != 0) {
                    Icon(
                        icon = AppTheme.icons.circle,
                        iconSize = 16.dp,
                        iconColor = task.tag.getColorByIndex()
                    )
                }
            },
            center = {
                CenterContent(
                    title = {
                        TextBlock(
                            text = task.text,
                            decoration = if (task.isCompleted) {
                                TextDecoration.LineThrough
                            } else null,
                        )
                    },
                    subtitle = {
                        TextBlock(
                            text = task.date.format(DateTimeFormatters.dayMonthYearFormatter)
                                    + ", " + task.time.format(DateTimeFormatters.hourMinuteFormatter),
                            typography = AppTheme.typography.bodyMedium,
                            color = AppTheme.colors.onPrimaryContainer,
                        )
                    }
                )
            },
            end = {
                Custom {
                    AppCheckBox(
                        checked = task.isCompleted,
                        onCheckedChange = { isCompleted ->
                            onAction(
                                TaskListAction.OnUpdateIsCompleted(
                                    id = task.id,
                                    date = task.date,
                                    isCompleted = isCompleted
                                )
                            )
                        }
                    )
                }
            },
            showChevron = false,
            onLongClick = {
                showExpandedMenu = !showExpandedMenu
            },
            onClick = {
                onAction(
                    TaskListAction.OnTaskClicked(
                        taskId = task.id,
                        date = task.date,
                    )
                )
            }
        )

        SingleTaskExpandedMenuWidget(
            show = showExpandedMenu,
            onDismiss = {
                showExpandedMenu = false
            },
            task = task,
            onAction = onAction
        )
    }
}

@Composable
private fun SingleTaskExpandedMenuWidget(
    show: Boolean,
    onDismiss: () -> Unit,
    task: Task,
    onAction: (TaskListAction) -> Unit
) {
    DropdownMenu(
        containerColor = AppTheme.colors.background,
        expanded = show,
        shape = AppTheme.shapes.medium,
        onDismissRequest = onDismiss
    ) {
        DropdownMenuItem(
            colors = MenuDefaults.itemColors().copy(
                textColor = AppTheme.colors.error,
                leadingIconColor = AppTheme.colors.error
            ),
            leadingIcon = {
                Icon(
                    imageVector = AppTheme.icons.delete,
                    contentDescription = null
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.tasks_delete)
                )
            },
            onClick = {
                onAction(
                    TaskListAction.OnDeleteByDateAndId(
                        id = task.id,
                        date = task.date
                    )
                )
            }
        )
        DropdownMenuItem(
            colors = MenuDefaults.itemColors().copy(
                textColor = AppTheme.colors.error,
                leadingIconColor = AppTheme.colors.error
            ),
            leadingIcon = {
                Icon(
                    imageVector = AppTheme.icons.deleteAll,
                    contentDescription = null
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.tasks_delete_all)
                )
            },
            onClick = {
                onAction(
                    TaskListAction.OnDeleteById(
                        id = task.id,
                    )
                )
            }
        )
    }
}