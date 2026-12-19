package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheetButton
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListAction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ScheduleListScheduleSheetWidget(
    scheduleId: Long,
    onAction: (ScheduleListAction) -> Unit
) {
    AppBottomSheet(
        showHandle = false,
        contentPadding = PaddingValues(
            vertical = AppTheme.paddings.padding12,
        ),
        onDismiss = {
            onAction(ScheduleListAction.OnScheduleMoreDismiss)
        }
    ) {
        AppBottomSheetButton(
            icon = AppTheme.icons.edit,
            title = stringResource(R.string.schedule_rename),
            contentColor = AppTheme.colors.onBackground
        ) {
            onAction(ScheduleListAction.OnRenameClicked(scheduleId))
        }
        AppBottomSheetButton(
            icon = AppTheme.icons.delete,
            title = stringResource(R.string.schedule_delete),
            contentColor = AppTheme.colors.error
        ) {
            onAction(ScheduleListAction.OnDeleteClicked(scheduleId))
        }
    }
}