package com.egormelnikoff.schedulerutmiit.search.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class PeopleDtoV2(
    @SerialName("size")
    val size: Int,
    @SerialName("simplePersons")
    val simplePersons: List<PeopleItemTestDtoV2>
)