package com.egormelnikoff.schedulerutmiit.search.ui.person.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class AboutVo(
    val fio: String,
    val photoUrl: String?,
    val birthday: String?
)