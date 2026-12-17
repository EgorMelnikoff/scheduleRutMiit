package com.egormelnikoff.schedulerutmiit.search.data.remote.mapper

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.search.data.remote.model.GroupDtoV2
import com.egormelnikoff.schedulerutmiit.search.data.remote.model.PeopleItemTestDtoV2
import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItemTest

internal fun GroupDtoV2.toDomain() = Group(idGroup, egName)

internal fun PeopleItemTestDtoV2.toDomain() = PeopleItemTest(
    name = fio,
    id = idE,
    picUrl = photoUrl?.let { url ->
        Endpoints.urlWithHost(url)
    },
    position = postNames.joinToString("\n") { it.postName }
)
