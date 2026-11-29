package com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model

internal data class Lecturer(
    val id: Long,
    val fio: String,
    val photoUrl: String?,
    val subjects: List<String>
)
