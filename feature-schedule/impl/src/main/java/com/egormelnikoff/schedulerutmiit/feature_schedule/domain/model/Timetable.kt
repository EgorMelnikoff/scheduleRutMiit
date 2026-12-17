package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model

import java.time.LocalDate

internal data class Timetable(
    val id: Long = 0,
    val scheduleId: Long,
    val timetableApiId: String,
    val timetableType: TimetableType,
    val downloadUrl: String?,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val recurrence: Recurrence?,
    val isDefault: Boolean,
) {
    fun getKey(): Int = "$startDate${timetableType.name}".hashCode()

}