package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ItemGroupDto(
    @SerialName("name")
    val name: String? = null,
    @SerialName("items")
    val items: List<ItemDto>? = null
)