package com.egormelnikoff.schedulerutmiit.depts.domain.model

import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock

internal data class DeptDetail(
    val name: String,
    val url: String,
    val about: List<HtmlBlock>?,
    val abbreviation: String?,
    val leaderFio: String?,
    val leaderId: Int?,
    val places: List<String>,
    val emails: List<String>,
    val phones: List<Phone>,
)