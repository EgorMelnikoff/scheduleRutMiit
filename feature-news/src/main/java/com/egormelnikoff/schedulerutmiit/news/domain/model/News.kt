package com.egormelnikoff.schedulerutmiit.news.domain.model

import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock

internal data class News(
    val title: String,
    val date: String,
    val content: List<HtmlBlock>,
    val images: List<HtmlBlock.Image>
)