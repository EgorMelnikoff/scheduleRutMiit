package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list

import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan

internal sealed interface CurriculumListAction {
    data class OnChangeQuery(
        val query: String
    ) : CurriculumListAction

    data class OnYearClick(
        val year: Int?
    ) : CurriculumListAction

    data class OnPlanClick(
        val plan: Plan
    ) : CurriculumListAction

    data class OnDeleteSavedPlan(
        val planId: Long
    ) : CurriculumListAction

    data object OnClearState : CurriculumListAction
}
