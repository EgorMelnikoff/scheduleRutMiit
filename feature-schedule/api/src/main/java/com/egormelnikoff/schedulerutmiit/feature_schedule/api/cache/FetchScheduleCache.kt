package com.egormelnikoff.schedulerutmiit.feature_schedule.api.cache

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchSchedule
import kotlinx.coroutines.flow.Flow

interface FetchScheduleCache {
    val scheduleRequests: Flow<FetchSchedule>

    fun addFetchEvent(
        fetchSchedule: FetchSchedule
    )

    fun clear()
}