package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextOverflow
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailUiState

@Composable
internal fun DeptDetailHeaderWidget(
    state: DeptDetailUiState,
    onAction: (DeptDetailAction) -> Unit
) {
    AppCenteredTopBar(
        navAction = {
            onAction(DeptDetailAction.OnBackClicked)
        },
        rounded = true,
        end = {
            state.info.url?.let { url ->
                AppIconButton(
                    icon = AppTheme.icons.openInNew,
                    size = AppIconButtonSize.SMALL,
                    onClick = {
                        onAction(DeptDetailAction.OnUrlClicked(url))
                    }
                )
            }
        },
        bottomLevel = if (state.mode is DeptDetailUiState.Mode.Content){
            {
                SpacerHeight(AppTheme.paddings.padding8)
                Text(
                    text = state.info.name,
                    style = AppTheme.typography.titleMedium,
                    color = AppTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 6
                )
                SpacerHeight(AppTheme.paddings.padding8)
            }
        } else {
            null
        }
    )
}