package com.egormelnikoff.schedulerutmiit.search.data.remote.mapper

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.search.data.remote.model.GroupDtoV2
import com.egormelnikoff.schedulerutmiit.search.data.remote.model.PeopleItemDtoV2
import com.egormelnikoff.schedulerutmiit.search.data.remote.model.PersonDtoV2
import com.egormelnikoff.schedulerutmiit.search.data.remote.model.PostNameDtoV2
import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.model.Person
import com.egormelnikoff.schedulerutmiit.search.domain.model.PostName

internal fun GroupDtoV2.toDomain() = Group(idGroup, egName)

internal fun PeopleItemDtoV2.toDomain() = PeopleItem(
    name = fio,
    id = idE,
    picUrl = photoUrl?.let { url ->
        Endpoints.imageUrlWithHost(url, width = 50)
    },
    position = postNames.joinToString("\n") { it.postName }
)

internal fun PersonDtoV2.toDomain() = Person(
    fio = fio,
    profileUrl = Endpoints.urlWithHost(profileUrl),
    photoUrl = photoUrl?.let { url ->
        Endpoints.imageUrlWithHost(url, width = 200)
    },
    scientificRank = scientificRank?.trim()?.replaceFirstChar { c ->
        c.uppercase()
    },
    scientificDegree = scientificDegree?.trim()?.replaceFirstChar { c ->
        c.uppercase()
    },
    seniority = seniority,
    discName = discName
        ?.split("; ")
        .orEmpty()
        .map { it.trim() },
    seniorityPps = seniorityPps,
    levelEducation = levelEducation,
    postNames = postNames.map { it.toDomain() },
    birthday = aboutPerson?.birthday,
    isProf = isProf == true
)

internal fun PostNameDtoV2.toDomain() = PostName(
    postName = postName,
    deptName = deptName,
    deptId = deptId,
    deptUrl = deptUrl
)
