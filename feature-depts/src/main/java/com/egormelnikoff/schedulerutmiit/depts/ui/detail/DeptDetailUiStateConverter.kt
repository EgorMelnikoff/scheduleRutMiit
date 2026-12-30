package com.egormelnikoff.schedulerutmiit.depts.ui.detail

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.toVo
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptDetail
import com.egormelnikoff.schedulerutmiit.depts.domain.model.Phone
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.AboutSheetVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.ContactsVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.InfoVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.LeaderVo
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.PhoneVo
import javax.inject.Inject

internal class DeptDetailUiStateConverter @Inject constructor() {
    fun toUiState(state: DeptDetailState): DeptDetailUiState {
        return DeptDetailUiState(
            mode = state.mode.toVo(),
            info = state.deptDetail.getInfo(),
            leader = state.deptDetail?.getLeader(),
            contacts = state.deptDetail?.getContacts(),
            places = state.deptDetail?.places.orEmpty(),
            hasAboutInfo = !state.deptDetail?.about.isNullOrEmpty(),
            showContactsSheet = state.showContactsSheet,
            aboutSheet = if (state.showAboutSheet){
                state.deptDetail?.getAboutSheet()
            } else {
                null
            }
        )
    }

    private fun DeptDetail.getAboutSheet(): AboutSheetVo? {
        if (this.about.isNullOrEmpty()) return null

        return AboutSheetVo(
            items = this.about,
        )
    }

    private fun DeptDetail?.getInfo(): InfoVo {
        return InfoVo(
            name = this?.name.orEmpty(),
            abbreviation = this?.abbreviation,
            url = this?.url,
        )
    }

    private fun DeptDetail.getContacts(): ContactsVo? {
        if(emails.isEmpty() && phones.isEmpty()) return  null

        return ContactsVo(
            phones = phones.map { it.toVo() },
            emails = emails,
        )
    }

    private fun Phone.toVo(): PhoneVo {
        return PhoneVo(
            phone = phone,
            phoneDisplay = display
        )
    }

    private fun DeptDetail.getLeader(): LeaderVo? {
        if (this.leaderId == null) return  null

        return LeaderVo(
            fio = this.leaderFio.orEmpty(),
            picUrl = Endpoints.personImageUrl(personId = leaderId),
            id = this.leaderId
        )
    }

    private fun DeptDetailState.Mode.toVo(): DeptDetailUiState.Mode {
        return  when (this) {
            DeptDetailState.Mode.Content -> DeptDetailUiState.Mode.Content
            is DeptDetailState.Mode.Error -> DeptDetailUiState.Mode.Error(this.appError.toVo())
            DeptDetailState.Mode.Loading -> DeptDetailUiState.Mode.Loading
        }
    }
}