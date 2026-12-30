package com.egormelnikoff.schedulerutmiit.search.ui.person.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class PositionVo(
    val dept: String?,
    val deptId: Int?,
    val position: String
)