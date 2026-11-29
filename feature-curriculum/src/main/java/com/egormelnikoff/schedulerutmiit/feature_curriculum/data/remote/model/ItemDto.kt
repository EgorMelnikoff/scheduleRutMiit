package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ItemDto(
    @SerialName("name")
    val name: String? = null,
    @SerialName("hours")
    val hours: Int? = null
)