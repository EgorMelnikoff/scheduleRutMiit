package com.egormelnikoff.schedulerutmiit.feature_schedule.data.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.ScheduleLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import javax.inject.Inject

internal class ScheduleReposImpl @Inject constructor(
    private val scheduleLocal: ScheduleLocal
) : ScheduleRepos {
    override suspend fun saveAll(
        namedScheduleId: Long,
        scheduleWithEvents: List<ScheduleWithEvents>
    ) {
        scheduleLocal.saveAll(
            namedScheduleId = namedScheduleId,
            scheduleWithEvents = scheduleWithEvents
        )
    }

    override suspend fun save(
        namedScheduleId: Long,
        scheduleWithEvents: ScheduleWithEvents
    ): Long {
        return scheduleLocal.save(
            namedScheduleId = namedScheduleId,
            scheduleWithEvents = scheduleWithEvents
        )
    }

    override suspend fun getById(id: Long): Schedule {
        return scheduleLocal.getById(id)
    }

    override suspend fun deleteById(scheduleId: Long) {
        return scheduleLocal.deleteById(scheduleId)
    }

    override suspend fun updateEvents(
        scheduleId: Long,
        scheduleWithEvents: ScheduleWithEvents
    ) {
        scheduleLocal.updateEvents(scheduleId, scheduleWithEvents)
    }

    override suspend fun setDefault(namedScheduleId: Long, scheduleId: Long) {
        scheduleLocal.setDefault(
            namedScheduleId = namedScheduleId,
            scheduleId = scheduleId
        )
    }
}