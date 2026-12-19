package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.ButtonType
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction

@Composable
internal fun PersonFooterWidget(
    onAction: (PersonAction) -> Unit
) {
    Column(
        modifier = Modifier.padding(
            horizontal = AppTheme.paddings.padding16
        ),
        verticalArrangement = Arrangement.spacedBy(
            AppTheme.paddings.padding2
        )
    ) {
        AppButton(
            modifier = Modifier.fillMaxWidth(),
            buttonType = ButtonType.FILLED,
            buttonTitle = stringResource(R.string.search_schedule),
            onClick = {
                onAction(PersonAction.OnScheduleClicked)
            }
        )
    }
}