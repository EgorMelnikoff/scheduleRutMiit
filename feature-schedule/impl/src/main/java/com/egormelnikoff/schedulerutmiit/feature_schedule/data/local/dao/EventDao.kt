package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.EventEntity
import kotlinx.coroutines.flow.Flow

@Dao
internal interface EventDao {
    @Insert(onConflict = REPLACE)
    suspend fun insert(event: EventEntity)

    @Insert(onConflict = REPLACE)
    suspend fun insertAll(events: List<EventEntity>)

    @Query("DELETE FROM Events WHERE eventScheduleId = :timetableId")
    suspend fun deleteByTimetableId(timetableId: Long)

    @Query("DELETE FROM Events WHERE EventId = :eventId")
    suspend fun deleteById(eventId: Long)

    @Query("DELETE FROM Events")
    suspend fun deleteAll()

    @Query("SELECT * FROM Events WHERE eventScheduleId = :timetableId AND isHidden = 1")
    fun observeHiddenEvents(timetableId: Long): Flow<List<EventEntity>>

    @Query("SELECT * FROM Events WHERE EventId = :id")
    suspend fun getById(id: Long): EventEntity

    @Query("SELECT COUNT(*) FROM Events WHERE eventScheduleId = :timetableId AND SUBSTRING(startDatetime, 1, 10) = :date")
    suspend fun getCountPerDate(date: String, timetableId: Long): Int

    @Query("SELECT * FROM Events WHERE name = :name AND typeName = :typeName AND eventScheduleId = :timetableId")
    suspend fun getByNameAndType(
        name: String,
        typeName: String?,
        timetableId: Long
    ): List<EventEntity>

    @Query("SELECT * FROM Events")
    suspend fun getAll(): List<EventEntity>

    @Query("UPDATE Events SET isHidden = :isHidden WHERE EventId = :eventId")
    suspend fun updateIsHidden(
        eventId: Long,
        isHidden: Boolean
    )
}