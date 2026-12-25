package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformer
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformerButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformerStyle
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AnimatedIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.ScheduleAction

@Composable
internal fun ScheduleNotSavedDisclaimerWidget(
    isHidden: Boolean,
    onAction: (ScheduleAction) -> Unit
) {
    AnimatedIsland(
        isHidden = isHidden
    ) {
        AppInformer(
            icon = AppTheme.icons.warning,
            style = AppInformerStyle.WARNING,
            title = stringResource(R.string.schedule_is_not_saved),
            subtitle = "При закрытии приложения расписание не будет сохранено и при сбоях сервера может быть недоступно",
            firstButton = {
                AppInformerButton(
                    text = stringResource(R.string.schedule_save),
                    style = AppInformerStyle.WARNING,
                    onClick = {
                        onAction(ScheduleAction.OnSaveScheduleClicked)
                    }
                )
            }
        )
    }
}