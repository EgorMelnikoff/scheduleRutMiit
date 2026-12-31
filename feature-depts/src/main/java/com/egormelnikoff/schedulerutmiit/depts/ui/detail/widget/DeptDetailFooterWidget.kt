package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.ButtonType
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction
@Composable
internal fun DeptDetailFooterWidget(
    onAction: (DeptDetailAction) -> Unit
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
            buttonType = ButtonType.PRIMARY_CONTAINER,
            buttonTitle = stringResource(R.string.depts_more),
            onClick = {
                onAction(DeptDetailAction.OnMoreClicked)
            }
        )
    }
}