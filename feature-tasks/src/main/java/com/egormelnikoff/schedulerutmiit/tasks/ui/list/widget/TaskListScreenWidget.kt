package com.egormelnikoff.schedulerutmiit.tasks.ui.list.widget

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.badge.AppCountBadge
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.Calendar
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.CalendarBarItem
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.state.rememberCalendarState
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.empty.EmptyScreen
import com.egormelnikoff.schedulerutmiit.tasks.R
import com.egormelnikoff.schedulerutmiit.tasks.ui.list.TaskListAction
import com.egormelnikoff.schedulerutmiit.tasks.ui.list.TaskListUiState

@Composable
internal fun TaskListScreenWidget(
    state: TaskListUiState,
    onAction: (TaskListAction) -> Unit
) {
    val calendarState = rememberCalendarState(state.calendarData)

    AppScaffold(
        header = {
            AppTopBar(
                titleText = stringResource(R.string.tasks_title)
            )
        },
        footer = {
            AppButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppTheme.paddings.padding16),
                buttonTitle = stringResource(R.string.tasks_create_task),
                onClick = {
                    onAction(TaskListAction.OnAddClicked)
                }
            )
        }
    ) { paddingValues ->
        Calendar(
            modifier = Modifier.padding(
                top = paddingValues.calculateTopPadding()
            ),
            calendarState = calendarState,
            showCalendarDialog = false,
            onShowCalendarDialog = { },
            showMonth = true,
            calendarBarItem = { _, currentDate ->
                val tasksPerDate = remember(currentDate, state.tasks) {
                    state.tasks[currentDate]
                }

                CalendarBarItem(
                    currentDate = currentDate,

                    isSelected = calendarState.selectedDate == currentDate,
                    isDisabled = currentDate !in calendarState.calendarData.startDate..calendarState.calendarData.endDate,
                    isToday = state.dateTime.toLocalDate() == currentDate,
                    selectDate = { date ->
                        calendarState.selectDate(date, tasksPerDate?.tasks?.isEmpty() ?: true)
                    }
                ) {
                    tasksPerDate?.let {
                        AppCountBadge(
                            count = tasksPerDate.tasks.size
                        )
                    }
                }
            }
        ) { _, currentDate ->
            val tasksPerDate = state.tasks[currentDate]
            val progressFloat = tasksPerDate?.progress ?: 0f


            val progressAnimated by animateFloatAsState(
                targetValue = progressFloat,
                animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
                label = "ProgressAnimation"
            )

            val successColor = AppTheme.semanticColors.success
            val warningColor = AppTheme.semanticColors.warning
            val errorColor = AppTheme.semanticColors.error

            val indicatorColor by remember(progressFloat) {
                derivedStateOf {
                    when {
                        progressFloat >= 1.0f -> successColor
                        progressFloat >= 0.5f -> warningColor
                        else -> errorColor
                    }
                }
            }

            val indicatorColorAnimated by animateColorAsState(
                targetValue = indicatorColor,
                animationSpec = tween(durationMillis = 300),
                label = "ColorAnimation"
            )

            LazyColumn(
                contentPadding = PaddingValues(
                    start = AppTheme.paddings.padding16,
                    end = AppTheme.paddings.padding16,
                    bottom = paddingValues.calculateBottomPadding()
                ),
                verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
            ) {
                if (tasksPerDate != null) {
                    item {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = AppTheme.paddings.padding4),
                            progress = { progressAnimated },
                            drawStopIndicator = {},
                            color = indicatorColorAnimated,
                            trackColor = AppTheme.colors.secondaryContainer
                        )
                    }
                    items(tasksPerDate.tasks, key = { it.id }) { task ->
                        SingleTaskWidget(
                            task = task,
                            onAction = onAction,
                        )
                    }
                } else {
                    item {
                        EmptyScreen(
                            modifier = Modifier.fillParentMaxSize(),
                            background = AppTheme.colors.background,
                            title = stringResource(R.string.tasks_no_tasks),
                            subtitle = stringResource(R.string.tasks_no_tasks_at_day)
                        )
                    }
                }
            }
        }
    }
}