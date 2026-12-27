package com.egormelnikoff.schedulerutmiit.feature_schedule.data.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.ScheduleLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.TimetableLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.remote.ScheduleRemote
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleSource
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class ScheduleReposImpl @Inject constructor(
    private val scheduleLocal: ScheduleLocal,
    private val timetableLocal: TimetableLocal,
    private val scheduleRemote: ScheduleRemote
) : ScheduleRepos {
    private val source = MutableStateFlow<ScheduleSource>(ScheduleSource.Default)

    @OptIn(ExperimentalCoroutinesApi::class)
    override val currentSchedule: Flow<ScheduleWithTimetables?> =
        source.flatMapLatest { source ->
            when (source) {
                is ScheduleSource.ById -> scheduleLocal.observeById(source.id)

                is ScheduleSource.Default -> scheduleLocal.observeDefault()

                is ScheduleSource.Temporary -> flowOf(source.schedule)
            }
        }

    override val isSaved: Boolean
        get() = source.value is ScheduleSource.Temporary


    override suspend fun get(
        scheduleId: Long,
        fetchSchedule: FetchSchedule
    ): Pair<Boolean, ScheduleWithTimetables> {
        if (scheduleId != 0L) {
            return true to scheduleLocal.getById(scheduleId)
        } else if (fetchSchedule.apiId != 0) {
            scheduleLocal.getByApiId(fetchSchedule.apiId)?.let {
                return true to it
            }
        }

        return false to scheduleRemote.getSchedule(scheduleId, fetchSchedule)
    }

    override suspend fun getAndOpen(
        scheduleId: Long,
        fetchSchedule: FetchSchedule?
    ) {
        if (scheduleId != 0L || fetchSchedule == null) {
            source.value = ScheduleSource.ById(scheduleId)
            return
        }
        val schedule = get(scheduleId, fetchSchedule)

        source.value = if (schedule.first) {
            ScheduleSource.ById(schedule.second.schedule.id)
        } else {
            ScheduleSource.Temporary(schedule.second)
        }
    }

    override suspend fun getById(
        scheduleId: Long
    ) = scheduleLocal.getById(scheduleId)

    override suspend fun getDefault() = scheduleLocal.getDefault()

    override fun observeDefault() = scheduleLocal.observeDefault()

    override suspend fun openTemp(scheduleWithTimetables: ScheduleWithTimetables) {
        source.value = ScheduleSource.Temporary(scheduleWithTimetables)
    }

    override suspend fun openDefault() {
        source.value = ScheduleSource.Default
    }

    override suspend fun saveOpened() {
        currentSchedule.first()?.let {
            val result = save(it)
            source.value = if (result.second) ScheduleSource.Default
            else ScheduleSource.ById(result.first)
        }
    }

    override suspend fun save(scheduleWithTimetables: ScheduleWithTimetables): Pair<Long, Boolean> {
        val scheduleId = scheduleLocal.save(
            scheduleWithTimetables.schedule
        )
        timetableLocal.saveAll(
            scheduleId, scheduleWithTimetables.timetablesWithEvents
        )

        if (scheduleLocal.getCount() == 1) {
            scheduleLocal.setDefault(scheduleId)
            return scheduleId to true
        }

        return scheduleId to false
    }

    override suspend fun delete(
        scheduleId: Long,
    ) {
        if (source.value == ScheduleSource.ById(scheduleId)) {
            source.value = ScheduleSource.Default
        }
        scheduleLocal.deleteById(scheduleId)
    }

    override fun observeAll() = scheduleLocal.observeAll()

    override fun observeAlWithTimetables(): Flow<List<ScheduleWithTimetables>> {
        return scheduleLocal.observeAlWithTimetables()
    }
    override suspend fun getAll(): List<Schedule> {
        return scheduleLocal.getAll()
    }

    override suspend fun setDefault(scheduleId: Long) {
        scheduleLocal.setDefault(scheduleId)
    }

    override suspend fun updateName(
        scheduleId: Long,
        newName: String,
        newShortName: String
    ) {
        scheduleLocal.updateName(
            scheduleId = scheduleId,
            newName = newName,
            newShortName = newShortName
        )
    }

    override suspend fun updateDates(
        scheduleId: Long,
        startDate: LocalDate,
        endDate: LocalDate
    ) {
        scheduleLocal.updateDates(
            scheduleId = scheduleId,
            startDate = startDate,
            endDate = endDate
        )
    }

    override suspend fun updateLastTimeUpdate(scheduleId: Long) {
        scheduleLocal.updateLastTimeUpdate(scheduleId)
    }
}