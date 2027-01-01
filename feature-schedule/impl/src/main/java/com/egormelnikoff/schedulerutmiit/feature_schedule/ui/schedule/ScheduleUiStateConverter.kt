package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule

import com.egormelnikoff.schedulerutmiit.core.common.extension.getFirstDayOfWeek
import com.egormelnikoff.schedulerutmiit.core.common.extension.toLocalTimeWithTimeZone
import com.egormelnikoff.schedulerutmiit.core.settings.api.model.EventExtraPolicy
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.state.CalendarData
import com.egormelnikoff.schedulerutmiit.core.ui.screen.error.toVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.findDefault
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.findEventExtra
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getPeriodicEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Recurrence
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.model.EventTimeGroupVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.model.TimetableVo
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import javax.inject.Inject

internal class ScheduleUiStateConverter @Inject constructor() {

    private data class ScheduleCacheKey(
        val scheduleWithTimetables: ScheduleWithTimetables?,
        val eventExtraPolicy: EventExtraPolicy,
        val today: LocalDate
    )

    private var scheduleCache: Pair<ScheduleCacheKey, TimetableVo>? = null

    fun toUiState(
        state: ScheduleState
    ): ScheduleUiState {
        val today = state.time.toLocalDate()

        return ScheduleUiState(
            mode = state.mode.toVo(),
            isSaved = state.isSaved,
            isRefreshing = state.isRefreshing,
            time = state.time,
            schedules = state.schedules,
            schedule = state.scheduleWithTimetables?.schedule,
            timetables = state.scheduleWithTimetables?.timetablesWithEvents?.map { it.timetable }
                .orEmpty(),
            timetableVo = state.scheduleWithTimetables.toScheduleVo(
                eventExtraPolicy = state.eventExtraPolicy,
                today = today
            ),
            eventView = state.eventView,
            scheduleView = state.scheduleView,
            eventsCountView = state.eventsCountView,
            scheduleSheet = state.scheduleSheet,
            importSheet = state.importSheet,
            returnScheduleSheet = state.returnScheduleSheet
        )
    }

    private fun ScheduleState.Mode.toVo(): ScheduleUiState.Mode {
        return when (this) {
            ScheduleState.Mode.Content -> ScheduleUiState.Mode.Content
            ScheduleState.Mode.Empty -> ScheduleUiState.Mode.Empty
            is ScheduleState.Mode.Error -> ScheduleUiState.Mode.Error(this.appError.toVo())
            ScheduleState.Mode.Loading -> ScheduleUiState.Mode.Loading
        }
    }

    private fun ScheduleWithTimetables?.toScheduleVo(
        eventExtraPolicy: EventExtraPolicy,
        today: LocalDate
    ): TimetableVo? {
        val scheduleWithEvents = this?.timetablesWithEvents?.findDefault() ?: return null

        val cacheKey = ScheduleCacheKey(this, eventExtraPolicy, today)
        scheduleCache?.takeIf { it.first == cacheKey }?.let { return it.second }

        return scheduleWithEvents.toVo(eventExtraPolicy, today).also { scheduleVo ->
            scheduleCache = cacheKey to scheduleVo
        }
    }

    private fun TimetableWithEvents.toVo(
        eventExtraPolicy: EventExtraPolicy,
        today: LocalDate
    ): TimetableVo {
        val visibleEvents = events.filter { !it.isHidden }

        val eventsByDate = visibleEvents
            .expandOccurrences(timetable)
            .sortedBy { it.startDatetime }
            .groupBy { it.startDatetime.toLocalDate() }
            .mapValues { (_, events) ->
                events.toTimeGroups(eventExtraPolicy, eventsExtraData)
            }
            .toMap()

        return TimetableVo(
            timetable = timetable,
            calendarData = CalendarData(
                startDate = timetable.startDate,
                endDate = timetable.endDate
            ),
            eventsByDate = eventsByDate,
            fullEventList = eventsByDate.filter { (date, _) -> !date.isBefore(today) },
            eventsCountByDate = eventsByDate.mapValues { (_, groups) -> groups.size }.toMap(),
            weekByFirstDayOfWeek = timetable.recurrence?.let { recurrence ->
                getWeekByFirstDayOfWeek(
                    startDate = timetable.startDate,
                    endDate = timetable.endDate,
                    recurrence = recurrence
                )
            }.orEmpty(),
            haveHiddenEvents = visibleEvents.size != events.size
        )
    }

    private fun List<Event>.expandOccurrences(timetable: Timetable): List<Event> {
        val recurrence = timetable.recurrence ?: return this

        val periodicEvents = getPeriodicEvents(recurrence.interval)

        val weeksCount = ChronoUnit.WEEKS.between(
            timetable.startDate.getFirstDayOfWeek(),
            timetable.endDate.getFirstDayOfWeek()
        ).toInt() + 1

        return buildList {
            var currentWeekStartDate = timetable.startDate

            for (week in 1..weeksCount) {
                val weekNumber = ((week + recurrence.firstWeekNumber) % recurrence.interval) + 1
                val weekMap = periodicEvents[weekNumber].orEmpty()

                weekMap.values.forEach { eventsInDay ->
                    eventsInDay.forEach { event ->
                        val dayShift = event.startDatetime.dayOfWeek.value
                            .minus(timetable.startDate.dayOfWeek.value)

                        val newDate = currentWeekStartDate
                            .plusDays(dayShift.toLong())

                        if (newDate >= timetable.startDate && newDate <= timetable.endDate) {
                            add(
                                event.copy(
                                    startDatetime = newDate.atTime(event.startDatetime.toLocalTime()),
                                    endDatetime = newDate.atTime(event.endDatetime.toLocalTime())
                                )
                            )
                        }
                    }
                }

                currentWeekStartDate = currentWeekStartDate.plusWeeks(1)
            }
        }
    }

    private fun List<Event>.toTimeGroups(
        eventExtraPolicy: EventExtraPolicy,
        eventsExtraData: List<EventExtraData>
    ): List<EventTimeGroupVo> {
        val extrasByEventId = eventsExtraData.groupBy { it.eventId }

        return sortedBy { it.startDatetime }
            .groupBy {
                it.startDatetime.toLocalTimeWithTimeZone() to it.endDatetime.toLocalTimeWithTimeZone()
            }
            .map { (time, events) ->
                EventTimeGroupVo(
                    timeSlotName = events.first().timeSlotName,
                    startTime = time.first,
                    endTime = time.second,
                    events = events.map { it.toVo(eventExtraPolicy, extrasByEventId) }
                )
            }
    }

    private fun Event.toVo(
        eventExtraPolicy: EventExtraPolicy,
        extrasByEventId: Map<Long, List<EventExtraData>>
    ): EventVo {
        val date = startDatetime.toLocalDate()
        val extra = extrasByEventId.findEventExtra(eventExtraPolicy, id, date)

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
            comment = extra?.comment
                ?.takeIf { it.isNotBlank() }
                ?.replace(Regex("\\s+"), " ")
                .orEmpty(),
            tag = extra?.tag ?: 0,
            dialogDate = if (eventExtraPolicy == EventExtraPolicy.BY_DATES) date else null
        )
    }

    private fun getWeekByFirstDayOfWeek(
        startDate: LocalDate,
        endDate: LocalDate,
        recurrence: Recurrence
    ): Map<LocalDate, Int> {
        val firstWeekStartDate = startDate.getFirstDayOfWeek()

        val weeksCount = ChronoUnit.WEEKS.between(
            firstWeekStartDate,
            endDate.getFirstDayOfWeek()
        ).toInt() + 1

        return (0 until weeksCount).associate { weekIndex ->
            firstWeekStartDate.plusWeeks(weekIndex.toLong()) to
                    ((weekIndex + 1 + recurrence.firstWeekNumber) % recurrence.interval) + 1
        }
    }
}
