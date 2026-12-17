package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.ButtonType
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction

@Composable
internal fun PersonFooterWidget(
    profileUrl: String,
    isProf: Boolean,
    onAction: (PersonAction) -> Unit
) {
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier.padding(
            horizontal = AppTheme.paddings.padding16
        ),
        verticalArrangement = Arrangement.spacedBy(
            AppTheme.paddings.padding2
        )
    ) {
        if (isProf) {
            AppButton(
                modifier = Modifier.fillMaxWidth(),
                buttonType = ButtonType.FILLED,
                buttonTitle = "Расписание",
                onClick = {
                    onAction(PersonAction.OnScheduleClicked)
                }
            )
        }

        AppButton(
            modifier = Modifier.fillMaxWidth(),
            buttonTitle = "На сайт",
            buttonType = ButtonType.ELEVATED,
            onClick = {
                uriHandler.openUri(profileUrl)
            }
        )
    }
}