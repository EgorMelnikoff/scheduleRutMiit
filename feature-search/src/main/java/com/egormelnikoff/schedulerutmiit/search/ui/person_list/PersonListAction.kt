package com.egormelnikoff.schedulerutmiit.search.ui.person_list

internal sealed interface PersonListAction {
    data object OnBackClicked : PersonListAction
    data object OnFilterClicked : PersonListAction
    data object OnFilterSheetDismiss : PersonListAction
    data class OnQueryChanged(
        val query: String
    ) : PersonListAction

    data class OnPersonClicked(
        val personId: Int
    ) : PersonListAction

    //data class OnNavigateSchedule(val refreshArgs: RefreshArgs) : PersonListAction

    data class OnProfOnlyChanged(
        val profOnly: Boolean
    ) : PersonListAction
}
