package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list

import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.toVo
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import javax.inject.Inject

internal class CurriculumListUiStateConverter @Inject constructor() {
    fun toUiState(
        state: CurriculumListState
    ): CurriculumListUiState {
        val matchedPlans = state.allPlans.filterMatchesQuery(state.searchQuery)
        val years = matchedPlans
            .mapNotNull { it.year }
            .distinct()
            .sortedDescending()
        val selectedYear = state.selectedYear?.takeIf { it in years }

        return CurriculumListUiState(
            searchQuery = state.searchQuery,
            plansList = matchedPlans.filter { plan ->
                selectedYear == null || plan.year == selectedYear
            },
            savedPlans = state.savedPlans,
            years = years,
            selectedYear = selectedYear,
            isEmptyQuery = state.isEmptyQuery,
            isLoading = state.isLoading,
            error = state.error?.toVo()
        )
    }

    private fun List<Plan>.filterMatchesQuery(query: String): List<Plan> = filter { plan ->
        plan.nameSpec.contains(query, ignoreCase = true) ||
                plan.kodSpec.contains(query, ignoreCase = true) ||
                plan.profileDisplay?.contains(query, ignoreCase = true) == true
    }
}
