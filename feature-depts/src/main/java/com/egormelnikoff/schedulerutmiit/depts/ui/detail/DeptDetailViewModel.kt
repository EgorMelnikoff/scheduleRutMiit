package com.egormelnikoff.schedulerutmiit.depts.ui.detail

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.domain.AppRepos
import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.depts.domain.repos.DeptRepos
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch


@HiltViewModel(
    assistedFactory = DeptDetailViewModel.Factory::class
)
internal class DeptDetailViewModel @AssistedInject constructor(
    private val appRouter: AppRouter,
    private val appRepos: AppRepos,
    private val deptRepos: DeptRepos,
    private val converter: DeptDetailUiStateConverter,
    @Assisted
    private val deptId: Int
) : BaseViewModel<DeptDetailState, DeptDetailAction>(
    DeptDetailState()
) {
    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        loadDetail()
    }

    private fun loadDetail() {
        launchToCoroutine(
            handler = errorHandler(
                tag = "Load dept $deptId"
            ) { throwable ->
                updateState {
                    toError(throwable.toAppError())
                }
            }
        ) {
            updateState { toLoading() }

            val dept = deptRepos.getDeptDetail(deptId)

            updateState {
                toContent(
                    deptDetail = dept
                )
            }
        }

    }

    override fun onAction(action: DeptDetailAction) {
        when (action) {
            DeptDetailAction.OnBackClicked -> onBackClicked()

            DeptDetailAction.OnReloadClicked -> loadDetail()
            is DeptDetailAction.OnUrlClicked -> onUrlClicked(action.url)
            is DeptDetailAction.OnCopyClicked -> onCopyText(action.text)
            is DeptDetailAction.OnEmailClicked -> onEmailClicked(action.email, action.subject)
            is DeptDetailAction.OnPhoneClicked -> onPhoneClicked(action.phone)
            is DeptDetailAction.OnPersonClicked -> onPersonClicked(action.personId)
            is DeptDetailAction.OnMoreClicked -> onMoreClicked()
            is DeptDetailAction.OnSheetDismiss -> onDismissClicked()
            DeptDetailAction.OnPersonListClicked -> onPersonListClicked()
            DeptDetailAction.OnContactsClicked -> onContactsClicked()
            is DeptDetailAction.OnAddressClicked -> onAddressClicked(action.address)
        }
    }

    private fun onPersonClicked(personId: Int) {
        appRouter.navigateTo(Route.Dialog.Person(personId))
    }

    private fun onPersonListClicked() {
        appRouter.navigateTo(
            Route.Dialog.PersonList(
                deptId = deptId,
                deptName = screenState.deptDetail?.abbreviation
            )
        )
    }

    private fun onMoreClicked() {
        updateState {
            showAboutSheet()
        }
    }

    private fun onAddressClicked(address: String) {
        appRepos.goToMap(address)
    }

    private fun onContactsClicked() {
        updateState {
            showContactsSheet()
        }
    }

    private fun onDismissClicked() {
        updateState {
            hideSheets()
        }
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onUrlClicked(url: String) {
        appRouter.launchUrl(url)
    }

    private fun onCopyText(text: String) {
        viewModelScope.launch {
            appRepos.copyText(text)
        }
    }

    private fun onPhoneClicked(phone: String) {
        appRepos.dialPhone(phone)
    }

    private fun onEmailClicked(email: String, subject: String) {
        appRepos.sendEmail(email, subject)
    }

    @AssistedFactory
    interface Factory {
        fun create(deptId: Int): DeptDetailViewModel
    }

}