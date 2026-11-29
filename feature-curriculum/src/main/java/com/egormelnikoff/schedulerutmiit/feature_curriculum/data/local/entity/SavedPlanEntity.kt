package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "SavedPlan"
)
internal data class SavedPlanEntity(
    @ColumnInfo(name = "idEduPlan")
    @PrimaryKey
    val idEduPlan: Long,
    @ColumnInfo(name = "kodSpec")
    val kodSpec: String,
    @ColumnInfo(name = "profileDisplay")
    val profileDisplay: String?,
    @ColumnInfo(name = "nameSpec")
    val nameSpec: String,
    @ColumnInfo(name = "ktName")
    val ktName: String,
    @ColumnInfo(name = "description")
    val description: DescriptionEntity,
    @ColumnInfo(name = "year")
    val year: Int?
)
