package com.egormelnikoff.schedulerutmiit.depts.ui.list.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppHeader
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Custom
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.check_box.AppCheckBox
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListAction
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DeptListFilterSheetWidget(
    sheet: DeptListUiState.FilterSheet,
    onAction: (DeptListAction) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    AppBottomSheet(
        modifier = Modifier.padding(horizontal = AppTheme.paddings.padding16),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.none),
        showHandle = false,
        sheetState = sheetState,
        onDismiss = {
            onAction(DeptListAction.OnFilterDismissed)
        }
    ) {
        AppHeader(
            title = stringResource(R.string.depts_filter),
            verticalAlignment = Alignment.Bottom,
            onDismiss = {
                onAction(DeptListAction.OnFilterDismissed)
            }
        )

        SpacerHeight(AppTheme.paddings.padding16)

        AppColumnIslands(
            items = sheet.options.map { option ->
                {
                    AppCell(
                        showChevron = false,
                        onClick = {
                            onAction(DeptListAction.OnFilterOptionClicked(option.groupName))
                        },
                        center = {
                            TextBlock(
                                text = option.groupName ?: stringResource(R.string.depts_all),
                                maxLines = 2,
                                typography = AppTheme.typography.titleMedium
                            )
                        },
                        end = {
                            Custom {
                                AppCheckBox(
                                    checked = option.isSelected
                                ) {
                                    onAction(DeptListAction.OnFilterOptionClicked(option.groupName))
                                }
                            }
                        }
                    )
                }
            }
        )

        SpacerHeight(AppTheme.paddings.padding12)

        AppButton(
            modifier = Modifier.fillMaxWidth(),
            buttonTitle = stringResource(R.string.depts_apply),
            onClick = {
                onAction(DeptListAction.OnFilterApplyClicked)
            }
        )
    }
}
