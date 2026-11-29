package com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model

internal data class Plan(
    val idEduPlan: Long,
    val kodSpec: String,
    val profileDisplay: String?,
    val nameSpec: String,
    val ktName: String,
    val description: Description,
    val year: Int?
)
