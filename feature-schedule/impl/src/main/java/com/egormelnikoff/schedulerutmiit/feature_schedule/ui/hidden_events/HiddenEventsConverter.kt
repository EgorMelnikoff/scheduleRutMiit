package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events

import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthYearFormatter
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.hourMinuteFormatter
import com.egormelnikoff.schedulerutmiit.core.common.extension.toLocalTimeWithTimeZone
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.model.HiddenEventVo
import java.time.format.TextStyle
import java.util.Locale
import javax.inject.Inject

internal class HiddenEventsConverter @Inject constructor() {

    fun toUiState(state: HiddenEventsState): HiddenEventsUiState {
        return HiddenEventsUiState(
            items = state.items.map {
                it.toVo()
            }
        )
    }

    private fun Event.toVo(): HiddenEventVo {
        val startTime = startDatetime
            .toLocalTimeWithTimeZone()
            .format(hourMinuteFormatter)


        val endTime = endDatetime
            .toLocalTimeWithTimeZone()
            .format(hourMinuteFormatter)


        val day = if (interval != null) {
            startDatetime.dayOfWeek.getDisplayName(
                TextStyle.FULL,
                Locale.getDefault()
            ).replaceFirstChar { c -> c.uppercase() }
        } else {
            startDatetime.format(dayMonthYearFormatter)
        }

        return HiddenEventVo(
            eventId = id,
            name = name,
            description = if (typeName != null) {
                "$typeName ($day, $startTime - $endTime)"
            } else {
                "$day, $startTime - $endTime"
            }
        )
    }
}