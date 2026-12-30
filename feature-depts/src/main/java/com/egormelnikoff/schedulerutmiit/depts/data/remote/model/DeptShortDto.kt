package com.egormelnikoff.schedulerutmiit.depts.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class DeptShortDto(
    @SerialName("iddMain")
    val parentId: Int?,

    @SerialName("idDivision")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("abbreviation")
    val abbreviation: String?,

    @SerialName("url")
    val url: String,

    @SerialName("idWebGroup")
    val group: Int?,

    @SerialName("dwg_name")
    val groupName: String?
)