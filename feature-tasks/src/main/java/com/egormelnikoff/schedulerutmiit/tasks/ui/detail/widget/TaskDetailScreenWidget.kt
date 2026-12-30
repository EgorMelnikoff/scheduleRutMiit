package com.egormelnikoff.schedulerutmiit.tasks.ui.detail.widget

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.bottom_sheet.BottomSheetDateRangePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.state.CalendarData
import com.egormelnikoff.schedulerutmiit.core.ui.components.time_picker.AppTimePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.tasks.ui.detail.TaskDetailAction
import com.egormelnikoff.schedulerutmiit.tasks.ui.detail.TaskDetailUiState
import java.time.LocalDate

@Composable
internal fun TaskDetailScreenWidget(
    state: TaskDetailUiState,
    onAction: (TaskDetailAction) -> Unit
) {

    val calendarData = remember {
        val today = LocalDate.now()

        CalendarData(
            startDate = today.minusYears(5),
            endDate = today.plusYears(5)
        )
    }

    val focusManager = LocalFocusManager.current

    AppScaffold(
        header = {
            AppCenteredTopBar(
                titleText = state.titleText.resolve(),
                rounded = true,
                navAction = {
                    onAction(TaskDetailAction.OnBackClicked)
                }
            )
        },
        footer = {
            AppButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = AppTheme.paddings.padding16
                    ),
                buttonTitle = state.buttonText.resolve(),
                enabled = state.isButtonEnabled,
                onClick = {
                    onAction(TaskDetailAction.OnSaveClicked)
                }
            )
        }
    ) { paddingValues ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues
        ) {
            item {
                TaskDetailWidget(
                    focusManager = focusManager,
                    state = state,
                    onAction = onAction
                )
            }
        }
    }

    if (state.showDateDialog) {
        BottomSheetDateRangePicker(
            selectableStartDate = calendarData.startDate,
            selectableEndDate = calendarData.endDate,

            selectedStartDate = state.startDate,
            selectedEndDate = state.endDate,

            onShowDialog = {
                onAction(TaskDetailAction.OnDateClicked(it))
            },
            onDateSelect = { start, end ->
                onAction(TaskDetailAction.OnDatesChanged(start, end))
            }
        )
    }
    if (state.showTimeDialog) {
        AppTimePicker(
            selectedTime = state.time,
            onTimeSelect = { time ->
                onAction(TaskDetailAction.OnTimeChanged(time))
            },
            onShowDialog = {
                onAction(TaskDetailAction.OnTimeClicked(it))
            },
        )
    }
}
