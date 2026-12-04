package com.egormelnikoff.schedulerutmiit.news.ui.list

internal sealed interface NewsListAction {
    data class OnNewsClick(val newsId: Long) : NewsListAction
}