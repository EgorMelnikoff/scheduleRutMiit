package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class CathedraDto(
    @SerialName("text")
    val text: String,
    @SerialName("url")
    val url: String
)