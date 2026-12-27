package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.model.ImageVo

@Immutable
internal data class MenuUiState(
    val titleText: UiText?,
    val subtitleText: UiText?,
    val image: ImageVo?,
    val updatesAvailable: Boolean,
)