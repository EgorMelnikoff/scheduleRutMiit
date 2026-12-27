package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppAlertBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.bottom_sheet.BottomSheetDatePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.pager.AppPagerScreen
import com.egormelnikoff.schedulerutmiit.core.ui.components.time_picker.AppTimePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addEventStateMock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AddEventScreenWidget(
    state: AddEventState,
    onAction: (AddEventAction) -> Unit
) {
    val focusManager = LocalFocusManager.current

    Scaffold(
        topBar = {
            AppCenteredTopBar(
                titleText = if (state.isEdit) {
                    stringResource(R.string.schedule_editing)
                } else {
                    stringResource(R.string.schedule_create_class)
                },
                rounded = true,
                navAction = {
                    onAction(AddEventAction.OnShowBackDialog(true))
                }
            )
        }
    ) { contentPadding ->
        val pagerState = rememberPagerState(
            initialPage = 0
        ) { 3 }

        AppPagerScreen(
            pagerState = pagerState,
            isNextEnabled = { page ->
                when (page) {
                    0 -> state.name.isNotBlank()

                    1 -> state.timetable?.let { timetable ->
                        state.date != null &&
                                state.startTime != null &&
                                state.endTime != null &&
                                (timetable.recurrence != null && state.interval != -1 || timetable.recurrence == null)
                    } ?: false

                    2 -> state.isValid
                    else -> true
                }
            },
            onFinish = {
                if (state.date != null && state.startTime != null && state.endTime != null) {
                    onAction(AddEventAction.OnSaveClicked)
                }
            },
            paddingValues = PaddingValues(
                start = AppTheme.paddings.padding16,
                end = AppTheme.paddings.padding16,
                top = contentPadding.calculateTopPadding() + AppTheme.paddings.padding12,
                bottom = contentPadding.calculateBottomPadding()
            ),
            finishTitle = if (state.isEdit) {
                stringResource(R.string.schedule_save)
            } else {
                stringResource(R.string.schedule_create)
            }
        ) { page ->
            when (page) {
                0 -> FirstStepAddEventWidget(
                    focusManager = focusManager,
                    state = state,
                    onAction = onAction
                )

                1 -> SecondStepAddEventWidget(
                    focusManager = focusManager,
                    state = state,
                    onAction = onAction
                )

                2 -> ThirdStepAddEventWidget(
                    focusManager = focusManager,
                    state = state,
                    onAction = onAction
                )
            }
        }


        if (state.showDialogDate) {
            state.timetable?.let { timetable ->
                BottomSheetDatePicker(
                    selectedDate = state.date,
                    onDateSelect = { date ->
                        onAction(
                            AddEventAction.OnDateChanged(
                                date
                            )
                        )
                    },
                    onShowDialog = { show ->
                        onAction(
                            AddEventAction.OnShowDialogDate(
                                show
                            )
                        )
                    },
                    startDate = timetable.startDate,
                    endDate = timetable.endDate
                )
            }
        }
        if (state.showDialogStartTime) {
            AppTimePicker(
                selectedTime = state.startTime,
                onTimeSelect = { time ->
                    onAction(AddEventAction.OnStartTimeChanged(time))
                    if (state.startTime == null) {
                        onAction(
                            AddEventAction.OnEndTimeChanged(
                                time.plusHours(1)
                                    .plusMinutes(20)
                            )
                        )
                    }
                },
                onShowDialog = { show ->
                    onAction(
                        AddEventAction.OnShowDialogStartTime(
                            show
                        )
                    )
                },
            )
        }
        if (state.showDialogEndTime) {
            AppTimePicker(
                selectedTime = state.endTime,
                onTimeSelect = { time ->
                    onAction(
                        AddEventAction.OnEndTimeChanged(time)
                    )
                },
                onShowDialog = { show ->
                    onAction(
                        AddEventAction.OnShowDialogEndTime(
                            show
                        )
                    )
                }
            )
        }
        if (state.showBackDialog) {
            AppAlertBottomSheet(
                dialogTitle = stringResource(R.string.schedule_exit),
                dialogText = stringResource(R.string.schedule_exit_message),
                onDismissRequest = {
                    onAction(AddEventAction.OnShowBackDialog(false))
                },
                onConfirmation = {
                    onAction(AddEventAction.OnBackClicked)
                }
            )
        }
    }
}


@Preview(locale = "ru")
@Composable
internal fun EventScreenWidgetPreview() {
    PreviewLightTheme {
        AddEventScreenWidget(addEventStateMock) { }
    }
}
