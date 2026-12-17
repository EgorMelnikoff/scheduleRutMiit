package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event

import androidx.annotation.StringRes
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthYearFormatter
import com.egormelnikoff.schedulerutmiit.core.common.extension.toLocalTimeWithTimeZone
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale
import javax.inject.Inject

internal class EventConverter @Inject constructor() {
    fun toUiState(state: EventState): EventUiState {
        return EventUiState(
            mode = state.mode.toVo(),
            event = state.event?.toVo(
                eventExtraData = state.eventExtraData,
                date = state.date
            ),
            timetable = state.timetable,
            dayText = if (state.event != null && state.timetable != null) {
                toDayText(
                    state.event,
                    state.timetable.timetableType
                )
            } else {
                null
            },
            timeText = state.event?.let {
                toTimeText(it)
            },
            shareText = state.event?.let {
                toShareText(it)
            },
            showDeleteDialog = state.showDeleteDialog,
            showHideDialog = state.showHideDialog,
            showActionsDialog = state.showActionsDialog
        )
    }

    private fun EventState.Mode.toVo(): EventUiState.Mode {
        return when (this) {
            EventState.Mode.Content -> EventUiState.Mode.Content
            EventState.Mode.Loading -> EventUiState.Mode.Loading
        }
    }

    private fun Event.toVo(
        eventExtraData: EventExtraData?,
        date: LocalDate?
    ): EventVo {
        return EventVo(
            id = id,
            timetableId = timetableId,
            isHiddenEvent = isHidden,
            isCustomEvent = isCustomEvent,
            startDatetime = startDatetime,
            endDatetime = endDatetime,
            interval = interval,
            periodNumber = periodNumber,
            name = name,
            typeName = typeName,
            timeSlotName = timeSlotName,
            lecturers = lecturers,
            rooms = rooms,
            groups = groups,
            comment = eventExtraData?.comment ?: "",
            tag = eventExtraData?.tag ?: 0,
            dialogDate = date
        )
    }

    private fun toDayText(
        event: Event,
        timetableType: TimetableType
    ): UiText {
        if (!timetableType.isPeriodic()) {
            return UiText.Simple(event.startDatetime.toLocalDate().format(dayMonthYearFormatter))
        }

        val dayName = event.startDatetime.dayOfWeek
            .getDisplayName(TextStyle.FULL, Locale.getDefault())
            .replaceFirstChar { it.uppercase() }

        return if (event.interval == 1) {
            UiText.Simple(dayName)
        } else {
            UiText.Resource(
                R.string.schedule_day_with_week,
                listOf(dayName, event.periodNumber ?: 0)
            )
        }
    }

    private fun toTimeText(event: Event): String {
        return "${event.startDatetime.toLocalTimeWithTimeZone()} - ${event.endDatetime.toLocalTimeWithTimeZone()}"
    }

    private fun toShareText(event: Event): UiText {
        val lines = buildList {
            add(labelLine(R.string.schedule_class, event.name))
            event.typeName?.let {
                add(labelLine(R.string.schedule_class_type, it))
            }
            add(
                labelLine(
                    R.string.schedule_time,
                    buildString {
                        append(toTimeText(event))
                        event.timeSlotName?.let { append(" ($it)") }
                    }
                )
            )
            if (!event.rooms.isNullOrEmpty()) {
                add(labelLine(R.string.schedule_place, event.rooms.joinToString { it.name }))
            }
            if (!event.lecturers.isNullOrEmpty()) {
                add(
                    labelLine(
                        R.string.schedule_lecturers,
                        event.lecturers.joinToString { it.shortFio })
                )
            }
            if (!event.groups.isNullOrEmpty()) {
                add(labelLine(R.string.schedule_groups, event.groups.joinToString { it.name }))
            }
        }

        return UiText.Multi(
            buildList {
                lines.forEachIndexed { index, line ->
                    if (index > 0) add(UiText.Simple("\n"))
                    add(line)
                }
            }
        )
    }

    private fun labelLine(@StringRes labelRes: Int, value: String): UiText {
        return UiText.Multi(
            listOf(
                UiText.Resource(labelRes),
                UiText.Simple(": $value")
            )
        )
    }
}
