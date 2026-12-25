package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list

import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model.ScheduleItemVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model.TimetableItemVo

internal object ScheduleListMock {
    val item = ScheduleItemVo(
        id = 0,
        name = "УВП-411",
        description = UiText.Simple("Актуально на 18 декабря"),
        timetables = listOf(
            TimetableItemVo(
                id = 0,
                name = "Сессия",
                description = "05.01.2027 - 26.01.2027",
                isDefault = true
            ),
            TimetableItemVo(
                id = 0,
                name = "Периодическое",
                description = "01.09.2026 - 04.01.2027",
                isDefault = true
            )
        ),
        type = UiText.Simple("Распиание преподавателя"),
        isDefault = true,
        isSelected = true
    )
}