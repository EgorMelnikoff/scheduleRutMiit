package com.egormelnikoff.schedulerutmiit.depts.ui.detail

internal sealed interface DeptDetailAction {
    data object OnBackClicked : DeptDetailAction
    data object OnReloadClicked : DeptDetailAction
    data class OnAddressClicked(val address: String) : DeptDetailAction
    data class OnUrlClicked(val url: String) : DeptDetailAction
    data class OnCopyClicked(val text: String) : DeptDetailAction
    data class OnPhoneClicked(val phone: String) : DeptDetailAction
    data class OnEmailClicked(val email: String, val subject: String) : DeptDetailAction
    data class OnPersonClicked(val personId: Int) : DeptDetailAction
    data object OnMoreClicked : DeptDetailAction
    data object OnContactsClicked : DeptDetailAction
    data object OnPersonListClicked : DeptDetailAction
    data object OnSheetDismiss : DeptDetailAction
}