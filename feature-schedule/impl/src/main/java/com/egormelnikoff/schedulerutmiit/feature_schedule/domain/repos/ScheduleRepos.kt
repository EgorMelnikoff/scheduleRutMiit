package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

internal interface ScheduleRepos {
    val currentSchedule: Flow<ScheduleWithTimetables?>
    val isSaved: Boolean

    suspend fun openTemp(scheduleWithTimetables: ScheduleWithTimetables)
    suspend fun saveOpened()
    suspend fun openDefault()

    suspend fun get(
        scheduleId: Long = 0,
        fetchSchedule: FetchSchedule
    ): Pair<Boolean,ScheduleWithTimetables>

    suspend fun getById(
        scheduleId: Long
    ): ScheduleWithTimetables

    suspend fun getDefault(): Schedule?

    fun observeDefault(): Flow<ScheduleWithTimetables?>

    suspend fun getAndOpen(
        scheduleId: Long = 0,
        fetchSchedule: FetchSchedule? = null
    )

    suspend fun save(scheduleWithTimetables: ScheduleWithTimetables): Pair<Long, Boolean>
    suspend fun delete(scheduleId: Long)
    fun observeAll(): Flow<List<Schedule>>
    fun observeAlWithTimetables(): Flow<List<ScheduleWithTimetables>>
    suspend fun getAll(): List<Schedule>
    suspend fun setDefault(scheduleId: Long)
    suspend fun updateName(
        scheduleId: Long,
        newName: String,
        newShortName: String
    )

    suspend fun updateDates(
        scheduleId: Long,
        startDate: LocalDate,
        endDate: LocalDate
    )

    suspend fun updateLastTimeUpdate(scheduleId: Long)
}