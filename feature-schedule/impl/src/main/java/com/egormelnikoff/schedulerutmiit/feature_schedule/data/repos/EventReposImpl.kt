package com.egormelnikoff.schedulerutmiit.feature_schedule.data.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.EventExtraLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.EventLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import javax.inject.Inject

internal class EventReposImpl @Inject constructor(
    private val eventLocal: EventLocal,
    private val eventExtraLocal: EventExtraLocal
) : EventRepos {
    override suspend fun save(event: Event) {
        eventLocal.save(event)
    }

    override fun observeExtraByEventId(
        id: Long,
        date: LocalDate?
    ): Flow<EventExtraData?> {
        return eventExtraLocal.observe(id, date)
    }

    override suspend fun saveExtra(eventExtraData: EventExtraData) {
        eventExtraLocal.save(eventExtraData)
    }

    override suspend fun saveWithExtra(
        events: List<Event>,
        eventsExtraData: List<EventExtraData>,
        scheduleId: Long
    ) {
        eventLocal.saveWithExtra(
            events = events,
            eventsExtraData = eventsExtraData,
            timetableId = scheduleId
        )
    }


    override suspend fun deleteById(id: Long) {
        eventLocal.deleteById(id)
    }

    override fun observeHiddenEvents(timetableId: Long): Flow<List<Event>> {
        return eventLocal.observeHiddenEvents(timetableId)
    }

    override suspend fun getById(id: Long): Event {
        return eventLocal.getById(id)
    }

    override suspend fun getExtraByEventId(id: Long, date: LocalDate?): EventExtraData? {
        return eventExtraLocal.get(id, date)
    }

    override suspend fun getExtraByScheduleId(timetableId: Long): List<EventExtraData> {
        return eventExtraLocal.getByScheduleId(timetableId)
    }

    override suspend fun deleteExtra(eventId: Long, date: LocalDate?) {
        return eventExtraLocal.delete(eventId, date)
    }

    override suspend fun updateComment(
        event: Event,
        date: LocalDate?,
        newComment: String
    ) {
        return eventExtraLocal.updateComment(
            event = event,
            date = date,
            newComment = newComment
        )
    }

    override suspend fun updateTag(
        event: Event,
        date: LocalDate?,
        newTag: Int
    ) {
        return eventExtraLocal.updateTag(
            event = event,
            date = date,
            newTag = newTag
        )
    }

    override suspend fun getByNameAndType(
        name: String,
        typeName: String?,
        timetableId: Long
    ): List<Event> {
        return eventLocal.getByNameAndType(
            name = name,
            typeName = typeName,
            scheduleId = timetableId
        )
    }

    override suspend fun update(event: Event) {
        eventLocal.update(event)
    }

    override suspend fun updateIsHidden(
        eventId: Long,
        isHidden: Boolean
    ) {
        eventLocal.updateIsHidden(
            eventId = eventId,
            isHidden = isHidden
        )
    }
}