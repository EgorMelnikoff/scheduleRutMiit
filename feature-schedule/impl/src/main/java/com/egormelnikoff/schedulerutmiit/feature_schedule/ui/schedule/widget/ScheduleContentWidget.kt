package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.widget

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.settings.api.model.ScheduleView
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.state.CalendarState
import com.egormelnikoff.schedulerutmiit.core.ui.components.pull_to_refresh.AppPullToRefreshBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.empty.EmptyScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.ScheduleAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.ScheduleUiState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.model.TimetableVo

@Composable
internal fun ScheduleContentWidget(
    state: ScheduleUiState,
    schedule: Schedule,
    timetableVo: TimetableVo?,
    scheduleCalendarState: CalendarState?,
    scheduleListState: LazyListState,
    contentPadding: PaddingValues,
    onAction: (ScheduleAction) -> Unit
) {
    BackHandler(
        !schedule.isDefault
    ) {
        onAction(ScheduleAction.OnReturnToDefaultClicked)
    }

    BackHandler(
        state.isRefreshing
    ) {
        onAction(ScheduleAction.OnCancelRefresh)
    }

    AppScaffold(
        header = {
            ScheduleHeaderWidget(
                schedule = schedule,
                scheduleTypeName = timetableVo?.timetable?.timetableType?.typeName,
                scheduleView = state.scheduleView,
                onAction = onAction
            )
        }
    ) { paddingValues ->
        if (scheduleCalendarState != null && timetableVo != null) {
            AppPullToRefreshBox(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = paddingValues.calculateTopPadding()),
                onRefresh = {
                    onAction(ScheduleAction.OnP2R)
                },
                enabled = state.isSaved,
                isRefreshing = state.isRefreshing
            ) {
                Column {
                    ScheduleNotSavedDisclaimerWidget(
                        isHidden = state.isSaved,
                        onAction = onAction
                    )
                    ScheduleNotDefaultDisclaimerWidget(
                        isHidden = state.schedule?.isDefault == true || !state.isSaved,
                        onAction = onAction
                    )
                    AnimatedContent(
                        targetState = state.scheduleView,
                        transitionSpec = {
                            fadeIn() + slideInVertically(
                                initialOffsetY = { it / 2 }
                            ) togetherWith fadeOut() +
                                    slideOutVertically(
                                        targetOffsetY = { it / 2 }
                                    )
                        }
                    ) { targetState ->
                        when (targetState) {
                            ScheduleView.LIST -> {
                                ScheduleListWidget(
                                    scheduleListState = scheduleListState,
                                    isSavedSchedule = state.isSaved,
                                    timetableVo = timetableVo,
                                    eventView = state.eventView,
                                    paddingBottom = contentPadding.calculateBottomPadding(),
                                    onAction = onAction
                                )
                            }

                            else -> {
                                ScheduleCalendarWidget(
                                    timetableVo = timetableVo,
                                    isSavedSchedule = state.isSaved,
                                    scheduleCalendarState = scheduleCalendarState,
                                    today = state.time.toLocalDate(),
                                    eventsCountView = state.eventsCountView,
                                    eventView = state.eventView,
                                    paddingBottom = contentPadding.calculateBottomPadding(),
                                    onAction = onAction
                                )
                            }
                        }
                    }
                }
            }
        } else {
            EmptyScreen(
                subtitle = stringResource(R.string.schedule_empty_here),
                background = AppTheme.colors.background,
                paddingValues = paddingValues
            )
        }
    }

    if (state.scheduleSheet) {
        ScheduleSheetWidget(
            schedule = schedule,
            currentTimetable = timetableVo?.timetable,
            timetables = state.timetables,
            today = state.time.toLocalDate(),
            isSavedSchedule = state.isSaved,
            haveHiddenEvents = timetableVo?.haveHiddenEvents == true,
            haveNotEmptyTimetables = state.timetables.isNotEmpty(),
            onAction = onAction
        )
    }
}
