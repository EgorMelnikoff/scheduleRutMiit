package com.egormelnikoff.schedulerutmiit.search.ui.common.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType

@Immutable
internal data class SearchItemVo(
    val apiId: Int,
    val name: String,
    val type: ScheduleType,
    val picUrl: String? = null,
    val position: String? = null
)