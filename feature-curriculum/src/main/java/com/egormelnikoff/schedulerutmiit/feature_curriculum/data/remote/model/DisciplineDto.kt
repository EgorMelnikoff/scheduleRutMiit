package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class DisciplineDto(
    @SerialName("name")
    val name: String,
    @SerialName("kafedra")
    val kafedra: CathedraDto? = null,
    @SerialName("itemGroups")
    val itemGroups: List<ItemGroupDto>? = null
)