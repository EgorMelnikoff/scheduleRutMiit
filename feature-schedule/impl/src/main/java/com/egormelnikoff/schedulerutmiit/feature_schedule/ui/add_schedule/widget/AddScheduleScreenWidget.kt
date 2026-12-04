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
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.bottom_sheet.BottomSheetDateRangePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addNonPeriodicScheduleStateMock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AddScheduleScreenWidget(
    addScheduleState: AddScheduleState,
    onAction: (AddScheduleAction) -> Unit
) {
    val focusManager = LocalFocusManager.current

    AppScaffold(
        header = {
            AppCenteredTopBar(
                titleText = stringResource(R.string.schedule_create_schedule),
                rounded = true,
                navAction = {
                    onAction(AddScheduleAction.OnShowBackDialog(true))
                }
            )
        },
        footer = {
            AppButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AppTheme.paddings.padding16),
                buttonTitle = stringResource(R.string.schedule_create),
                enabled = addScheduleState.isButtonEnabled,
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
                AddScheduleInfoWidget(
                    focusManager = focusManager,
                    addScheduleState = addScheduleState,
                    onAction = onAction
                )
            }

            item {
                AddScheduleTypeWidget(
                    addScheduleState = addScheduleState,
                    onAction = onAction
                )
            }
        }
    }

    if (addScheduleState.showDialogDate) {
        BottomSheetDateRangePicker(
            selectedStartDate = addScheduleState.startDate,
            selectedEndDate = addScheduleState.endDate,
            onDateSelect = { startDate, endDate ->
                onAction(AddScheduleAction.OnUpdateDates(startDate, endDate))
            },
            onShowDialog = { show ->
                onAction(AddScheduleAction.OnShowDialogDate(show))
            }
        )
    }

    if (addScheduleState.showBackDialog) {
        AppAlertBottomSheet(
            dialogTitle = stringResource(R.string.schedule_exit),
            dialogText = stringResource(R.string.schedule_exit_message),
            onDismissRequest = {
                onAction(AddScheduleAction.OnShowBackDialog(false))
            },
            onConfirmation = {
                onAction(AddScheduleAction.OnBackClicked)
            }
        )
    }
}


@Preview(locale = "ru")
@Composable
internal fun AddScheduleScreenWidgetPreview() {
    PreviewLightTheme {
        AddScheduleScreenWidget(addNonPeriodicScheduleStateMock) { }
    }
}
