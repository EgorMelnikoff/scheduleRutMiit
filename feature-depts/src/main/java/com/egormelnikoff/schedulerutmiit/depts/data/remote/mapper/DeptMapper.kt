package com.egormelnikoff.schedulerutmiit.depts.data.remote.mapper

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.core.network.parser.HtmlParser
import com.egormelnikoff.schedulerutmiit.depts.data.remote.model.DeptDetailDto
import com.egormelnikoff.schedulerutmiit.depts.data.remote.model.DeptExpandedItemDto
import com.egormelnikoff.schedulerutmiit.depts.data.remote.model.DeptShortDto
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptDetail
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptExpandedItem
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort
import com.egormelnikoff.schedulerutmiit.depts.domain.model.Phone

internal fun DeptShortDto.toDomain() = DeptShort(
    parentId = parentId,
    id = id,
    name = name,
    url = Endpoints.urlWithHost(url),
    abbreviation = abbreviation,
    group = group,
    groupName = groupName
)

internal fun DeptDetailDto.toDomain(): DeptDetail {
    val about = about?.let {
        HtmlParser.parse(it)
    }

    val phoneList = telephone?.split(", ").orEmpty()
    val phoneDisplayList = telephoneFormatted?.split(", ").orEmpty()

    return DeptDetail(
        url = url,
        name = fullName,
        abbreviation = abbreviation,
        leaderFio = leaderFio,
        leaderId = leaderUrl?.substringAfterLast("/")?.toIntOrNull(),
        emails = email?.split(", ").orEmpty(),
        phones = phoneList.mapIndexed { index, phone ->
            Phone(
                phone = phone,
                display = phoneDisplayList.getOrNull(index) ?: phone
            )
        },
        about = about,
        places = places
            ?.trim()
            ?.takeIf { it.isNotEmpty() }
            ?.split(";<br/>")
            .orEmpty()
    )
}

internal fun DeptExpandedItemDto.toDomain(): DeptExpandedItem {
    val htmlContent = HtmlParser.parse(content)

    return DeptExpandedItem(
        id = id,
        title = title,
        content = htmlContent
    )
}
