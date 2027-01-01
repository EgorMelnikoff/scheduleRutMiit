package com.egormelnikoff.schedulerutmiit.core.ui.screen.web_viewer

sealed interface WebViewAction {
    data object OnBackClicked : WebViewAction

    data object OnRetryClicked : WebViewAction

    data object OnOpenInBrowserClicked : WebViewAction

    data class OnExternalUrlClicked(val url: String) : WebViewAction

    data class OnPageStarted(val url: String) : WebViewAction

    data class OnPageFinished(val url: String) : WebViewAction

    data class OnProgressChanged(val progress: Int) : WebViewAction

    data class OnTitleReceived(val title: String?) : WebViewAction

    data object OnPageError : WebViewAction
}
