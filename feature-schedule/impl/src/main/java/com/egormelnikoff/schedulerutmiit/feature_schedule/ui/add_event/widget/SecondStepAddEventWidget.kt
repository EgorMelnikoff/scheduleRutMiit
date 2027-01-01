package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.selector.DateTimeSelectorWidget
import com.egormelnikoff.schedulerutmiit.core.ui.widget.selector.DaySelector
import com.egormelnikoff.schedulerutmiit.core.ui.widget.selector.TimeSelector
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addEventStateMock

@Composable
internal fun SecondStepAddEventWidget(
    focusManager: FocusManager,
    state: AddEventState,
    onAction: (AddEventAction) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        AppIsland(
            backgroundColor = AppTheme.colors.surface,
            shape = AppTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(
                    AppTheme.paddings.padding12
                ),
                verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
            ) {
                if (state.timetable?.recurrence != null) {
                    DaySelector(
                        dateEvent = state.date,
                        onSelectDateEvent = { date ->
                            onAction(AddEventAction.OnDateChanged(date))
                        },
                        focusManager = focusManager
                    )
                    TimeSelector(
                        focusManager = focusManager,
                        startTime = state.startTime,
                        endTime = state.endTime,
                        onShowDialogStartTime = { show ->
                            onAction(AddEventAction.OnShowDialogStartTime(show))
                        },
                        onShowDialogEndTime = { show ->
                            onAction(AddEventAction.OnShowDialogEndTime(show))
                        }
                    )
                    RecurrenceWidget(
                        maxInterval = state.timetable.recurrence.interval,
                        currentInterval = state.interval,
                        currentPeriod = state.period,
                        onSelectInterval = { interval ->
                            onAction(AddEventAction.OnIntervalChanged(interval))
                        },
                        onSelectPeriod = { period ->
                            onAction(AddEventAction.OnPeriodChanged(period))
                        },
                    )
                } else {
                    DateTimeSelectorWidget(
                        focusManager = focusManager,
                        dateEvent = state.date,
                        startTime = state.startTime,
                        endTime = state.endTime,
                        onShowDialogDate = { show ->
                            onAction(AddEventAction.OnShowDialogDate(show))
                        },
                        onShowDialogStartTime = { show ->
                            onAction(AddEventAction.OnShowDialogStartTime(show))
                        },
                        onShowDialogEndTime = { show ->
                            onAction(AddEventAction.OnShowDialogEndTime(show))
                        }
                    )
                }
            }
        }
    }
}

@Preview(locale = "ru", showBackground = true)
@Composable
fun SecondStepAddEventWidgetPreview() {
    PreviewLightTheme {
        SecondStepAddEventWidget(LocalFocusManager.current, addEventStateMock) { }
    }
}