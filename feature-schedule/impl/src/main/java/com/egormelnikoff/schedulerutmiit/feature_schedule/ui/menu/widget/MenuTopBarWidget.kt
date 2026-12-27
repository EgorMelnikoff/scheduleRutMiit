package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.widget

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
                IconButton(
                    onClick = {
                        onAction(MenuAction.OnSettingsClicked)
                    }
                ) {
                    Icon(
                        modifier = Modifier.size(20.dp),
                        imageVector = AppTheme.icons.settingsFill,
                        contentDescription = null
                    )
                }
            }
        },
        rounded = true,
    )
}