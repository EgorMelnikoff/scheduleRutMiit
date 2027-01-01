package com.egormelnikoff.schedulerutmiit.core.ui.screen.web_viewer

import com.egormelnikoff.schedulerutmiit.core.common.domain.AppRepos
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel(
    assistedFactory = WebViewViewModel.Factory::class
)
internal class WebViewViewModel @AssistedInject constructor(
    private val appRepos: AppRepos,
    private val appRouter: AppRouter,
    @Assisted
    url: String
) : BaseViewModel<WebViewState, WebViewAction>(
    WebViewState(currentUrl = url)
) {

    override fun onAction(action: WebViewAction) {
        when (action) {
            WebViewAction.OnBackClicked -> appRouter.onBack()

            WebViewAction.OnRetryClicked -> updateState {
                copy(isError = false, isLoading = true)
            }

            WebViewAction.OnOpenInBrowserClicked -> appRepos.launchUrl(screenState.currentUrl)

            is WebViewAction.OnExternalUrlClicked -> appRepos.launchUrl(action.url)

            is WebViewAction.OnPageStarted -> updateState {
                copy(isLoading = true, currentUrl = action.url)
            }

            is WebViewAction.OnPageFinished -> updateState {
                copy(isLoading = false, currentUrl = action.url)
            }

            is WebViewAction.OnProgressChanged -> updateState {
                copy(progress = action.progress)
            }

            is WebViewAction.OnTitleReceived -> updateState {
                copy(pageTitle = action.title)
            }

            WebViewAction.OnPageError -> updateState {
                copy(isError = true, isLoading = false)
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(url: String): WebViewViewModel
    }
}
