package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthNameFormatter
import com.egormelnikoff.schedulerutmiit.core.ui.components.alert_dialog.AppAlertDialog
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable

@Composable
internal fun ModalDialogScheduleHeader(
    schedule: Schedule,
    timetable: Timetable?,
    isSavedSchedule: Boolean,

    onOpenRenameDialog: () -> Unit,
    onDeleteSchedule: () -> Unit,
    onDismiss: () -> Unit
) {
    val locale = LocalLocale.current.platformLocale
    var showDeleteDialog by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.padding(horizontal = AppTheme.paddings.padding16),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
        ) {
            Text(
                text = schedule.shortName,
                style = AppTheme.typography.titleLarge,
                color = AppTheme.colors.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )

            when {
                isSavedSchedule && schedule.type != ScheduleType.MY -> {
                    Text(
                        text = "${stringResource(R.string.schedule_current_on)} " +
                                "${
                                    schedule.lastTimeUpdate.format(
                                        dayMonthNameFormatter.withLocale(locale)
                                    )
                                }",
                        style = AppTheme.typography.bodyMedium,
                        color = AppTheme.colors.onPrimaryContainer,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }

                isSavedSchedule && timetable != null -> {
                    Text(
                        text = timetable.timetableType.typeName,
                        style = AppTheme.typography.bodyMedium,
                        color = AppTheme.colors.onPrimaryContainer,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2
                    )
                }
            }
        }
        if (isSavedSchedule) {
            AppIconButton(
                icon =  AppTheme.icons.edit,
                size = AppIconButtonSize.LARGE,
                style = AppIconButtonStyle.SECONDARY_CONTAINER,
                onClick = {
                    onDismiss()
                    onOpenRenameDialog()
                }
            )
        }
        if (isSavedSchedule) {
            AppIconButton(
                icon =  AppTheme.icons.delete,
                size = AppIconButtonSize.LARGE,
                style = AppIconButtonStyle.ERROR,
                onClick = {
                    showDeleteDialog = true
                }
            )
        }
    }

    if (showDeleteDialog) {
        AppAlertDialog(
            dialogTitle = stringResource(R.string.schedule_delete_schedule_alert),
            dialogText = stringResource(R.string.schedule_delete_schedule_message),
            onDismissRequest = {
                showDeleteDialog = false
            },
            onConfirmation = {
                onDismiss()
                onDeleteSchedule()
            }
        )
    }
}
