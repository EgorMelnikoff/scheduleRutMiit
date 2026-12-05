package com.egormelnikoff.schedulerutmiit.ui

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.settings.ui.SettingsScreen
import com.egormelnikoff.schedulerutmiit.core.settings.ui.SettingsState
import com.egormelnikoff.schedulerutmiit.core.settings.ui.SettingsViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.bottom_nav.AppBottonNavBarWidget
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailScreen
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.HiddenEventsScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.rename_schedule.RenameScheduleScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review.ReviewScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule.ScreenSchedule
import com.egormelnikoff.schedulerutmiit.news.ui.detail.NewsScreen
import com.egormelnikoff.schedulerutmiit.news.ui.list.NewsScreen
import com.egormelnikoff.schedulerutmiit.search.ui.SearchScreen
import com.egormelnikoff.schedulerutmiit.tasks.ui.add_task.AddTaskScreen
import com.egormelnikoff.schedulerutmiit.tasks.ui.edit_task.EditTaskScreen
import com.egormelnikoff.schedulerutmiit.tasks.ui.list.TasksScreen

@Composable
fun ScheduleRutMiitApp(
    settingsViewModel: SettingsViewModel,
    settingsState: SettingsState,
    appRouter: AppRouter,
) {
    Surface(
        color = AppTheme.colors.background
    ) {
        RootHost(
            pageHost = {
                PageHost(
                    settingsState = settingsState,
                    appRouter = appRouter,
                )
            },
            settingsState = settingsState,
            settingsViewModel = settingsViewModel,
            appRouter = appRouter,
        )
    }
}


@Composable
fun PageHost(
    appRouter: AppRouter,
    settingsState: SettingsState,
) {
    val newsLazyListState = rememberLazyStaggeredGridState()

    Scaffold(
        containerColor = AppTheme.colors.background,
        bottomBar = {
            AppBottonNavBarWidget()
        }
    ) { contentPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(
                    WindowInsets.safeDrawing.only(
                        WindowInsetsSides.Horizontal
                    )
                ),
            backStack = appRouter.pageBackStack,
            onBack = {
                appRouter.onBack()
            },
            transitionSpec = {
                fadeIn() togetherWith fadeOut()
            },
            popTransitionSpec = {
                fadeIn() togetherWith fadeOut()
            },
            predictivePopTransitionSpec = {
                fadeIn() togetherWith fadeOut()
            },
            entryProvider = entryProvider {
                entry<Route.Page.Review> {
                    ReviewScreen(
                        contentPadding = contentPadding,
                        appSettings = settingsState.appSettings
                    )
                }

                entry<Route.Page.Schedule> {
                    ScreenSchedule(
                        contentPadding = contentPadding,
                    )
                }

                entry<Route.Page.CurriculumList> {
                    CurriculumListScreen(
                        contentPadding = contentPadding,
                    )
                }

                entry<Route.Page.News> {
                    NewsScreen(
                        lazyListState = newsLazyListState,
                        contentPadding = contentPadding
                    )
                }
            }
        )
    }
}

@Composable
fun RootHost(
    pageHost: @Composable () -> Unit,
    appRouter: AppRouter,
    settingsViewModel: SettingsViewModel,
    settingsState: SettingsState
) {
    NavDisplay(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(
                WindowInsets.safeDrawing.only(
                    WindowInsetsSides.Horizontal
                )
            ),
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        backStack = appRouter.dialogBackStack,
        onBack = {
            appRouter.onBack()
        },
        transitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
        popTransitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
        predictivePopTransitionSpec = {
            when (it) {
                0 -> {
                    fadeIn() togetherWith slideOutHorizontally(targetOffsetX = { fullWidth -> fullWidth })
                }

                1 -> {
                    fadeIn() togetherWith slideOutHorizontally(targetOffsetX = { fullWidth -> -fullWidth })
                }

                else -> {
                    fadeIn() togetherWith fadeOut()
                }
            }
        },
        entryProvider = entryProvider {
            entry<Route.Dialog.Empty> {
                pageHost.invoke()
            }

            entry<Route.Dialog.Settings> {
                SettingsScreen(
                    state = settingsState,
                    onAction = { action ->
                        settingsViewModel.onAction(action)
                    },
                )
            }

            entry<Route.Dialog.EventDetail> { dialog ->
                EventScreen(
                    eventDetail = dialog,
                )
            }

            entry<Route.Dialog.NewsDetail> { dialog ->
                NewsScreen(
                    newsDetail = dialog
                )
            }

            entry<Route.Dialog.AddTask> {
                AddTaskScreen()
            }

            entry<Route.Dialog.TaskDetail> { dialog ->
                EditTaskScreen(
                    taskDetail = dialog
                )
            }

            entry<Route.Dialog.EditEvent> { editEventDialog ->
                AddEventScreen(
                    editEvent = editEventDialog
                )
            }

            entry<Route.Dialog.Search> {
                SearchScreen()
            }
            entry<Route.Dialog.TaskList> {
                TasksScreen()
            }
            entry<Route.Dialog.CurriculumDetail> { curriculumDetail ->
                CurriculumDetailScreen(curriculumDetail)
            }
            entry<Route.Dialog.AddSchedule> {
                AddScheduleScreen()
            }
            entry<Route.Dialog.RenameNamedSchedule> { renameDialog ->
                RenameScheduleScreen(
                    renameDialog
                )
            }
            entry<Route.Dialog.HiddenEventsList> { hiddenEventsDialog ->
                HiddenEventsScreen(
                    hiddenEventsDialog
                )
            }
        }
    )
}