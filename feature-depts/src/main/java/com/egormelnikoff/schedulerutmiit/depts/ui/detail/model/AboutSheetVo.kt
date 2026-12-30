package com.egormelnikoff.schedulerutmiit.depts.ui.detail.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock

@Immutable
internal data class AboutSheetVo(
    val items: List<HtmlBlock>
)