package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class SemesterVo(
    val name: String,
    val number: Int,
    val isExpanded: Boolean,
    val disciplines: List<DisciplineVo>
)