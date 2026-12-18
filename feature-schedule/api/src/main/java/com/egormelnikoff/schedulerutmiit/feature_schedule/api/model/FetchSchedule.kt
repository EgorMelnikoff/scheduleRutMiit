package com.egormelnikoff.schedulerutmiit.feature_schedule.api.model

data class FetchSchedule(
    val name: String,
    val apiId: Int,
    val type: ScheduleType
)