package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.ButtonType
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListAction

@Composable
internal fun ScheduleListFooterWidget(
    isButtonEnabled: Boolean,
    onAction: (ScheduleListAction) -> Unit
) {
    AppButton(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = AppTheme.paddings.padding16
            ),
        enabled = isButtonEnabled,
        buttonType = ButtonType.PRIMARY,
        buttonTitle = stringResource(R.string.schedule_make_default),
        onClick = {
            onAction(ScheduleListAction.OnMakeDefaultClicked)
        }
    )
}