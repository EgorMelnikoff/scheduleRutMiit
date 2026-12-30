package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail

import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.toVo
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Item
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Semester
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.DisciplineVo
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.ItemGroupVo
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.LecturersSheetVo
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.SemesterVo
import javax.inject.Inject

internal class CurriculumDetailUiStateConverter @Inject constructor() {
    fun toUiState(
        state: CurriculumDetailState
    ): CurriculumDetailUiState = CurriculumDetailUiState(
        curriculumId = state.curriculumId,
        plan = state.plan,
        semesters = state.semesters.toSemestersVo(
            lecturersBySubject = state.lecturersBySubject,
            expandedSemesterNumbers = state.expandedSemesterNumbers
        ),
        savedPlanIds = state.savedPlanIds,
        disciplineSheet = state.disciplineSheet?.let { subjectName ->
            LecturersSheetVo(
                subjectName = subjectName,
                lecturers = state.lecturersBySubject.findLecturers(subjectName)
            )
        },
        isLoading = state.isLoading,
        error = state.error?.toVo()
    )

    private fun List<Semester>.toSemestersVo(
        lecturersBySubject: Map<String, List<Lecturer>>,
        expandedSemesterNumbers: Set<Int>,
    ): List<SemesterVo> = map { semester ->
        SemesterVo(
            name = semester.name,
            number = semester.number,
            isExpanded = semester.number in expandedSemesterNumbers,
            disciplines = semester.disciplines.map { discipline ->
                DisciplineVo(
                    name = discipline.name,
                    kafedra = discipline.kafedra,
                    itemGroups = discipline.itemGroups.map { itemGroup ->
                        ItemGroupVo(
                            name = itemGroup.name,
                            displayText = itemGroup.items.toDisplayText()
                        )
                    },
                    lecturersCount = lecturersBySubject.findLecturers(discipline.name).size
                )
            }
        )
    }

    private fun Map<String, List<Lecturer>>.findLecturers(subjectName: String): List<Lecturer> {
        return filterKeys { subject ->
            subjectName.substringBeforeLast(" (").equals(subject, ignoreCase = true)
        }
            .values
            .flatten()
            .distinctBy { it.id }
    }

    private fun List<Item>.toDisplayText(): UiText {
        val items = filter { item -> !item.name.isNullOrBlank() }


        return UiText.Multi(
            buildList {
                items.forEachIndexed { index, item ->
                    val name = item.name.orEmpty()
                    if (item.hours != null) {
                        add(
                            UiText.Resource(R.string.curriculum_detail_name_with_hours_format, listOf(name, item.hours))
                        )
                    } else {
                       add(UiText.Simple(name))
                    }

                    if (index != items.lastIndex) {
                        add(
                            UiText.Simple(", ")
                        )
                    }
                }
            }
        )
    }
}
