package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(
    tableName = "Events",
    foreignKeys = [
//        ForeignKey(
//            entity = ScheduleEntity::class,
//            parentColumns = ["ScheduleId"],
//            childColumns = ["scheduleId"],
//            onDelete = ForeignKey.CASCADE
//        )
    ]
)
internal data class EventEntity(
    @ColumnInfo(name = "EventId")
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "eventScheduleId")
    val timetableId: Long = 0,
    @ColumnInfo(name = "isHidden")
    val isHidden: Boolean = false,
    @ColumnInfo(name = "isCustomEvent")
    val isCustomEvent: Boolean = false,
    @ColumnInfo(name = "startDatetime")
    val startDatetime: LocalDateTime,
    @ColumnInfo(name = "endDatetime")
    val endDatetime: LocalDateTime,
    @ColumnInfo(name = "interval")
    val interval: Int?,
    @ColumnInfo(name = "periodNumber")
    val periodNumber: Int?,
    @ColumnInfo(name = "name")
    val name: String,
    @ColumnInfo(name = "typeName")
    val typeName: String?,
    @ColumnInfo(name = "timeSlotName")
    val timeSlotName: String?,
    @ColumnInfo(name = "lecturers")
    val lecturers: List<LecturerEntity>?,
    @ColumnInfo(name = "rooms")
    val rooms: List<RoomEntity>?,
    @ColumnInfo(name = "groups")
    val groups: List<GroupEntity>?
)