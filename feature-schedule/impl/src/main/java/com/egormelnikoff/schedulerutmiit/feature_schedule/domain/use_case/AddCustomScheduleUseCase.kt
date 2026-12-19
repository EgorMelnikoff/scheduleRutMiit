package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.core.common.extension.emptyDateTime
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Recurrence
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import java.time.LocalDate
import javax.inject.Inject

internal class AddCustomScheduleUseCase @Inject constructor(
    private val scheduleRepos: ScheduleRepos,
) {
    suspend operator fun invoke(
        name: String,
        startDate: LocalDate,
        endDate: LocalDate,
        timetableType: TimetableType
    ): Pair<Long, Boolean> {
        return scheduleRepos.save(
            scheduleWithTimetables = ScheduleWithTimetables(
                schedule = Schedule(
                    id = 0,
                    fullName = name,
                    shortName = name,
                    apiId = null,
                    type = ScheduleType.MY,
                    isDefault = false,
                    lastTimeUpdate = emptyDateTime()
                ),
                timetablesWithEvents = listOf(
                    TimetableWithEvents(
                        timetable = Timetable(
                            id = 0,
                            isDefault = true,
                            scheduleId = 0,
                            timetableApiId = "${startDate}${timetableType.id}",
                            timetableType = timetableType,
                            downloadUrl = null,
                            startDate = startDate,
                            endDate = endDate,
                            recurrence = if (timetableType.isPeriodic()) {
                                Recurrence(
                                    interval = 2,
                                    firstWeekNumber = 1
                                )
                            } else null
                        ),
                        events = listOf(),
                        eventsExtraData = listOf()
                    )
                )
            )
        )
    }
}