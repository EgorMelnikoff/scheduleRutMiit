package com.egormelnikoff.schedulerutmiit.feature_schedule.data.remote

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
        name: String,
        apiId: Int,
        type: ScheduleType
    ): ScheduleWithTimetables = coroutineScope {
        val scheduleDto = when (type) {
            ScheduleType.GROUP -> scheduleApi.getGroupSchedule(apiId)
            ScheduleType.PERSON -> scheduleApi.getPersonSchedule(apiId)
            else -> emptyList()
        }

        val schedules = scheduleMapperV2.map(
            scheduleId = savedId,
            scheduleType = type,
            apiId = apiId,
            dto = scheduleDto
        )

        val schedule = Schedule(
            id = savedId,
            fullName = name,
            shortName = name.getShortName(type),
            apiId = apiId.toString(),
            type = type,
            isDefault = false,
            lastTimeUpdate = LocalDateTime.now()
        )

        ScheduleWithTimetables(
            schedule = schedule,
            timetablesWithEvents = schedules
        )
    }
}