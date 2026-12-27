package com.egormelnikoff.schedulerutmiit.tasks.ui.list.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.tasks.domain.model.Task

@Immutable
internal data class TaskListVo(
    val tasks: List<Task>,
    val progress: Float
)