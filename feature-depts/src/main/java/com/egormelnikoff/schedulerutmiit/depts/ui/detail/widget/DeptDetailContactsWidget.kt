package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppHeader
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.ContactsVo

@Composable
internal fun DeptDetailContactsWidget(
    contacts: ContactsVo,
    onAction: (DeptDetailAction) -> Unit
) {
    val haptic = LocalHapticFeedback.current

    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large,
        content = {
            val phone = contacts.phones.firstOrNull()
            val email = contacts.emails.firstOrNull()
            Column {
                AppHeader(
                    modifier = Modifier.padding(
                        top = AppTheme.paddings.padding16,
                        start = AppTheme.paddings.padding12,
                        end = AppTheme.paddings.padding8,
                        bottom = AppTheme.paddings.padding4
                    ),
                    end = {
                        if (contacts.phones.size > 1 || contacts.emails.size > 1) {
                            Text(
                                modifier = Modifier
                                    .clip(AppTheme.shapes.small)
                                    .clickable(
                                        onClick = {
                                            onAction(DeptDetailAction.OnContactsClicked)
                                        }
                                    )
                                    .padding(
                                        horizontal = AppTheme.paddings.padding8,
                                        vertical = AppTheme.paddings.padding4
                                    ),
                                text = stringResource(R.string.depts_all),
                                style = AppTheme.typography.titleMedium,
                                color = AppTheme.colors.primary
                            )
                        }
                    },
                    title = stringResource(R.string.depts_contacts)
                )

                phone?.let {
                    DeptContactCell(
                        description = stringResource(R.string.depts_phone),
                        title = phone.phoneDisplay,
                        onCopy = {
                            haptic.performHapticFeedback(HapticFeedbackType.ContextClick)
                            onAction(DeptDetailAction.OnCopyClicked(phone.phone))
                        }
                    )
                }

                email?.let {
                    DeptContactCell(
                        description = stringResource(R.string.depts_email),
                        title = email,
                        onCopy = {
                            haptic.performHapticFeedback(HapticFeedbackType.ContextClick)
                            onAction(DeptDetailAction.OnCopyClicked(email))
                        }
                    )
                }


                SpacerHeight(AppTheme.paddings.padding12)

                Row(
                    modifier = Modifier.padding(
                        horizontal = AppTheme.paddings.padding12
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
                ) {
                    AppButton(
                        modifier = Modifier.height(40.dp).weight(1f),
                        titleStyle = AppTheme.typography.titleSmall,
                        shape = AppTheme.shapes.medium,
                        buttonTitle = if (email == null && phone != null) {
                            stringResource(R.string.depts_call)
                        } else {
                            stringResource(R.string.depts_write_email)
                        }
                    ) {
                        if (email == null && phone != null) {
                            onAction(
                                DeptDetailAction.OnPhoneClicked(
                                    phone = phone.phone,
                                )
                            )
                        } else if (email != null) {
                            onAction(
                                DeptDetailAction.OnEmailClicked(
                                    email = email,
                                    subject = ""
                                )
                            )
                        }

                    }

                    if (phone != null && email != null) {
                        CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 0.dp) {
                            AppIconButton(
                                modifier = Modifier.height(40.dp),
                                icon = AppTheme.icons.phone,
                                shape = AppTheme.shapes.medium,
                                style = AppIconButtonStyle.PRIMARY,
                                onClick = {
                                    onAction(
                                        DeptDetailAction.OnPhoneClicked(
                                            phone = phone.phone,
                                        )
                                    )
                                }
                            )
                        }
                    }
                }
                SpacerHeight(AppTheme.paddings.padding12)
            }
        }
    )
}