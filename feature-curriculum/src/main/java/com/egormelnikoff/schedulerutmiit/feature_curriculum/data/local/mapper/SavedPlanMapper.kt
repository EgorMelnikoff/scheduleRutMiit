package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.mapper

import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.entity.DescriptionEntity
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.entity.SavedPlanEntity
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Description
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan

internal fun SavedPlanEntity.toDomain() = Plan(
    idEduPlan = idEduPlan,
    kodSpec = kodSpec,
    profileDisplay = profileDisplay,
    nameSpec = nameSpec,
    ktName = ktName,
    description = description.toDomain(),
    year = year
)

internal fun Plan.toEntity() = SavedPlanEntity(
    idEduPlan = idEduPlan,
    kodSpec = kodSpec,
    profileDisplay = profileDisplay,
    nameSpec = nameSpec,
    ktName = ktName,
    description = description.toEntity(),
    year = year
)

internal fun DescriptionEntity.toDomain() = Description(text, url, hint)

internal fun Description.toEntity() = DescriptionEntity(text, url, hint)
