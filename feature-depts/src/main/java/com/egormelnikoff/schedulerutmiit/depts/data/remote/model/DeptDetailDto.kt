package com.egormelnikoff.schedulerutmiit.depts.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class DeptDetailDto(
    @SerialName("fullName")
    val fullName: String,

    @SerialName("abbreviation")
    val abbreviation: String? = null,

    @SerialName("officialSiteUrl")
    val url: String,

    @SerialName("about")
    val about: String? = null,

    @SerialName("leaderFio")
    val leaderFio: String? = null,

    @SerialName("leaderUrl")
    val leaderUrl: String? = null,

    @SerialName("emails")
    val email: String? = null,

    @SerialName("telephones")
    val telephone: String? = null,

    @SerialName("telephonesFormatted")
    val telephoneFormatted: String? = null,

    @SerialName("places")
    val places: String? = null
)