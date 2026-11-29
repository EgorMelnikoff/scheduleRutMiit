package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.entity

import kotlinx.serialization.Serializable

@Serializable
internal data class DescriptionEntity(
    val text: String,
    val url: String? = null,
    val hint: String? = null
)
