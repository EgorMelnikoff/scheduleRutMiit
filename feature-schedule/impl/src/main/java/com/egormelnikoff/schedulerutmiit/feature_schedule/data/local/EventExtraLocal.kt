package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventExtraDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toDomain
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

internal class EventExtraLocal @Inject constructor(
    private val eventExtraDao: EventExtraDao
) {
    suspend fun save(
        eventExtraData: EventExtraData
    ) = eventExtraDao.insert(eventExtraData.toEntity())


    suspend fun delete(eventId: Long, date: LocalDate?) {
        if (date != null) {
            eventExtraDao.deleteByEventIdAndDate(eventId, date)
        } else {
            eventExtraDao.deleteByEventId(eventId)
        }
    }

    suspend fun getByScheduleId(scheduleId: Long): List<EventExtraData> {
        return eventExtraDao.getByTimetableId(scheduleId).map { it.toDomain() }
    }

    suspend fun get(
        eventId: Long,
        date: LocalDate?
    ): EventExtraData? {
        if (date != null) {
            return eventExtraDao.getByEventIdAndDate(eventId, date)?.toDomain()
        }
        return eventExtraDao.getByEventId(eventId)?.toDomain()
    }

    fun observe(
        eventId: Long,
        date: LocalDate?
    ): Flow<EventExtraData?> {
        if (date != null) {
            return eventExtraDao.observeByIdAndDate(eventId, date).map { it?.toDomain() }
        }
        return eventExtraDao.observeById(eventId).map { it?.toDomain() }
    }

    suspend fun updateComment(
        event: Event,
        date: LocalDate?,
        newComment: String
    ) {
        if (date != null) {
            eventExtraDao.updateCommentByEventIdAndDateTime(event.id, date, newComment)
        } else {
            eventExtraDao.updateCommentByEventId(event.id, newComment)
        }
    }

    suspend fun updateTag(
        event: Event,
        date: LocalDate?,
        newTag: Int
    ) {
        if (date != null) {
            eventExtraDao.updateTagByEventIdAndDate(event.id, date, newTag)
        } else {
            eventExtraDao.updateTagByEventId(event.id, newTag)
        }
    }
}