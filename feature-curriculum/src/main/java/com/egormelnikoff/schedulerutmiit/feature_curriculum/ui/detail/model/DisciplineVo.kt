package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Cathedra

@Immutable
internal data class DisciplineVo(
    val name: String,
    val kafedra: Cathedra?,
    val itemGroups: List<ItemGroupVo>,
    val lecturersCount: Int
)