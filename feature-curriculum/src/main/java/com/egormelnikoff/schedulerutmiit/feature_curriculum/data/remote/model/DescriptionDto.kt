package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class DescriptionDto(
    @SerialName("text")
    val text: String,
    @SerialName("url")
    val url: String? = null,
    @SerialName("hint")
    val hint: String? = null
)