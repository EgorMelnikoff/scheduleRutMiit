package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType

@Entity(
    tableName = "NamedSchedules"
)
internal data class NamedScheduleEntity(
    @ColumnInfo(name = "NamedScheduleId")
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "fullName")
    val fullName: String,
    @ColumnInfo(name = "shortName")
    val shortName: String,
    @ColumnInfo(name = "apiId")
    val apiId: String?,
    @ColumnInfo(name = "type")
    val type: ScheduleType,
    @ColumnInfo(name = "isDefaultNamedSchedule")
    val isDefault: Boolean,
    @ColumnInfo(name = "lastTimeUpdate")
    val lastTimeUpdate: Long,
    @ColumnInfo(name = "comment")
    val comment: String = ""
)