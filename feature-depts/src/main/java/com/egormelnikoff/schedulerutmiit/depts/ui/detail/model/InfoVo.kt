package com.egormelnikoff.schedulerutmiit.depts.ui.detail.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class InfoVo(
    val name: String,
    val abbreviation: String?,
    val url: String?,
)