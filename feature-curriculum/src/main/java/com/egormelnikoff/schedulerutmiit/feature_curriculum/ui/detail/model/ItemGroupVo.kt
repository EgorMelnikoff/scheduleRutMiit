package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText

@Immutable
internal data class ItemGroupVo(
    val name: String?,
    val displayText: UiText
)
