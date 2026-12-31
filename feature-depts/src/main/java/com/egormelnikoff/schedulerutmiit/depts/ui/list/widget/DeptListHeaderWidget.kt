package com.egormelnikoff.schedulerutmiit.depts.ui.list.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListAction
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListUiState

@Composable
internal fun DeptListHeaderWidget(
    state: DeptListUiState,
    onAction: (DeptListAction) -> Unit
) {
    AppCenteredTopBar(
        navAction = {
            onAction(DeptListAction.OnBackCLicked)
        },
        rounded = true,
        titleText = stringResource(R.string.depts_structure),
        end = {
            AppIconButton(
                icon = AppTheme.icons.filter,
                size = AppIconButtonSize.SMALL,
                withBadge = state.isFilterApplied,
                onClick = {
                    onAction(DeptListAction.OnFilterClicked)
                }
            )

        }
    )
}