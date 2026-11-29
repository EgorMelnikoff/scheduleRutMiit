package com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model

internal data class Semester(
    val name: String,
    val number: Int,
    val disciplines: List<Discipline>
)
