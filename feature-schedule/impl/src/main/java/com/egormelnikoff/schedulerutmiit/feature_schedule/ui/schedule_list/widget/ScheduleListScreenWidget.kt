package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppAlertBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarHost
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.widget.EmptyScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListUiState

@Composable
internal fun ScheduleListScreenWidget(
    state: ScheduleListUiState,
    snackbarHostState: SnackbarHostState,
    onAction: (ScheduleListAction) -> Unit
) {
    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        onAction(ScheduleListAction.OnImportData(uri))
    }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        uri?.let { onAction(ScheduleListAction.OnExportData(it)) }
    }

    AppScaffold(
        header = {
            ScheduleListHeaderWidget(
                onAction = onAction
            )
        },
        footer = if (state.schedules.isNotEmpty()) {
            {
                ScheduleListFooterWidget(
                    isButtonEnabled = state.isButtonEnabled,
                    onAction = onAction
                )
            }
        } else {
            null
        },
        snackbar = {
            AppSnackbarHost(
                snackBarHostState = snackbarHostState
            )
        }
    ) { paddingValues ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues
        ) {
            if (state.schedules.isNotEmpty()) {
                items(state.schedules) { schedule ->
                    ScheduleItemWidget(
                        schedule = schedule,
                        onAction = onAction
                    )
                }
            } else {
                item {
                    EmptyScreen(
                        modifier = Modifier.fillParentMaxSize(),
                        title = stringResource(R.string.schedule_shrug),
                        subtitle = stringResource(R.string.schedule_no_timetables),
                        isBoldTitle = false,
                        paddingValues = paddingValues
                    )
                }
            }
        }
    }

    if (state.isMoreSheetVisible) {
        ScheduleListMoreSheetWidget(
            onExportClick = {
                exportLauncher.launch("backup")
            },
            onAction = onAction
        )
    }

    state.scheduleSheetId?.let { scheduleId ->
        ScheduleListScheduleSheetWidget(
            scheduleId = scheduleId,
            onAction = onAction
        )
    }

    if (state.isImportSheetVisible) {
        AppAlertBottomSheet(
            onDismissRequest = {
                onAction(ScheduleListAction.OnDismissImportSheet)
            },
            onConfirmation = {
                importLauncher.launch(arrayOf("application/json"))
            },
            dialogTitle = stringResource(R.string.schedule_import_alert_title),
            dialogText = stringResource(R.string.schedule_import_message)
        )
    }

    state.deleteScheduleId?.let {
        AppAlertBottomSheet(
            onDismissRequest = {
                onAction(ScheduleListAction.OnDismissDeleteSheet)
            },
            onConfirmation = {
                onAction(ScheduleListAction.OnConfirmDeleteClicked)
            },
            dialogTitle = stringResource(R.string.schedule_delete_schedule_alert),
            dialogText = stringResource(R.string.schedule_delete_schedule_message),
            confirmText = stringResource(R.string.schedule_delete)
        )
    }
}
