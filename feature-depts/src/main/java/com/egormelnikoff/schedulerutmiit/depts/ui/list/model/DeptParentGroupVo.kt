package com.egormelnikoff.schedulerutmiit.depts.ui.list.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class DeptParentGroupVo(
    val parent: DeptGroupItemVo?,
    val isExpanded: Boolean,
    val items: List<DeptGroupItemVo>
)
