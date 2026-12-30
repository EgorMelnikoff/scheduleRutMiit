package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.widget

import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.MenuAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.MenuUiState

@Composable
internal fun MenuTopBarWidget(
    state: MenuUiState,
    onAction: (MenuAction) -> Unit
) {
    AppTopBar(
        titleText = state.titleText?.resolve(),
        subtitleText = state.subtitleText?.resolve(),
        backgroundColor = AppTheme.colors.surface,
        end = {
            BadgedBox(
                badge = {
                    if (state.updatesAvailable) {
                        Badge(
                            containerColor = AppTheme.colors.error,
                            contentColor = Color.Unspecified
                        )
                    }
                }
            ) {
                AppIconButton(
                    icon = AppTheme.icons.settingsFill,
                    size = AppIconButtonSize.SMALL,
                    onClick = {
                        onAction(MenuAction.OnSettingsClicked)
                    }
                )
            }
        },
        rounded = true,
    )
}