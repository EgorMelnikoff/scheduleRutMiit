package com.egormelnikoff.schedulerutmiit.search.ui.person

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.core.ui.screen.error.toVo
import com.egormelnikoff.schedulerutmiit.search.domain.model.Person
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.AboutVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.PositionListVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.PositionVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.PracticeVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.ScientificVo
import javax.inject.Inject

internal class PersonScreenConverter @Inject constructor() {
    fun toUiState(state: PersonState): PersonUiState {
        return PersonUiState(
            personId = state.personId,
            mode = state.mode.toVo(),
            url = state.person?.profileUrl.orEmpty(),
            about = state.person?.let {
                getAboutVo(it)
            },
            scientific = state.person?.let {
                getScientificVo(it)
            },
            practice = state.person?.let {
                getPracticeVo(it)
            },
            positionList = state.person?.let {
                getPositionListVo(it)
            },
            disciplines = state.person?.discName,
            isProf = state.person?.isProf == true
        )
    }

    private fun getAboutVo(
        person: Person
    ): AboutVo {
        return AboutVo(
            fio = person.fio,
            photoUrl = person.photoUrl,
            photoSizedUrl = person.photoUrl?.let { url ->
                Endpoints.imageUrlWithHost(url, 300)
            },
            birthday = person.birthday
        )
    }

    private fun getScientificVo(
        person: Person
    ): ScientificVo? {
        if (person.scientificRank == null || person.scientificDegree == null) {
            return null
        }

        return ScientificVo(
            rank = person.scientificRank,
            degree = person.scientificDegree,
        )
    }

    private fun getPracticeVo(
        person: Person
    ): PracticeVo? {
        if (person.seniority == null || person.seniorityPps == null) {
            return null
        }

        return PracticeVo(
            practice = person.seniority,
            practicePps = person.seniorityPps,
        )
    }

    private fun getPositionListVo(
        person: Person
    ): PositionListVo? {
        if (person.postNames.isEmpty()) {
            return null
        }

        return PositionListVo(
            items = person.postNames.map {
                PositionVo(
                    dept = it.deptName,
                    deptId = it.deptId,
                    position = it.postName
                )
            },
        )
    }

    private fun PersonState.Mode.toVo(): PersonUiState.Mode {
        return when (this) {
            PersonState.Mode.Content -> PersonUiState.Mode.Content
            is PersonState.Mode.Error -> PersonUiState.Mode.Error(this.error.toVo())
            PersonState.Mode.Loading -> PersonUiState.Mode.Loading
        }
    }
}