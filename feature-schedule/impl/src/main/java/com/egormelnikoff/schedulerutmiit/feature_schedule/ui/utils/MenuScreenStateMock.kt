package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils

import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.MenuUiState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.model.ImageVo

internal val menuUiStateMock = MenuUiState(
    titleText = UiText.Simple("Добрый день!"),
    subtitleText = UiText.Simple("Сегодня пар нет"),
    image = ImageVo(),
    updatesAvailable = false
)