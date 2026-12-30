package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction

@Composable
internal fun DeptDetailPeopleWidget(
    onAction: (DeptDetailAction) -> Unit
) {
    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large,
        content = {
            AppCell(
                start = {
                    Icon(
                        icon = AppTheme.icons.person,
                        iconSize = 20.dp,
                        iconColor = AppTheme.colors.onPrimaryContainer
                    )
                },
                center = {
                    TextBlock(
                        text = stringResource(R.string.depts_employees)
                    )
                },
                onClick = {
                    onAction(DeptDetailAction.OnPersonListClicked)
                }
            )
        }
    )
}