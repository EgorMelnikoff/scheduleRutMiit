package com.egormelnikoff.schedulerutmiit.search.ui.person.model

import javax.annotation.concurrent.Immutable

@Immutable
internal data class ScientificVo(
    val rank: String,
    val degree: String
)