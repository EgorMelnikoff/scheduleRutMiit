package com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension

import com.egormelnikoff.schedulerutmiit.core.settings.api.model.EventExtraPolicy
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import java.time.DayOfWeek
import java.time.LocalDate

internal fun List<Event>.getGroupedEvents(): Map<String, List<Event>> {
    if (this.isEmpty()) return mapOf()
    return this
        .sortedBy { event ->
            event.startDatetime.toLocalTime()
        }.groupBy { event ->
            (event.startDatetime.toLocalTime() to event.endDatetime.toLocalTime()).toString()
        }
}

internal fun List<Event>.getPeriodicEvents(
    interval: Int
): Map<Int, Map<DayOfWeek, List<Event>>> {
    return buildMap {
        for (week in 1..interval) {
            val eventsForWeek = this@getPeriodicEvents.filter { event ->
                event.interval ?: return@filter false
                (event.interval == 1 || event.periodNumber == week)
            }
            if (eventsForWeek.isNotEmpty()) {
                this[week] = eventsForWeek.groupBy { it.startDatetime.dayOfWeek }
            } else {
                this[week] = emptyMap()
            }
        }
    }
}

internal fun Map<Long, List<EventExtraData>>.findEventExtra(
    eventExtraPolicy: EventExtraPolicy,
    eventId: Long,
    date: LocalDate
): EventExtraData? {
    return if (eventExtraPolicy == EventExtraPolicy.BY_DATES) {
        this[eventId]?.find { it.date == date }
    } else {
        this[eventId]?.first()
    }
}