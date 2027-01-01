package com.egormelnikoff.schedulerutmiit.news.ui.detail

internal sealed interface NewsDetailAction {
    data object OnBackClicked : NewsDetailAction
    data object OnRetryClicked : NewsDetailAction
    data class OnImageClicked(val index: Int) : NewsDetailAction
}