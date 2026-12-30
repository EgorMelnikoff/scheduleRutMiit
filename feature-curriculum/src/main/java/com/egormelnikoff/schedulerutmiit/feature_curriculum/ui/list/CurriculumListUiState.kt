package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.AppErrorVo
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan

@Immutable
internal data class CurriculumListUiState(
    val searchQuery: String = "",
    val plansList: List<Plan> = emptyList(),
    val savedPlans: List<Plan> = emptyList(),
    val years: List<Int> = emptyList(),
    val selectedYear: Int? = null,
    val isEmptyQuery: Boolean = true,
    val isLoading: Boolean = false,
    val error: AppErrorVo? = null
)
