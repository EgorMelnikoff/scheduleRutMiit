package com.egormelnikoff.schedulerutmiit.news.data.remote.mapper

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.core.network.parser.HtmlParser
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock
import com.egormelnikoff.schedulerutmiit.news.data.remote.dto.NewsDtoV2
import com.egormelnikoff.schedulerutmiit.news.data.remote.dto.NewsListDtoV2
import com.egormelnikoff.schedulerutmiit.news.data.remote.dto.NewsShortDtoV2
import com.egormelnikoff.schedulerutmiit.news.domain.model.News
import com.egormelnikoff.schedulerutmiit.news.domain.model.NewsList
import com.egormelnikoff.schedulerutmiit.news.domain.model.NewsShort

internal fun NewsListDtoV2.toDomain() = NewsList(
    maxPage = size,
    items = articles.map {
        it.toDomain()
    }
)

internal fun NewsShortDtoV2.toDomain() = NewsShort(
    id = id,
    title = title,
    date = date.orEmpty(),
    picUrl = imageUrl?.let { url ->
        Endpoints.imageUrlWithHost(url, width = 400)
    }.orEmpty(),
    text = source.orEmpty()
)

internal fun NewsDtoV2.toDomain(): News {
    val blocks = HtmlParser.parse(content)

    return News(
        title = title,
        date = date,
        content = blocks.filterNot { it is HtmlBlock.Image },
        images = blocks.filterIsInstance<HtmlBlock.Image>()
    )
}
