package com.egormelnikoff.schedulerutmiit.core.navigation.model

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
sealed interface Route : NavKey {
    sealed interface Page : Route {
        data object Review : Page
        data object Schedule : Page
        data object CurriculumList : Page
        data object News : Page
    }

    sealed interface Dialog : Route {
        data object Empty : Dialog

        data object Settings : Dialog

        data class EventDialog(
            val eventId: Long,
            val date: LocalDate?
        ) : Dialog

        data class EditTaskDialog(
            val taskId: Long,
            val date: LocalDate
        ) : Dialog

        data class EditEventDialog(
            val eventId: Long?,
            val scheduleId: Long
        ) : Dialog

        data class HiddenEventsDialog(
            val scheduleId: Long
        ) : Dialog

        data class RenameNamedScheduleDialog(
            val namedScheduleId: Long
        ) : Dialog

        data class NewsDialog(
            val newsId: Long
        ) : Dialog

        data object SearchDialog : Dialog

        data object Tasks : Dialog

        data class CurriculumDetail(
            val curriculumId: Int
        ) : Dialog
        data object AddScheduleDialog : Dialog
        data object AddTaskDialog : Dialog
    }
}