package com.egormelnikoff.schedulerutmiit.depts.ui.list

import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.AppErrorVo
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptGroupVo

internal data class DeptListUiState(
    val mode: Mode = Mode.Loading,
    val deptList: List<DeptGroupVo> = emptyList()
) {
    sealed interface Mode {
        data object Loading : Mode
        data class Error(val error: AppErrorVo) : Mode
        data object Content : Mode
    }
}