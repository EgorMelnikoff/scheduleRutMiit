package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.TimetableRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.WidgetDataUpdater
import javax.inject.Inject

internal class SetDefaultTimetableUseCase @Inject constructor(
    private val timetableRepos: TimetableRepos,
    private val eventRepos: EventRepos,
    private val widgetDataUpdater: WidgetDataUpdater,
) {
    suspend operator fun invoke(
        currentScheduleWithTimetables: ScheduleWithTimetables,
        timetableId: Long,
        timetableApiId: String,
        isSaved: Boolean
    ): ScheduleWithTimetables? {
        if (isSaved) {
            timetableRepos.setDefault(
                scheduleId = currentScheduleWithTimetables.schedule.id,
                timetableId = timetableId
            )
            widgetDataUpdater.updateAll()

            return null
        }

        val updatedSchedules =
            currentScheduleWithTimetables.timetablesWithEvents.map { schedule ->
                schedule.copy(
                    timetable = schedule.timetable.copy(
                        isDefault = schedule.timetable.timetableApiId == timetableApiId
                    ),
                    eventsExtraData = eventRepos.getExtraByScheduleId(schedule.timetable.id)
                )
            }

        return currentScheduleWithTimetables.copy(timetablesWithEvents = updatedSchedules)
    }
}