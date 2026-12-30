package com.egormelnikoff.schedulerutmiit.depts.ui.list

import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort

internal data class DeptListState(
    val mode: Mode = Mode.Loading,
    val expandedRoots: Set<String> = emptySet(),
    val deptList: List<DeptShort> = emptyList()
) {
    fun toLoading() = copy(
        mode = Mode.Loading
    )

    fun toError(error: AppError) = copy(
        mode = Mode.Error(error)
    )

    fun toContent(
        deptList: List<DeptShort>
    ) = copy(
        deptList = deptList,
        mode = Mode.Content
    )

    fun toggle(value: String): DeptListState = copy(
        expandedRoots = if (value in expandedRoots) {
            expandedRoots - value
        } else {
            expandedRoots + value
        }
    )

    sealed interface Mode {
        data object Loading : Mode
        data class Error(val error: AppError) : Mode
        data object Content : Mode
    }
}