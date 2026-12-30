package com.egormelnikoff.schedulerutmiit.depts.domain.model

import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock

internal data class DeptExpandedItem(
    val id: Int,
    val title: String,
    val content: List<HtmlBlock>,
)