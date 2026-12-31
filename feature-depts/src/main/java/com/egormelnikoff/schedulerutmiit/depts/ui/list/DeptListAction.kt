package com.egormelnikoff.schedulerutmiit.depts.ui.list

internal interface DeptListAction {
    data object OnBackCLicked : DeptListAction
    data class OnExpandClicked(
        val name: String
    ) : DeptListAction

    data class OnParentExpandClicked(
        val id: Int
    ) : DeptListAction

    data object OnRetryClicked : DeptListAction
    data class OnDeptClicked(
        val id: Int
    ) : DeptListAction

    data object OnFilterClicked : DeptListAction
    data object OnFilterDismissed : DeptListAction

    data class OnFilterOptionClicked(
        val groupName: String?
    ) : DeptListAction

    data object OnFilterApplyClicked : DeptListAction
}
