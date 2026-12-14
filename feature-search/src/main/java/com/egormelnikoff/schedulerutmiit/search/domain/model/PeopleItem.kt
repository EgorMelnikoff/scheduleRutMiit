package com.egormelnikoff.schedulerutmiit.search.domain.model

internal data class PeopleItem(
    val name: String,
    val id: Int,
    val picUrl: String?,
    val position: String
)