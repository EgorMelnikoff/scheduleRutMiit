package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail

import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Semester

internal data class CurriculumDetailState(
    val curriculumId: Int,
    val plan: Plan? = null,
    val semesters: List<Semester> = emptyList(),
    val lecturersBySubject: Map<String, List<Lecturer>> = emptyMap(),
    val expandedSemesterNumbers: Set<Int> = emptySet(),
    val disciplineSheet: String? = null,
    val savedPlanIds: Set<Long> = emptySet(),
    val isLoading: Boolean = false,
    val error: AppError? = null
) {
    fun setLecturers(items: List<Lecturer>): CurriculumDetailState {
        val lecturersBySubject = buildMap<String, List<Lecturer>> {
            for (lecturer in items) {
                for (subject in lecturer.subjects) {
                    if (subject.isNotBlank()) {
                        val currentList = getOrDefault(subject, emptyList())
                        if (currentList.none { it.id == lecturer.id }) {
                            put(subject, currentList + lecturer)
                        }
                    }
                }
            }
        }
        return copy(lecturersBySubject = lecturersBySubject)
    }

    fun toggle(value: Int): CurriculumDetailState = copy(
        expandedSemesterNumbers = if (value in expandedSemesterNumbers) {
            expandedSemesterNumbers - value
        } else {
            expandedSemesterNumbers + value
        }
    )
}
