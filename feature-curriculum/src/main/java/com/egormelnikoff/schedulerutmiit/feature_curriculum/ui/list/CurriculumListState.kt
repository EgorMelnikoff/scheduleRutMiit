package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list

import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan

internal data class CurriculumListState(
    val searchQuery: String = "",
    val allPlans: List<Plan> = listOf(),
    val savedPlans: List<Plan> = listOf(),
    val selectedYear: Int? = null,
    val error: AppError? = null,
    val isEmptyQuery: Boolean = true,
    val isLoading: Boolean = false
) {
    fun setDefaultState() = copy(
        searchQuery = "",
        selectedYear = null,
        isEmptyQuery = true,
        isLoading = false,
        error = null
    )
}
