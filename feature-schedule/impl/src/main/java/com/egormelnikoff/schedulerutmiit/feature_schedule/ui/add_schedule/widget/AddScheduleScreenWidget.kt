package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.widget

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppAlertBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.bottom_sheet.BottomSheetDatePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addScheduleStateMock
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.editScheduleStateMock
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AddScheduleScreenWidget(
    state: AddScheduleState,
    onAction: (AddScheduleAction) -> Unit
) {
    val focusManager = LocalFocusManager.current

    AppScaffold(
        header = {
            AppCenteredTopBar(
                titleText = stringResource(
                    if (state.isEdit) R.string.schedule_renaming
                    else R.string.schedule_create_schedule
                ),
                rounded = true,
                navAction = {
                    onAction(AddScheduleAction.OnBackClicked)
                }
            )
        },
        footer = {
            AppButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppTheme.paddings.padding16),
                buttonTitle = stringResource(
                    if (state.isEdit) R.string.schedule_save
                    else R.string.schedule_create
                ),
                enabled = state.saveEnabled,
                onClick = {
                    onAction(AddScheduleAction.OnSaveClicked)
                }
            )
        }
    ) { paddingValues ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues
        ) {
            item {
                AddScheduleWidget(
                    focusManager = focusManager,
                    state = state,
                    onAction = onAction
                )
            }
        }
    }



    if (state.showDialogStartDate) {
        val today = LocalDate.now()

        BottomSheetDatePicker(
            selectedDate = state.startDate,
            startDate = today,
            endDate = today.plusYears(1),
            onDateSelect = { startDate ->
                onAction(AddScheduleAction.OnUpdateStartDate(startDate))
            },
            onShowDialog = { show ->
                onAction(AddScheduleAction.OnShowDialogStartDate(show))
            }
        )
    }

    if (state.showDialogEndDate) {
        val today = LocalDate.now()

        BottomSheetDatePicker(
            selectedDate = state.endDate,
            startDate = if (state.isEdit) {
                state.originalEndDate ?: today
            } else {
                state.startDate ?: today
            },
            endDate = if (state.isEdit) {
                maxOf(today.plusYears(1), state.originalEndDate ?: today)
            } else {
                today.plusYears(1)
            },
            onDateSelect = { endDate ->
                onAction(AddScheduleAction.OnUpdateEndDate(endDate))
            },
            onShowDialog = { show ->
                onAction(AddScheduleAction.OnShowDialogEndDate(show))
            }
        )
    }

    if (state.showBackDialog) {
        AppAlertBottomSheet(
            dialogTitle = stringResource(R.string.schedule_exit),
            dialogText = stringResource(R.string.schedule_exit_message),
            onDismissRequest = {
                onAction(AddScheduleAction.OnBackSheetDismiss)
            },
            onConfirmation = {
                onAction(AddScheduleAction.OnBackConfirm)
            }
        )
    }
}


@Preview(locale = "ru")
@Composable
internal fun AddScheduleScreenWidgetPreview() {
    PreviewLightTheme {
        AddScheduleScreenWidget(addScheduleStateMock) { }
    }
}

@Preview(locale = "ru")
@Composable
internal fun EditScheduleScreenWidgetPreview() {
    PreviewLightTheme {
        AddScheduleScreenWidget(editScheduleStateMock) { }
    }
}
