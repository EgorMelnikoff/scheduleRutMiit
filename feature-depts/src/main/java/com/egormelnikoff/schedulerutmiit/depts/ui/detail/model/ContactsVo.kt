package com.egormelnikoff.schedulerutmiit.depts.ui.detail.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class ContactsVo(
    val phones: List<PhoneVo>,
    val emails: List<String>,
)

