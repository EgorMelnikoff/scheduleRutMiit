package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(
    tableName = "EventsExtraData",
    foreignKeys = [
//        ForeignKey(
//            entity = EventEntity::class,
//            parentColumns = ["EventId"],
//            childColumns = ["eventId"],
//            onDelete = ForeignKey.CASCADE
//        )
    ]
)
internal data class EventExtraDataEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    @ColumnInfo(name = "eventId")
    val eventId: Long,
    @ColumnInfo(name = "eventExtraScheduleId")
    val timetableId: Long = 0,
    @ColumnInfo(name = "eventName")
    val eventName: String?,
    @ColumnInfo(name = "date")
    val date: LocalDate?,
    @ColumnInfo(name = "comment")
    val comment: String = "",
    @ColumnInfo(name = "tag")
    val tag: Int = 0
)

