package com.egormelnikoff.schedulerutmiit.depts.domain.model

internal data class DeptShort(
    val parentId: Int?,
    val id: Int,
    val name: String,
    val url: String,
    val abbreviation: String?,
    val group: Int?,
    val groupName: String?
)