package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.AppErrorVo
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.LecturersSheetVo
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.SemesterVo

@Immutable
internal data class CurriculumDetailUiState(
    val curriculumId: Int,
    val plan: Plan? = null,
    val semesters: List<SemesterVo> = emptyList(),
    val savedPlanIds: Set<Long> = emptySet(),
    val disciplineSheet: LecturersSheetVo? = null,
    val isLoading: Boolean = false,
    val error: AppErrorVo? = null
)
