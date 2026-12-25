package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.observer

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.findDefault
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getPeriodicEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.SummaryState
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class ObserveSummaryUseCase @Inject constructor(
    private val scheduleRepos: ScheduleRepos
) {
    operator fun invoke() = scheduleRepos.observeDefault().map { schedule ->
        val timetableWithEvents = schedule
            ?.timetablesWithEvents
            ?.findDefault()
            ?: return@map null

        val timetable = timetableWithEvents.timetable
        val visibleEvents = timetableWithEvents.events.filter { !it.isHidden }

        val periodicEvents = timetable.recurrence?.let { recurrence ->
            visibleEvents.getPeriodicEvents(recurrence.interval)
        }

        val nonPeriodicEvents = if (periodicEvents == null) {
            visibleEvents.groupBy { it.startDatetime.toLocalDate() }
        } else {
            null
        }

        SummaryState(
            name = schedule.schedule.shortName,
            timetable = timetable,
            periodicEvents = periodicEvents,
            nonPeriodicEvents = nonPeriodicEvents
        )
    }
}
