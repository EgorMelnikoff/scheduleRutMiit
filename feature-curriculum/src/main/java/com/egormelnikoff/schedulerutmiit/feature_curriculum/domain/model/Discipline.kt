package com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model

internal data class Discipline(
    val name: String,
    val kafedra: Cathedra?,
    val itemGroups: List<ItemGroup>
)
