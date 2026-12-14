package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

internal interface EventRepos {
    suspend fun save(event: Event)

    fun observeExtraByEventId(id: Long, date: LocalDate?): Flow<EventExtraData?>

    suspend fun getById(id: Long): Event

    suspend fun getByNameAndType(
        name: String,
        typeName: String?,
        timetableId: Long
    ): List<Event>


    suspend fun deleteById(id: Long)

    suspend fun update(event: Event)
    suspend fun updateIsHidden(
        eventId: Long,
        isHidden: Boolean
    )

    fun observeHiddenEvents(timetableId: Long): Flow<List<Event>>


    suspend fun saveExtra(eventExtraData: EventExtraData)
    suspend fun saveWithExtra(
        events: List<Event>,
        eventsExtraData: List<EventExtraData>,
        scheduleId: Long
    )

    suspend fun getExtraByEventId(id: Long, date: LocalDate?): EventExtraData?
    suspend fun getExtraByScheduleId(timetableId: Long): List<EventExtraData>
    suspend fun deleteExtra(eventId: Long, date: LocalDate?)

    suspend fun updateComment(
        event: Event,
        date: LocalDate?,
        newComment: String
    )

    suspend fun updateTag(
        event: Event,
        date: LocalDate?,
        newTag: Int
    )
}