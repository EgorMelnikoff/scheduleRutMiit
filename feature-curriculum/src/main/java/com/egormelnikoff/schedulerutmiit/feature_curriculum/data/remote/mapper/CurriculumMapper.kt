package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.mapper

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.CathedraDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.DescriptionDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.DisciplineDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.ItemDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.ItemGroupDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.LecturerDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.PlanDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.SemesterDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Cathedra
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Description
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Discipline
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Item
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.ItemGroup
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Semester

internal fun PlanDto.toDomain(): Plan = Plan(
    idEduPlan = idEduPlan ?: 0L,
    kodSpec = kodSpec,
    nameSpec = nameSpec,
    ktName = ktName,
    profileDisplay = profileDisplay,
    description = description.toDomain(),
    year = YEAR_REGEX.find(description.text)?.value?.toIntOrNull()
)

internal fun DescriptionDto.toDomain() = Description(
    text = text,
    url = url?.let {
        Endpoints.urlWithHost(it)
    },
    hint = hint
)


private val YEAR_REGEX = Regex("""\b(19|20)\d{2}\b""")

internal fun SemesterDto.toDomain(): Semester = Semester(
    name = name,
    number = number,
    disciplines = disciplines?.map { it.toDomain() }.orEmpty()
)

internal fun DisciplineDto.toDomain(): Discipline = Discipline(
    name = name,
    kafedra = kafedra?.toDomain(),
    itemGroups = itemGroups?.map { it.toDomain() }.orEmpty()
)

internal fun CathedraDto.toDomain(): Cathedra = Cathedra(
    text = text,
    url = url,
    deptId = url.substringAfterLast("/").toIntOrNull()
)

internal fun ItemGroupDto.toDomain(): ItemGroup = ItemGroup(
    name = name,
    items = items?.map { it.toDomain() }.orEmpty()
)

internal fun ItemDto.toDomain(): Item = Item(
    name = name,
    hours = hours
)

internal fun LecturerDto.toDomain(): Lecturer = Lecturer(
    id = id,
    fio = fio,
    photoUrl = photoUrl?.let {
        Endpoints.imageUrlWithHost(it, width = 50)
    },
    subjects = discName
        ?.split(";")
        ?.map { it.trim() }
        ?.filter { it.isNotBlank() }
        .orEmpty()
)
