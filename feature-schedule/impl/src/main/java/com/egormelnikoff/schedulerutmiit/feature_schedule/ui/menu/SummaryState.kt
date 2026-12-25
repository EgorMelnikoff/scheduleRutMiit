package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

import com.egormelnikoff.schedulerutmiit.core.common.extension.toLocalTimeWithTimeZone
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getCurrentWeek
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getEventsForDate
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

internal val eveningTime: LocalTime = LocalTime.of(18, 0)

internal data class SummaryState(
    val scheduleName: String,
    val timetableName: String,
    val date: LocalDate,
    val events: Map<String, List<Event>> = mapOf(),
    val currentWeek: Int = -1
) {
    companion object {
        operator fun invoke(
            name: String,
            timetable: Timetable,
            periodicEvents: Map<Int, Map<DayOfWeek, List<Event>>>?,
            nonPeriodicEvents: Map<LocalDate, List<Event>>?
        ): SummaryState {
            val dateTime = LocalDateTime.now()
            var date = dateTime.toLocalDate()
            var events = timetable.getEventsForDate(
                date = date,
                periodicEvents = periodicEvents,
                nonPeriodicEvents = nonPeriodicEvents
            )
            var currentWeek = date.getCurrentWeek(
                startDate = timetable.startDate,
                recurrence = timetable.recurrence
            )

            val isFinishedEvents = events.isNotEmpty() && dateTime.toLocalTime().isAfter(
                events.values.flatten().last().endDatetime.toLocalTimeWithTimeZone()
            )

            val nextDay = events.isEmpty() && dateTime.toLocalTime().isAfter(eveningTime)

            if (isFinishedEvents || nextDay) {
                date = date.plusDays(1)
                events = timetable.getEventsForDate(
                    date = date,
                    periodicEvents = periodicEvents,
                    nonPeriodicEvents = nonPeriodicEvents
                )
                currentWeek = date.getCurrentWeek(
                    startDate = timetable.startDate,
                    recurrence = timetable.recurrence
                )
            }

            return SummaryState(
                scheduleName = name,
                timetableName = timetable.timetableType.typeName,
                date = date,
                currentWeek = currentWeek,
                events = events
            )
        }
    }
}