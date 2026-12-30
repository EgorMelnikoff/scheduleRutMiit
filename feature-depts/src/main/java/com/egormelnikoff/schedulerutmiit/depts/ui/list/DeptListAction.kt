package com.egormelnikoff.schedulerutmiit.depts.ui.list

internal interface DeptListAction {
    data object OnBackCLicked : DeptListAction
    data class OnExpandClicked(
        val name: String
    ) : DeptListAction

    data object OnRetryClicked : DeptListAction
    data class OnDeptClicked(
        val id: Int
    ) : DeptListAction
}