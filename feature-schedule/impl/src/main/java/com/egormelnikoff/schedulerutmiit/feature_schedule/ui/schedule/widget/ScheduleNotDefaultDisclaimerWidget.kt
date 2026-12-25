package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformer
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformerButton
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AnimatedIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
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
            title = stringResource(R.string.schedule_not_default_title),
            subtitle = stringResource(R.string.schedule_not_default_message),
            firstButton = {
                AppInformerButton(
                    text = stringResource(R.string.schedule_make_default),
                    onClick = {
                        onAction(ScheduleAction.OnSetDefaultCurrentSchedule)
                    }
                )
            }
        )
    }
}
