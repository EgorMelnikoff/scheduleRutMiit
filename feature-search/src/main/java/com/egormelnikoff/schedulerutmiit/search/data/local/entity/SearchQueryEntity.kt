package com.egormelnikoff.schedulerutmiit.search.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType

@Entity(
    tableName = "SearchHistory"
)
internal data class SearchQueryEntity(
    @ColumnInfo(name = "id")
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "name")
    val name: String,
    @ColumnInfo(name = "apiId")
    val apiId: Int,
    @ColumnInfo(name = "namedScheduleType")
    val namedScheduleType: ScheduleType
)