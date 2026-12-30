package com.egormelnikoff.schedulerutmiit.depts.ui.detail.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class LeaderVo(
    val picUrl: String,
    val fio: String,
    val id: Int,
)