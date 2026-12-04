package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.EventExtraLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.ScheduleDataSource
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.NamedScheduleWithSchedules
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.WidgetDataUpdater
import javax.inject.Inject

internal class SetDefaultScheduleUseCase @Inject constructor(
    private val scheduleDataSource: ScheduleDataSource,
    private val eventRepos: EventRepos,
    private val widgetDataUpdater: WidgetDataUpdater,
) {
    suspend operator fun invoke(
        currentNamedScheduleWithSchedules: NamedScheduleWithSchedules,
        scheduleId: Long,
        timetableId: String,
        isSaved: Boolean
    ): NamedScheduleWithSchedules? {
        if (isSaved) {
            scheduleDataSource.setDefault(
                namedScheduleId = currentNamedScheduleWithSchedules.namedSchedule.id,
                scheduleId = scheduleId
            )
            widgetDataUpdater.updateAll()

            return null
        }

        val updatedSchedules =
            currentNamedScheduleWithSchedules.schedulesWithEvents.map { schedule ->
                schedule.copy(
                    schedule = schedule.schedule.copy(
                        isDefault = schedule.schedule.timetableId == timetableId
                    ),
                    eventsExtraData = eventRepos.getExtraByScheduleId(schedule.schedule.id)
                )
            }

        return currentNamedScheduleWithSchedules.copy(schedulesWithEvents = updatedSchedules)
    }
}