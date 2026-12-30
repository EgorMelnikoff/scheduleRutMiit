package com.egormelnikoff.schedulerutmiit.search.ui.person_list.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Custom
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.check_box.AppCheckBox
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.PersonListAction
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.PersonListUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PersonListSheetWidget(
    state: PersonListUiState,
    onAction: (PersonListAction) -> Unit
) {
    AppBottomSheet(
        showHandle = false,
        contentPadding = PaddingValues(
            horizontal = AppTheme.paddings.padding16
        ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.none),
        onDismiss = {
            onAction(PersonListAction.OnFilterSheetDismiss)
        }
    ) {
        SpacerHeight(AppTheme.paddings.padding12)

        AppCell(
            contentPadding = PaddingValues(
                horizontal = AppTheme.paddings.none,
                vertical = AppTheme.paddings.padding12
            ),
            center = {
                TextBlock(
                    text = stringResource(R.string.search_only_lecturers),
                )
            },
            end = {
                Custom {
                    AppCheckBox(
                        checked = state.profOnly,
                        onCheckedChange = { visible ->
                            onAction(
                                PersonListAction.OnProfOnlyChanged(visible)
                            )
                        }
                    )
                }
            }
        )

        SpacerHeight(AppTheme.paddings.padding12)

        AppButton(
            modifier = Modifier.fillMaxWidth(),
            buttonTitle = stringResource(R.string.search_ready),
            onClick = {
                onAction(PersonListAction.OnFilterSheetDismiss)
            }
        )

    }
}