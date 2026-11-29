package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail

internal sealed interface CurriculumDetailAction {
    data object OnBackClicked : CurriculumDetailAction

    data object OnSaveClick : CurriculumDetailAction

    data class OnSemesterClick(
        val semesterNumber: Int
    ) : CurriculumDetailAction

    data class OnLecturerClick(
        val id: Long,
        val name: String,
    ) : CurriculumDetailAction

    data class OnDisciplineLecturersClick(
        val disciplineName: String
    ) : CurriculumDetailAction

    data object OnDismissLecturersSheet : CurriculumDetailAction

    data object OnRetryClick : CurriculumDetailAction
}
