package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class SemesterDto(
    @SerialName("name")
    val name: String,
    @SerialName("number")
    val number: Int,
    @SerialName("disciplines")
    val disciplines: List<DisciplineDto>? = null
)
