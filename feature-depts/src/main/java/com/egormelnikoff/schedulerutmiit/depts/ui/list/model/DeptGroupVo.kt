package com.egormelnikoff.schedulerutmiit.depts.ui.list.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class DeptGroupVo(
    val name: String,
    val isExpanded: Boolean,
    val items: List<DeptParentGroupVo>
)