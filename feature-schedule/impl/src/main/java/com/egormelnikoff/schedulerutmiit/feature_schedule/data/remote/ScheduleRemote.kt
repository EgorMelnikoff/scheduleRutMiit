package com.egormelnikoff.schedulerutmiit.feature_schedule.data.remote

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.remote.mapper.ScheduleMapperV2
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getShortName
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import kotlinx.coroutines.coroutineScope
import java.time.LocalDateTime
import javax.inject.Inject

internal class ScheduleRemote @Inject constructor(
    private val scheduleApi: ScheduleApi,
    private val scheduleMapperV2: ScheduleMapperV2
) {
    suspend fun getSchedule(
        savedId: Long,
        fetchSchedule: FetchSchedule
    ): ScheduleWithTimetables = coroutineScope {
        val scheduleDto = when (fetchSchedule.type) {
            ScheduleType.GROUP -> scheduleApi.getGroupSchedule(fetchSchedule.apiId)
            ScheduleType.PERSON -> scheduleApi.getPersonSchedule(fetchSchedule.apiId)
            else -> emptyList()
        }

        val schedules = scheduleMapperV2.map(
            scheduleId = savedId,
            type = fetchSchedule.type,
            apiId = fetchSchedule.apiId,
            dto = scheduleDto
        )

        val schedule = Schedule(
            id = savedId,
            fullName = fetchSchedule.name,
            shortName = fetchSchedule.name.getShortName(fetchSchedule.type),
            apiId = fetchSchedule.apiId.toString(),
            type = fetchSchedule.type,
            isDefault = false,
            lastTimeUpdate = LocalDateTime.now()
        )

        ScheduleWithTimetables(
            schedule = schedule,
            timetablesWithEvents = schedules
        )
    }
}