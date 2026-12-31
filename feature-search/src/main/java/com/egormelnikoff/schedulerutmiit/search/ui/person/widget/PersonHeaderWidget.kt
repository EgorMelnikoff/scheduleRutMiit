package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonUiState

@Composable
internal fun PersonHeaderWidget(
    state: PersonUiState,
    onAction: (PersonAction) -> Unit
) {
    AppCenteredTopBar(
        titleText = if(state.isProf) {
            stringResource(R.string.search_person)

        } else {
            stringResource(R.string.search_employee)
        },
        rounded = true,
        navAction = {
            onAction(PersonAction.OnBack)
        },
        end = {
            AppIconButton(
                icon = AppTheme.icons.openInNew,
                size = AppIconButtonSize.SMALL,
                onClick = {
                    onAction(
                        PersonAction.OnUrlClicked(state.url)
                    )
                }
            )
        }
    )
}