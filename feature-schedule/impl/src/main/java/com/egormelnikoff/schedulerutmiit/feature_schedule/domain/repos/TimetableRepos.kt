package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents

internal interface TimetableRepos {
    suspend fun saveAll(
        scheduleId: Long,
        timetableWithEvents: List<TimetableWithEvents>
    )

    suspend fun save(
        scheduleId: Long,
        timetableWithEvents: TimetableWithEvents
    ): Long

    suspend fun getById(id: Long): Timetable

    suspend fun deleteById(
        timetableId: Long
    )

    suspend fun updateEvents(
        timetableId: Long,
        timetableWithEvents: TimetableWithEvents
    )

    suspend fun setDefault(
        scheduleId: Long,
        timetableId: Long
    )
}