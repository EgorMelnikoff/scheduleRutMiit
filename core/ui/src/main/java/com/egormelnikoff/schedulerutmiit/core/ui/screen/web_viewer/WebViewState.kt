package com.egormelnikoff.schedulerutmiit.core.ui.screen.web_viewer

data class WebViewState(
    val pageTitle: String? = null,
    val currentUrl: String,
    val progress: Int = 0,
    val isLoading: Boolean = true,
    val isError: Boolean = false
)
