package com.egormelnikoff.schedulerutmiit.search.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class PostNameDtoV2(
    @SerialName("post_name")
    val postName: String,
    @SerialName("deptName")
    val deptName: String? = null,
    @SerialName("deptUrl")
    val deptUrl: String? = null,
    @SerialName("deptId")
    val deptId: Int? = null,
)