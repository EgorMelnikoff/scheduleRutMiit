package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class LecturerDto(
    @SerialName("idE")
    val id: Long,
    @SerialName("fio")
    val fio: String,
    @SerialName("photoUrl")
    val photoUrl: String? = null,
    @SerialName("discName")
    val discName: String? = null
)