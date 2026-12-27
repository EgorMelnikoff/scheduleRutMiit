package com.egormelnikoff.schedulerutmiit.tasks.ui.list

import com.egormelnikoff.schedulerutmiit.core.common.extension.emptyDateTime
import com.egormelnikoff.schedulerutmiit.tasks.domain.model.Task
import java.time.LocalDate
import java.time.LocalDateTime

internal data class TaskListState(
    val tasks: Map<LocalDate, List<Task>> = mapOf(),
    val dateTime: LocalDateTime = emptyDateTime()
)