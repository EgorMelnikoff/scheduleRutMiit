package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

internal data class ScheduleWithTimetablesRelation(
    @Embedded
    val scheduleEntity: ScheduleEntity,
    @Relation(
        entity = TimetableEntity::class,
        parentColumn = "NamedScheduleId",
        entityColumn = "namedScheduleId"
    )
    val scheduleWithEvents: List<TimetableWithEventsRelation>
)