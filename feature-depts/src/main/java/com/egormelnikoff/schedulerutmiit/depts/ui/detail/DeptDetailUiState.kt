package com.egormelnikoff.schedulerutmiit.depts.ui.detail

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.screen.error.AppErrorVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.AboutSheetVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.ContactsVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.InfoVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.LeaderVo

@Immutable
internal data class DeptDetailUiState(
    val mode: Mode,
    val info: InfoVo,
    val leader: LeaderVo?,
    val places: List<String>,
    val contacts: ContactsVo?,
    val showContactsSheet: Boolean,
    val hasAboutInfo: Boolean,
    val aboutSheet: AboutSheetVo?
) {
    sealed interface Mode {
        data object Loading : Mode
        data class Error(
            val appError: AppErrorVo
        ) : Mode
        data object Content : Mode
    }
}