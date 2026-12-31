package com.egormelnikoff.schedulerutmiit.core.ui.widget.web

data class WebViewState(
    val pageTitle: String? = null,
    val currentUrl: String,
    val progress: Int = 0,
    val isLoading: Boolean = true,
    val isError: Boolean = false
)
