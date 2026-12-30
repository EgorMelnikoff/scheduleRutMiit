package com.egormelnikoff.schedulerutmiit.depts.ui.list.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class DeptGroupItemVo(
    val parentId: Int?,
    val id: Int,
    val name: String,
    val abbreviation: String?,
)