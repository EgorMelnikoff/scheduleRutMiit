package com.egormelnikoff.schedulerutmiit.search.ui.person.model

import javax.annotation.concurrent.Immutable

@Immutable
internal data class PracticeVo(
    val practice: String?,
    val practicePps: String?
)