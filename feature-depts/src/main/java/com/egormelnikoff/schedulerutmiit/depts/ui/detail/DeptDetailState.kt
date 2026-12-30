package com.egormelnikoff.schedulerutmiit.depts.ui.detail

import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptDetail

internal data class DeptDetailState(
    val mode: Mode = Mode.Loading,
    val expandedBlocks: Set<Int> = setOf(),
    val deptDetail: DeptDetail? = null,
    val showContactsSheet: Boolean = false,
    val showAboutSheet: Boolean = false,
) {
    fun toContent(
        deptDetail: DeptDetail,
    ) = copy(
        mode = Mode.Content,
        deptDetail = deptDetail,
    )

    fun toError(appError: AppError) = copy(
        mode = Mode.Error(appError)
    )

    fun toLoading() = copy(
        mode = Mode.Loading
    )

    fun showAboutSheet() = copy(
        showAboutSheet = true
    )

    fun showContactsSheet() = copy(
        showContactsSheet = true
    )

    fun hideSheets() = copy(
        showContactsSheet = false,
        showAboutSheet = false
    )

    sealed interface Mode {
        data object Loading : Mode
        data class Error(
            val appError: AppError
        ) : Mode

        data object Content : Mode
    }
}