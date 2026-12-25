package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import androidx.room.Transaction
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.ScheduleEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.ScheduleWithTimetablesRelation
import kotlinx.coroutines.flow.Flow

@Dao
internal interface ScheduleDao {
    @Insert(onConflict = REPLACE)
    suspend fun insert(scheduleEntity: ScheduleEntity): Long

    @Insert(onConflict = REPLACE)
    suspend fun insertAll(scheduleEntities: List<ScheduleEntity>): List<Long>

    @Query("DELETE FROM NamedSchedules WHERE NamedScheduleId = :scheduleId")
    suspend fun deleteById(scheduleId: Long)

    @Query("DELETE FROM NamedSchedules")
    suspend fun deleteAll()


    @Query("SELECT * FROM NamedSchedules")
    fun observeAll(): Flow<List<ScheduleEntity>>

    @Transaction
    @Query("SELECT * FROM NamedSchedules")
    fun observeAlWithTimetables(): Flow<List<ScheduleWithTimetablesRelation>>

    @Transaction
    @Query("SELECT * FROM NamedSchedules WHERE NamedScheduleId = :scheduleId")
    fun observeById(scheduleId: Long): Flow<ScheduleWithTimetablesRelation?>

    @Transaction
    @Query("SELECT * FROM NamedSchedules ORDER BY isDefaultNamedSchedule DESC, NamedScheduleId ASC LIMIT 1")
    fun observeDefault(): Flow<ScheduleWithTimetablesRelation?>

    @Query("SELECT * FROM NamedSchedules")
    suspend fun getAll(): List<ScheduleEntity>

    @Transaction
    @Query("SELECT * FROM NamedSchedules WHERE apiId = :apiId")
    suspend fun getByApiId(apiId: Int): ScheduleWithTimetablesRelation?

    @Transaction
    @Query("SELECT * FROM NamedSchedules WHERE NamedScheduleId = :scheduleId")
    suspend fun getById(scheduleId: Long): ScheduleWithTimetablesRelation

    @Query("SELECT COUNT(*) FROM NamedSchedules")
    suspend fun count(): Int

    @Query("SELECT * FROM NamedSchedules WHERE isDefaultNamedSchedule = 1")
    suspend fun getDefault(): ScheduleEntity?


    @Query("UPDATE namedschedules SET lastTimeUpdate = :lastTimeUpdate WHERE NamedScheduleId = :scheduleId")
    suspend fun updateLastTimeUpdate(
        scheduleId: Long,
        lastTimeUpdate: Long = System.currentTimeMillis()
    )

    @Query("UPDATE namedschedules SET fullName = :fullName, shortName = :shortName WHERE NamedScheduleId = :scheduleId")
    suspend fun updateName(
        scheduleId: Long,
        fullName: String,
        shortName: String
    )

    @Query("UPDATE NamedSchedules SET isDefaultNamedSchedule = 1 WHERE NamedScheduleId = :scheduleId")
    suspend fun setDefault(scheduleId: Long)

    @Query("UPDATE NamedSchedules SET isDefaultNamedSchedule = 0 WHERE NamedScheduleId != :scheduleId")
    suspend fun setNonDefault(scheduleId: Long)

}