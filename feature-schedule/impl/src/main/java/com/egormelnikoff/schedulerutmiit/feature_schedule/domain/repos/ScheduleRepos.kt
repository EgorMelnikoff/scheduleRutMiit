package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithEvents

internal interface ScheduleRepos {
    suspend fun saveAll(
        namedScheduleId: Long,
        scheduleWithEvents: List<ScheduleWithEvents>
    )

    suspend fun save(
        namedScheduleId: Long,
        scheduleWithEvents: ScheduleWithEvents
    ): Long

    suspend fun getById(id: Long): Schedule

    suspend fun deleteById(
        scheduleId: Long
    )

    suspend fun updateEvents(
        scheduleId: Long,
        scheduleWithEvents: ScheduleWithEvents
    )

    suspend fun setDefault(
        namedScheduleId: Long,
        scheduleId: Long
    )
}