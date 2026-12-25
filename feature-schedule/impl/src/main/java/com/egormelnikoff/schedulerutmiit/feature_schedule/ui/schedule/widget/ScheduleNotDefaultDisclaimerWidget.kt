package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.widget

import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformer
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformerButton
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AnimatedIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.ScheduleAction

@Composable
internal fun ScheduleNotDefaultDisclaimerWidget(
    isHidden: Boolean,
    onAction: (ScheduleAction) -> Unit
) {
    AnimatedIsland(
        isHidden = isHidden
    ) {
        AppInformer(
            icon = AppTheme.icons.info,
            title = "Неосновное расписание",
            subtitle = "Расписание не будет открываться по умолчанию и отображаться в виджете",
            firstButton = {
                AppInformerButton(
                    text = "Сделать основным",
                    onClick = {
                        onAction(ScheduleAction.OnSetDefaultCurrentSchedule)
                    }
                )
            }
        )
    }
}