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
internal fun ScheduleListMoreSheetWidget(
    onExportClick: () -> Unit,
    onAction: (ScheduleListAction) -> Unit
) {
    AppBottomSheet(
        showHandle = false,
        contentPadding = PaddingValues(
            vertical = AppTheme.paddings.padding12,
        ),
        onDismiss = {
            onAction(ScheduleListAction.OnMoreSheetDismiss)
        }
    ) {
        AppBottomSheetButton(
            icon = AppTheme.icons.resourceImport,
            title = stringResource(R.string.schedule_import),
            contentColor = AppTheme.colors.onBackground
        ) {
            onAction(ScheduleListAction.OnImportClicked)
        }
        AppBottomSheetButton(
            icon = AppTheme.icons.export,
            title = stringResource(R.string.schedule_export),
            contentColor = AppTheme.colors.onBackground
        ) {
            onExportClick()
        }
    }
}