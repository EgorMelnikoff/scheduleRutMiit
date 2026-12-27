package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.TimetableEntity
import java.time.LocalDate

@Dao
internal interface TimetableDao {
    @Insert(onConflict = REPLACE)
    suspend fun insertAll(scheduleEntities: List<TimetableEntity>): List<Long>

    @Insert(onConflict = REPLACE)
    suspend fun insert(timetableEntity: TimetableEntity): Long

    @Query("DELETE FROM Schedules WHERE namedScheduleId = :scheduleId")
    suspend fun deleteByscheduleId(scheduleId: Long)

    @Query("DELETE FROM Schedules WHERE ScheduleId = :timetableId")
    suspend fun deleteById(timetableId: Long)

    @Query("DELETE FROM Schedules")
    suspend fun deleteAll()

    @Query("SELECT ScheduleId FROM Schedules WHERE NamedScheduleId = :scheduleId")
    suspend fun getIds(scheduleId: Long): List<Long>

    @Query("SELECT * FROM Schedules")
    suspend fun getAll(): List<TimetableEntity>

    @Query("SELECT * FROM Schedules WHERE ScheduleId = :id")
    suspend fun getById(id: Long): TimetableEntity

    @Query("UPDATE Schedules SET isDefaultSchedule = 1 WHERE ScheduleId = :timetableId")
    suspend fun setDefault(timetableId: Long)

    @Query("UPDATE Schedules SET isDefaultSchedule = 0 WHERE ScheduleId != :timetableId AND namedScheduleId = :scheduleId")
    suspend fun setNonDefault(timetableId: Long, scheduleId: Long)

    @Query("UPDATE Schedules SET startDate = :startDate, endDate = :endDate WHERE namedScheduleId = :scheduleId")
    suspend fun updateDates(
        scheduleId: Long,
        startDate: LocalDate,
        endDate: LocalDate
    )

}