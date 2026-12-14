package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model

internal data class ScheduleWithTimetables(
    val schedule: Schedule,
    val timetablesWithEvents: List<TimetableWithEvents>
)