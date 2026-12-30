package com.egormelnikoff.schedulerutmiit.search.ui.person_list

import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.search.domain.use_case.GetPersonListUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel(
    assistedFactory = PersonListViewModel.Factory::class
)
internal class PersonListViewModel @AssistedInject constructor(
    converter: PersonListUiStateConverter,
    private val getPersonListUseCase: GetPersonListUseCase,
    private val appRouter: AppRouter,
    @Assisted
    private val deptId: Int,
    @Assisted
    private val deptName: String?
) : BaseViewModel<PersonListState, PersonListAction>(PersonListState()) {

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onAction(action: PersonListAction) {
        when (action) {
            is PersonListAction.OnBackClicked -> onBackClicked()
            is PersonListAction.OnQueryChanged -> onQueryChanged(action.query)
            is PersonListAction.OnProfOnlyChanged -> onProfOnlyChanged(action.profOnly)
            is PersonListAction.OnPersonClicked -> onPersonClicked(action.personId)
            PersonListAction.OnFilterClicked -> updateState { setFilterSheet(true) }
            PersonListAction.OnFilterSheetDismiss -> updateState { setFilterSheet(false) }
        }
    }

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        updateState {
            initState(
                deptId = this@PersonListViewModel.deptId,
                deptName = this@PersonListViewModel.deptName
            )
        }

        getPersonList(deptId)
    }

    private fun getPersonList(deptId: Int) {
        val people = state
            .map {
                Triple(
                    first = it.query,
                    second = it.profOnly,
                    third = it.deptId
                )
            }
            .debounce(300.milliseconds)
            .distinctUntilChanged()
            .flatMapLatest { params ->
                getPersonListUseCase(
                    deptId = deptId,
                    query = params.first,
                    profOnly = params.second
                )
            }
            .cachedIn(viewModelScope)

        updateState {
            toContent(
                deptId = deptId,
                people = people
            )
        }
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onPersonClicked(personId: Int) {
        appRouter.navigateTo(Route.Dialog.Person(personId))
    }

    private fun onQueryChanged(query: String) {
        updateState {
            copy(query = query)
        }
    }

    private fun onProfOnlyChanged(profOnly: Boolean) {
        updateState {
            setFilter(profOnly)
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(deptId: Int, deptName: String?): PersonListViewModel
    }
}
