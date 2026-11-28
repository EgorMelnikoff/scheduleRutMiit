package com.egormelnikoff.schedulerutmiit.tasks.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import java.time.LocalDate
import java.time.LocalTime

@Entity(
    tableName = "TaskCompletions",
    primaryKeys = ["taskId", "date"],
    foreignKeys = [
        ForeignKey(
            entity = TaskEntity::class,
            parentColumns = ["TaskId"],
            childColumns = ["taskId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
internal data class TaskCompletionEntity(
    @ColumnInfo(name = "taskId")
    val taskId: Long,
    @ColumnInfo(name = "date")
    val date: LocalDate,
    @ColumnInfo(name = "time")
    val time: LocalTime,
    @ColumnInfo(name = "tag")
    val tag: Int,
    @ColumnInfo(name = "isCompleted")
    val isCompleted: Boolean
)