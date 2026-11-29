package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class PlanDto(
    val id: Long,
    @SerialName("kodSpec")
    val kodSpec: String,
    @SerialName("nameSpec")
    val nameSpec: String,
    @SerialName("ktName")
    val ktName: String,
    @SerialName("profileDisplay")
    val profileDisplay: String? = null,
    @SerialName("description")
    val description: DescriptionDto,
    @SerialName("idEduPlan")
    val idEduPlan: Long? = null
)