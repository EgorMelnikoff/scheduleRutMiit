package com.egormelnikoff.schedulerutmiit.core.ui.widget.bottom_nav

import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.settings.api.domain.CheckLatestReleaseUseCase
import com.egormelnikoff.schedulerutmiit.core.settings.api.repos.SettingsRepos
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppNavBarViewModel @Inject constructor(
    private val appRouter: AppRouter,
    private val settingsRepos: SettingsRepos,
    private val checkLatestReleaseUseCase: CheckLatestReleaseUseCase,
) : BaseViewModel<AppNavBarState, AppNavBarAction>(AppNavBarState()) {

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        viewModelScope.launch {
            val updatesAvailable = checkLatestReleaseUseCase()

            updateState {
                copy(
                    updatesAvailable = updatesAvailable
                )
            }
        }

        settingsRepos.observeThemePreferences().onEach { themePreferences ->
            updateState {
                copy(
                    theme = themePreferences.theme,
                )
            }
        }
            .launchIn(viewModelScope)

        snapshotFlow { appRouter.lastPage() }
            .distinctUntilChanged()
            .onEach { page ->
                updateState {
                    copy(currentPage = page)
                }
            }
            .launchIn(viewModelScope)
    }

    override fun onAction(action: AppNavBarAction) {
        when (action) {
            is AppNavBarAction.OnNavigatePage -> {
                onNavigatePage(action.page)
            }
        }
    }

    private fun onNavigatePage(page: Route.Page) {
        if (page == screenState.currentPage) {

        } else {
            appRouter.navigateTo(page)
        }
    }
}