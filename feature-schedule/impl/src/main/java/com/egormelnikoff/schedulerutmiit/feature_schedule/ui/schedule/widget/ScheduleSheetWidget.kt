package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthYearFormatter
import com.egormelnikoff.schedulerutmiit.core.common.extension.getStartMs
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Custom
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppAssistChip
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.ModalDialogScheduleHeader
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.ScheduleAction
import java.time.LocalDate
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ScheduleSheetWidget(
    schedule: Schedule,
    currentTimetable: Timetable? = null,
    timetables: List<Timetable>,
    today: LocalDate,

    isSavedSchedule: Boolean,
    haveHiddenEvents: Boolean = false,
    haveNotEmptyTimetables: Boolean = false,

    onAction: (ScheduleAction) -> Unit
) {
    val uriHandler = LocalUriHandler.current

    AppBottomSheet(
        showHandle = false,
        contentPadding = PaddingValues(
            top = AppTheme.paddings.padding8,
            bottom = AppTheme.paddings.padding12
        ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding16),
        onDismiss = {
            onAction(ScheduleAction.OnDismissScheduleSheet)
        }
    ) {
        ModalDialogScheduleHeader(
            schedule = schedule,
            isSavedSchedule = isSavedSchedule,
            timetable = currentTimetable,
            onDeleteSchedule = {
                onAction(
                    ScheduleAction.OnDeleteSchedule
                )
            },
            onOpenRenameDialog = {
                onAction(
                    ScheduleAction.OnOpenDialog(
                        Route.Dialog.RenameSchedule(
                            schedule.id
                        )
                    )
                )
            },
            onDismiss = {
                onAction(ScheduleAction.OnDismissScheduleSheet)
            }
        )

        currentTimetable?.let { schedule ->
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(
                        horizontal = AppTheme.paddings.padding16
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
            ) {
                AnimatedVisibility(
                    visible = schedule.downloadUrl != null,
                ) {
                    AppAssistChip(
                        imageVector = AppTheme.icons.download,
                        style = AppChipStyle.TRANSPARENT,
                        hasBorder = true,
                        title = stringResource(R.string.schedule_download_pdf),
                        onClick = {
                            schedule.downloadUrl?.let { url ->
                                uriHandler.openUri(url)
                            }
                        }
                    )
                }
                AnimatedVisibility(
                    visible = isSavedSchedule && haveNotEmptyTimetables
                ) {
                    AppAssistChip(
                        imageVector = AppTheme.icons.add,
                        style = AppChipStyle.TRANSPARENT,
                        hasBorder = true,
                        title = stringResource(R.string.schedule_add_class),
                        onClick = {
                            onAction(ScheduleAction.OnDismissScheduleSheet)
                            onAction(
                                ScheduleAction.OnOpenDialog(
                                    Route.Dialog.EditEvent(
                                        eventId = null,
                                        timetableId = schedule.id
                                    )
                                )
                            )
                        }
                    )
                }
                AnimatedVisibility(
                    visible = haveHiddenEvents
                ) {
                    AppAssistChip(
                        imageVector = AppTheme.icons.visibilityOff,
                        style = AppChipStyle.TRANSPARENT,
                        hasBorder = true,
                        title = stringResource(R.string.schedule_hidden_events),
                        onClick = {
                            onAction(ScheduleAction.OnDismissScheduleSheet)
                            onAction(
                                ScheduleAction.OnOpenDialog(
                                    Route.Dialog.HiddenEventsList(schedule.id)
                                )
                            )
                        }
                    )
                }
            }
        }

        if (schedule.type != ScheduleType.MY) {
            AppColumnIslands(
                modifier = Modifier.padding(horizontal = AppTheme.paddings.padding16),
                items = timetables.map { schedule ->
                    {
                        AppCell(
                            contentPadding = PaddingValues(
                                vertical = AppTheme.paddings.padding8,
                                horizontal = AppTheme.paddings.padding12
                            ),
                            start = {
                                Custom {
                                    if (timetables.size > 1) {
                                        RadioButton(
                                            selected = (schedule.id == currentTimetable?.id && isSavedSchedule)
                                                    || schedule.isDefault,
                                            onClick = {
                                                onAction(
                                                    ScheduleAction.OnSetDefaultTimetable(
                                                        timetableId = schedule.id,
                                                        timetableApiId = schedule.timetableApiId
                                                    )
                                                )
                                            }
                                        )
                                    }
                                }
                            },
                            center = {
                                CenterContent(
                                    title = {
                                        TextBlock(
                                            text = schedule.timetableType.typeName,
                                        )
                                    },
                                    subtitle = {
                                        TextBlock(
                                            text = "${
                                                schedule.startDate.format(
                                                    dayMonthYearFormatter
                                                )
                                            } - " +
                                                    "${schedule.endDate.format(dayMonthYearFormatter)}",
                                            typography = AppTheme.typography.bodyMedium,
                                            color = AppTheme.colors.onPrimaryContainer,
                                        )
                                    },
                                )
                            },
                            onClick = {
                                if (timetables.size > 1) {
                                    onAction(
                                        ScheduleAction.OnSetDefaultTimetable(
                                            timetableId = schedule.id,
                                            timetableApiId = schedule.timetableApiId
                                        )
                                    )
                                }
                            },
                            end = {
                                Custom {
                                    val progress = remember(schedule, today) {
                                        calculateProgress(
                                            startDate = schedule.startDate,
                                            endDate = schedule.endDate,
                                            currentDate = today
                                        )
                                    }

                                    CircularProgressIndicator(
                                        modifier = Modifier.size(24.dp),
                                        progress = { progress },
                                        color = AppTheme.colors.primary,
                                        trackColor = AppTheme.colors.primaryContainer,
                                        strokeWidth = 3.dp
                                    )
                                }
                            },
                            showChevron = false,
                        )
                    }
                }
            )
        }
    }
}


fun calculateProgress(
    startDate: LocalDate,
    endDate: LocalDate,
    currentDate: LocalDate = LocalDate.now()
): Float {
    val zone = ZoneId.systemDefault()

    val startMs = startDate.getStartMs(zone)
    val endMs = endDate.getStartMs(zone)
    val currentMs = currentDate.getStartMs(zone)

    if (currentMs <= startMs) return 0.0f
    if (currentMs >= endMs) return 1.0f

    val totalDuration = endMs - startMs
    val elapsedDuration = currentMs - startMs

    return elapsedDuration.toFloat() / totalDuration.toFloat()
}
