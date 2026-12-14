package com.egormelnikoff.schedulerutmiit.feature_schedule.data.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.TimetableLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.TimetableRepos
import javax.inject.Inject

internal class TimetableReposImpl @Inject constructor(
    private val timetableLocal: TimetableLocal
) : TimetableRepos {
    override suspend fun saveAll(
        scheduleId: Long,
        timetableWithEvents: List<TimetableWithEvents>
    ) {
        timetableLocal.saveAll(
            scheduleId = scheduleId,
            timetableWithEvents = timetableWithEvents
        )
    }

    override suspend fun save(
        scheduleId: Long,
        timetableWithEvents: TimetableWithEvents
    ): Long {
        return timetableLocal.save(
            scheduleId = scheduleId,
            timetableWithEvents = timetableWithEvents
        )
    }

    override suspend fun getById(id: Long): Timetable {
        return timetableLocal.getById(id)
    }

    override suspend fun deleteById(timetableId: Long) {
        return timetableLocal.deleteById(timetableId)
    }

    override suspend fun updateEvents(
        timetableId: Long,
        timetableWithEvents: TimetableWithEvents
    ) {
        timetableLocal.updateEvents(timetableId, timetableWithEvents)
    }

    override suspend fun setDefault(scheduleId: Long, timetableId: Long) {
        timetableLocal.setDefault(
            scheduleId = scheduleId,
            timetableId = timetableId
        )
    }
}