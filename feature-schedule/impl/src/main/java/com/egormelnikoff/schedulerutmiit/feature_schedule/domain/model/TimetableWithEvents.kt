package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model

internal data class TimetableWithEvents(
    val timetable: Timetable,
    val events: List<Event>,
    val eventsExtraData: List<EventExtraData> = listOf()
)