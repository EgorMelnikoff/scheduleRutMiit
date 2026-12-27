package com.egormelnikoff.schedulerutmiit.tasks.ui.detail

import com.egormelnikoff.schedulerutmiit.tasks.domain.model.Task
import java.time.LocalDate
import java.time.LocalTime

internal data class TaskDetailState(
    val taskId: Long? = null,
    val date: LocalDate? = null,

    val originalText: String = "",
    val originalTag: Int = 0,
    val originalTime: LocalTime? = null,
    val originalIsCompleted: Boolean = false,

    val text: String = "",
    val tag: Int = 0,
    val time: LocalTime? = null,
    val startDate: LocalDate? = null,
    val endDate: LocalDate? = null,

    val showDateDialog: Boolean = false,
    val showTimeDialog: Boolean = false
) {
    val isEdit: Boolean
        get() = taskId != null

    val hasChanges: Boolean
        get() = text != originalText ||
                tag != originalTag ||
                time != originalTime

    val isButtonEnabled: Boolean
        get() = if (isEdit) {
            text.isNotBlank() && hasChanges
        } else {
            text.isNotBlank() && startDate != null && endDate != null && time != null
        }

    fun setTask(task: Task) = copy(
        taskId = task.id,
        date = task.date,
        originalText = task.text,
        originalTag = task.tag,
        originalTime = task.time,
        originalIsCompleted = task.isCompleted,
        text = task.text,
        tag = task.tag,
        time = task.time,
        startDate = task.date,
        endDate = task.date
    )

    fun setDates(
        startDate: LocalDate?,
        endDate: LocalDate?
    ) = copy(
        startDate = startDate,
        endDate = endDate
    )
}
