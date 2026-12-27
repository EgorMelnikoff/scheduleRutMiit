package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local

import androidx.room.withTransaction
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventExtraDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.ScheduleDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.TimetableDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toDomain
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

internal class ScheduleLocal @Inject constructor(
    private val db: ScheduleDatabase,
    private val scheduleDao: ScheduleDao,
    private val timetableDao: TimetableDao,
    private val eventDao: EventDao,
    private val eventExtraDao: EventExtraDao
) {
    suspend fun save(
        schedule: Schedule
    ) = scheduleDao.insert(schedule.toEntity())

    suspend fun getCount(): Int = scheduleDao.count()

    suspend fun getAll() = scheduleDao.getAll().map { it.toDomain() }

    suspend fun getById(
        scheduleId: Long
    ) = scheduleDao.getById(scheduleId).toDomain()

    suspend fun getByApiId(
        apiId: Int
    ) = scheduleDao.getByApiId(apiId)?.toDomain()

    suspend fun getDefault() = scheduleDao.getDefault()?.toDomain()


    fun observeAll(): Flow<List<Schedule>> {
        return scheduleDao.observeAll().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun observeAlWithTimetables(): Flow<List<ScheduleWithTimetables>> {
        return scheduleDao.observeAlWithTimetables().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun observeById(scheduleId: Long) =
        scheduleDao.observeById(scheduleId).map { it?.toDomain() }

    fun observeDefault(): Flow<ScheduleWithTimetables?> =
        scheduleDao.observeDefault().map { it?.toDomain() }


    suspend fun setDefault(
        scheduleId: Long
    ) = db.withTransaction {
        scheduleDao.setDefault(scheduleId)
        scheduleDao.setNonDefault(scheduleId)
    }

    suspend fun updateName(
        scheduleId: Long,
        newName: String,
        newShortName: String
    ) = scheduleDao.updateName(
        scheduleId = scheduleId,
        fullName = newName,
        shortName = newShortName
    )

    suspend fun updateLastTimeUpdate(scheduleId: Long) =
        scheduleDao.updateLastTimeUpdate(scheduleId)

    suspend fun updateDates(
        scheduleId: Long,
        startDate: LocalDate,
        endDate: LocalDate
    ) = timetableDao.updateDates(
        scheduleId = scheduleId,
        startDate = startDate,
        endDate = endDate
    )


    suspend fun deleteById(
        scheduleId: Long
    ) = db.withTransaction {
        scheduleDao.deleteById(scheduleId)
        val timetablesId = timetableDao.getIds(scheduleId)
        timetableDao.deleteByscheduleId(scheduleId)
        timetablesId.forEach { timetableId ->
            eventDao.deleteByTimetableId(timetableId)
            eventExtraDao.deleteByTimetableId(timetableId)
        }
    }
}