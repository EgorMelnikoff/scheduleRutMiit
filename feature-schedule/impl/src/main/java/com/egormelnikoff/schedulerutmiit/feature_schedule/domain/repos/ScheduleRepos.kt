package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import kotlinx.coroutines.flow.Flow

internal interface ScheduleRepos {
    val currentSchedule: Flow<ScheduleWithTimetables?>
    val isSaved: Boolean

    suspend fun openTemp(scheduleWithTimetables: ScheduleWithTimetables)
    suspend fun saveOpened()
    suspend fun openDefault()

    suspend fun get(
        scheduleId: Long = 0,
        name: String = "",
        apiId: Int = 0,
        type: ScheduleType = ScheduleType.GROUP,
    ): Pair<Boolean,ScheduleWithTimetables>

    suspend fun getById(
        scheduleId: Long
    ): ScheduleWithTimetables

    suspend fun getDefault(): Schedule?

    fun observeDefault(): Flow<ScheduleWithTimetables?>

    suspend fun getAndOpen(
        scheduleId: Long = 0,
        name: String = "",
        apiId: Int = 0,
        type: ScheduleType = ScheduleType.GROUP,
    )

    suspend fun save(scheduleWithTimetables: ScheduleWithTimetables): Pair<Long, Boolean>
    suspend fun delete(scheduleId: Long)
    fun observeAll(): Flow<List<Schedule>>
    suspend fun getAll(): List<Schedule>
    suspend fun setDefault(scheduleId: Long)
    suspend fun updateName(
        scheduleId: Long,
        newName: String
    )

    suspend fun updateLastTimeUpdate(scheduleId: Long)
}