package com.egormelnikoff.schedulerutmiit.core.ui.widget.web

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.R
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.AppErrorVo
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.ErrorScreen

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(
    screen: Route.Dialog.Web
) {
    val viewModel = hiltViewModel<WebViewViewModel, WebViewViewModel.Factory> { factory ->
        factory.create(screen.url)
    }

    val state by viewModel.state.collectAsStateWithLifecycle()

    var webView by remember { mutableStateOf<WebView?>(null) }

    AppScaffold(
        header = {
            AppTopBar(
                titleText = state.pageTitle,
                subtitleText = state.currentUrl,
                backgroundColor = AppTheme.colors.surface,
                navAction = {
                    val view = webView
                    if (view != null && view.canGoBack()) {
                        view.goBack()
                    } else {
                        viewModel.onAction(WebViewAction.OnBackClicked)
                    }
                },
                end = {
                    AppIconButton(
                        icon = AppTheme.icons.openInNew,
                        size = AppIconButtonSize.SMALL,
                        onClick = {
                            viewModel.onAction(WebViewAction.OnOpenInBrowserClicked)
                        }
                    )
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(
                    top = paddingValues.calculateTopPadding(),
                )
                .fillMaxSize()
        ) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { viewContext ->
                    WebView(viewContext).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true

                        webViewClient = object : WebViewClient() {
                            override fun onPageStarted(
                                view: WebView?,
                                url: String?,
                                favicon: Bitmap?
                            ) {
                                url?.let {
                                    viewModel.onAction(WebViewAction.OnPageStarted(it))
                                }
                            }

                            override fun onPageFinished(view: WebView?, url: String?) {
                                url?.let {
                                    viewModel.onAction(WebViewAction.OnPageFinished(it))
                                }
                            }

                            override fun shouldOverrideUrlLoading(
                                view: WebView?,
                                request: WebResourceRequest?
                            ): Boolean {
                                val link = request?.url ?: return false
                                return if (link.scheme == "http" || link.scheme == "https") {
                                    false
                                } else {
                                    viewModel.onAction(
                                        WebViewAction.OnExternalUrlClicked(link.toString())
                                    )
                                    true
                                }
                            }

                            override fun onReceivedError(
                                view: WebView?,
                                request: WebResourceRequest?,
                                error: WebResourceError?
                            ) {
                                if (request?.isForMainFrame == true) {
                                    viewModel.onAction(WebViewAction.OnPageError)
                                }
                            }
                        }

                        webChromeClient = object : WebChromeClient() {
                            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                viewModel.onAction(WebViewAction.OnProgressChanged(newProgress))
                            }

                            override fun onReceivedTitle(view: WebView?, title: String?) {
                                viewModel.onAction(WebViewAction.OnTitleReceived(title))
                            }
                        }

                        loadUrl(screen.url)
                    }.also { webView = it }
                }
            )

            when {
                state.isError -> {
                    ErrorScreen(
                        appError = AppErrorVo.Warning(
                            title = UiText.Resource(R.string.ui_web_error_title),
                            subtitle = UiText.Resource(R.string.ui_web_error_subtitle)
                        ),
                        paddingValues = PaddingValues(
                            bottom = paddingValues.calculateBottomPadding()
                        ),
                        retryText = stringResource(R.string.ui_retry),
                        onRetry = {
                            viewModel.onAction(WebViewAction.OnRetryClicked)
                            webView?.reload()
                        }
                    )
                }
            }

            if (state.isLoading && !state.isError) {
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(AppTheme.colors.surface),
                    progress = { state.progress / 100f },
                    color = AppTheme.colors.primary,
                    trackColor = AppTheme.colors.primaryContainer,
                )
            }
        }
    }
}
