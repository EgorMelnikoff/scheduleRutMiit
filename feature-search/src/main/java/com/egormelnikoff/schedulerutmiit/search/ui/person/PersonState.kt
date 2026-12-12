package com.egormelnikoff.schedulerutmiit.search.ui.person

import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
import com.egormelnikoff.schedulerutmiit.search.domain.model.Person

internal data class PersonState(
    val personId: Int = 0,
    val person: Person? = null,
    val mode: Mode = Mode.Loading
) {
    fun toLoading() = copy(
        mode = Mode.Loading
    )

    fun toError(error: AppError) = copy(
        mode = Mode.Error(error)
    )

    fun toContent(
        personId: Int,
        person: Person
    ) = copy(
        personId = personId,
        person = person,
        mode = Mode.Content
    )

    sealed interface Mode {
        data object Loading : Mode
        data object Content : Mode
        data class Error(
            val error: AppError
        ) : Mode
    }
}