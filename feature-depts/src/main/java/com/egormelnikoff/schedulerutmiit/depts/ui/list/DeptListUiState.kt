package com.egormelnikoff.schedulerutmiit.depts.ui.list

import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.AppErrorVo
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptGroupVo

internal data class DeptListUiState(
    val mode: Mode = Mode.Loading,
    val deptList: List<DeptGroupVo> = emptyList(),
    val isFilterApplied: Boolean = false,
    val filterSheet: FilterSheet? = null
) {
    data class FilterSheet(
        val options: List<FilterOption>
    )

    data class FilterOption(
        val groupName: String?,
        val isSelected: Boolean
    )

    sealed interface Mode {
        data object Loading : Mode
        data class Error(val error: AppErrorVo) : Mode
        data object Content : Mode
    }
}
