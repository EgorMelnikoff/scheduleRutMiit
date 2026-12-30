package com.egormelnikoff.schedulerutmiit.search.ui.person

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.AppErrorVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.AboutVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.PositionListVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.PracticeVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.ScientificVo

@Immutable
internal data class PersonUiState(
    val personId: Int,
    val mode: Mode,
    val url: String,
    val about: AboutVo?,
    val positionList: PositionListVo?,
    val scientific: ScientificVo?,
    val practice: PracticeVo?,
    val disciplines: List<String>?,
    val isProf: Boolean
) {
    sealed interface Mode {
        data object Loading : Mode
        data class Error(
            val appError: AppErrorVo
        ) : Mode

        data object Content : Mode
    }
}