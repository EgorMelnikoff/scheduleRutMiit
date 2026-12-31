package com.egormelnikoff.schedulerutmiit.depts.ui.list

import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.depts.domain.repos.DeptRepos
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
internal class DeptListViewModel @Inject constructor(
    private val deptRepos: DeptRepos,
    private val converter: DeptListUiStateConverter,
    private val appRouter: AppRouter
) : BaseViewModel<DeptListState, DeptListAction>(
    DeptListState()
) {
    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        onLoadList()
    }

    override fun onAction(action: DeptListAction) {
        when (action) {
            is DeptListAction.OnBackCLicked -> {
                appRouter.onBack()
            }

            is DeptListAction.OnExpandClicked -> {
                updateState {
                    toggle(action.name)
                }
            }

            is DeptListAction.OnParentExpandClicked -> {
                updateState {
                    toggleParent(action.id)
                }
            }

            is DeptListAction.OnDeptClicked -> {
                appRouter.navigateTo(Route.Dialog.DeptDetail(action.id))
            }

            DeptListAction.OnRetryClicked -> onLoadList()

            DeptListAction.OnFilterClicked -> {
                updateState {
                    copy(
                        filterSheetVisible = true,
                        draftSelectedGroupName = selectedGroupName
                    )
                }
            }

            DeptListAction.OnFilterDismissed -> {
                updateState {
                    copy(filterSheetVisible = false)
                }
            }

            is DeptListAction.OnFilterOptionClicked -> {
                updateState {
                    copy(
                        draftSelectedGroupName = if (action.groupName == draftSelectedGroupName) {
                            null
                        } else {
                            action.groupName
                        },
                    )
                }
            }

            DeptListAction.OnFilterApplyClicked -> {
                updateState {
                    copy(
                        selectedGroupName = draftSelectedGroupName,
                        filterSheetVisible = false
                    )
                }
            }
        }
    }

    private fun onLoadList() {
        launchToCoroutine(
            handler = errorHandler(
                tag = "Dept list"
            ) { throwable ->
                updateState {
                    toError(throwable.toAppError())
                }
            }
        ) {
            updateState {
                toLoading()
            }

            val deptList = deptRepos.getDeptList()

            updateState {
                toContent(
                    deptList = deptList
                )
            }
        }
    }
}