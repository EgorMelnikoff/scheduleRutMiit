package com.egormelnikoff.schedulerutmiit.news.ui.detail

import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.news.domain.repos.NewsRepos
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel(
    assistedFactory = NewsDetailViewModel.Factory::class
)
internal class NewsDetailViewModel @AssistedInject constructor(
    private val newsRepos: NewsRepos,
    private val appRouter: AppRouter,
    @Assisted
    private val newsId: Long
) : BaseViewModel<NewsDetailState, NewsDetailAction>(NewsDetailState.Loading) {

    override fun onAction(action: NewsDetailAction) {
        when (action) {
            is NewsDetailAction.OnBackClicked -> onBackClicked()
            is NewsDetailAction.OnRetryClicked -> getNewsById(newsId)
            is NewsDetailAction.OnImageClicked -> onImageClicked(action.index)
        }
    }

    override fun onScreenInitialized() {
        super.onScreenInitialized()
        getNewsById(newsId)
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    //Унести в конвертер
    private fun onImageClicked(index: Int) {
        val currentState = screenState
        if (currentState is NewsDetailState.Loaded && currentState.news.images.isNotEmpty()) {
            appRouter.openImageViewer(
                imageUrls = currentState.news.images.map { it.url },
                initialPage = index
            )
        }
    }

    private fun getNewsById(id: Long) {
        launchToCoroutine(
            handler = errorHandler(
                tag = "News $id"
            ) { throwable ->
                updateState {
                    NewsDetailState.Error(throwable.toAppError())
                }
            }
        ) {
            val news = newsRepos.getNewsV2(id)

            updateState {
                NewsDetailState.Loaded(news)
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(newsId: Long): NewsDetailViewModel
    }
}