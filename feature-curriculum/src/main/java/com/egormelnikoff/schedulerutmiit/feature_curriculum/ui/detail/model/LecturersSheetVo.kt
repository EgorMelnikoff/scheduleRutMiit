package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer

@Immutable
internal data class LecturersSheetVo(
    val subjectName: String,
    val lecturers: List<Lecturer>
)
