package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppHeader
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.ContactsVo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DeptDetailContactsSheet(
    contacts: ContactsVo,
    onAction: (DeptDetailAction) -> Unit
) {
    AppBottomSheet(
        modifier = Modifier,
        showHandle = false,
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.none),
        onDismiss = {
            onAction(DeptDetailAction.OnSheetDismiss)
        }
    ) {
        Box(
            modifier = Modifier.padding(
                horizontal = AppTheme.paddings.padding16
            )
        ) {
            AppHeader(
                title = stringResource(R.string.depts_contacts),
                onDismiss = {
                    onAction(DeptDetailAction.OnSheetDismiss)
                }
            )
        }

        Column(
            modifier = Modifier.padding(
                horizontal = AppTheme.paddings.padding4
            )
        ) {
            SpacerHeight(AppTheme.paddings.padding16)
            contacts.phones.forEach { phone ->
                DeptContactCell(
                    description = stringResource(R.string.depts_phone),
                    title = phone.phoneDisplay,
                    onCopy = {
                        onAction(DeptDetailAction.OnCopyClicked(phone.phone))
                    }
                )
            }

            contacts.emails.forEach { email ->
                DeptContactCell(
                    description = stringResource(R.string.depts_email),
                    title = email,
                    onCopy = {
                        onAction(DeptDetailAction.OnCopyClicked(email))
                    }
                )
            }
        }
    }
}