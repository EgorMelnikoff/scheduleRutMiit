package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables

internal sealed interface ScheduleSource {
    data class ById(val id: Long) : ScheduleSource
    data object Default : ScheduleSource
    data class Temporary(
        val schedule: ScheduleWithTimetables
    ) : ScheduleSource
}