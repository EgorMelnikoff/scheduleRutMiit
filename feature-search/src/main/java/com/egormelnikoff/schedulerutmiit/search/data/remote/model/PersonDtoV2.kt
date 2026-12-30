package com.egormelnikoff.schedulerutmiit.search.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class PersonDtoV2(
    @SerialName("fio")
    val fio: String,
    @SerialName("profileUrl")
    val profileUrl: String,
    @SerialName("photoUrl")
    val photoUrl: String? = null,
    @SerialName("scientificRank")
    val scientificRank: String? = null,
    @SerialName("scientificDegree")
    val scientificDegree: String? = null,
    @SerialName("seniority")
    val seniority: String? = null,
    @SerialName("specName")
    val specName: String? = null,
    @SerialName("discName")
    val discName: String? = null,
    @SerialName("seniorityPps")
    val seniorityPps: String? = null,
    @SerialName("levelEducation")
    val levelEducation: String? = null,
    @SerialName("aboutPerson")
    val aboutPerson: PersonAboutDtoV2? = null,
    @SerialName("postNames")
    val postNames: List<PostNameDtoV2>,
    @SerialName("isProf")
    val isProf: Boolean?
)