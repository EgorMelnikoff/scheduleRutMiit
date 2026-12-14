package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local

import androidx.room.withTransaction
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventExtraDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.TimetableDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toDomain
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents
import javax.inject.Inject

internal class TimetableLocal @Inject constructor(
    private val db: ScheduleDatabase,
    private val timetableDao: TimetableDao,
    private val eventDao: EventDao,
    private val eventExtraDao: EventExtraDao,
    private val eventLocal: EventLocal
) {
    suspend fun saveAll(
        scheduleId: Long,
        timetableWithEvents: List<TimetableWithEvents>
    ) = db.withTransaction {
        val timetablesToInsert = timetableWithEvents.map {
            it.timetable.toEntity(
                newScheduleId = scheduleId
            )
        }

        val timetableIds = timetableDao.insertAll(timetablesToInsert)

        val eventsToInsert = timetableWithEvents.zip(timetableIds) { formatted, id ->
            formatted.events.map { event ->
                event.toEntity(newTimetableId = id)
            }
        }.flatten()

        eventDao.insertAll(eventsToInsert)
    }

    suspend fun save(
        scheduleId: Long,
        timetableWithEvents: TimetableWithEvents
    ) = db.withTransaction {
        val timetableId = timetableDao.insert(
            timetableWithEvents.timetable.toEntity(
                newScheduleId = scheduleId
            )
        )
        eventLocal.saveWithExtra(
            events = timetableWithEvents.events,
            eventsExtraData = timetableWithEvents.eventsExtraData,
            timetableId = timetableId
        )

        return@withTransaction timetableId
    }


    suspend fun getById(id: Long) = timetableDao.getById(id).toDomain()


    suspend fun deleteById(
        timetableId: Long
    ) = db.withTransaction {
        timetableDao.deleteById(timetableId)
        eventDao.deleteByTimetableId(timetableId)
        eventExtraDao.deleteByTimetableId(timetableId)
    }

    suspend fun updateEvents(
        timetableId: Long,
        timetableWithEvents: TimetableWithEvents
    ) = db.withTransaction {
        eventDao.deleteByTimetableId(timetableId)
        eventExtraDao.deleteByTimetableId(timetableId)
        eventLocal.saveWithExtra(
            timetableWithEvents.events,
            timetableWithEvents.eventsExtraData,
            timetableId
        )
    }

    suspend fun setDefault(
        scheduleId: Long,
        timetableId: Long
    ) = db.withTransaction {
        timetableDao.setDefault(timetableId)
        timetableDao.setNonDefault(
            scheduleId = scheduleId,
            timetableId = timetableId
        )
    }
}