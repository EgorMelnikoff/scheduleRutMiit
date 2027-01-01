package com.egormelnikoff.schedulerutmiit.core.navigation.model

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
sealed interface Route : NavKey {
    sealed interface Page : Route {
        data object Menu : Page
        data object Schedule : Page
        data object CurriculumList : Page
        data object News : Page
    }

    sealed interface Dialog : Route {
        data object Empty : Dialog

        data object Settings : Dialog

        data class ScheduleList(
            val isFromSchedule: Boolean
        ) : Dialog

        data class EventDetail(
            val eventId: Long,
            val date: LocalDate?
        ) : Dialog

        data class EditEvent(
            val eventId: Long?,
            val timetableId: Long
        ) : Dialog

        data class HiddenEventsList(
            val timetableId: Long
        ) : Dialog

        data class NewsDetail(
            val newsId: Long
        ) : Dialog

        data object Search : Dialog

        data class Person(
            val personId: Int
        ) : Dialog

        data object TaskList : Dialog

        data object DeptList : Dialog

        data class CurriculumDetail(
            val curriculumId: Int
        ) : Dialog

        data class AddSchedule(
            val scheduleId: Long? = null
        ) : Dialog

        data class TaskDetail(
            val taskId: Long? = null,
            val date: LocalDate? = null
        ) : Dialog

        data class DeptDetail(
            val deptId: Int
        ) : Dialog

        data class PersonList(
            val deptId: Int,
            val deptName: String?
        ) : Dialog

        data class Web(
            val url: String
        ) : Dialog

        data class ImageViewer(
            val imageUrls: List<String>,
            val initialPage: Int = 0
        ) : Dialog
    }
}