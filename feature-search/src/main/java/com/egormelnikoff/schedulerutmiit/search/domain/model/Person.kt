package com.egormelnikoff.schedulerutmiit.search.domain.model

internal data class Person(
    val fio: String,
    val profileUrl: String,
    val photoUrl: String?,
    val scientificRank: String?,
    val scientificDegree: String?,
    val discName: List<String>,
    val seniority: String?,
    val seniorityPps: String?,
    val levelEducation: String?,
    val birthday: String?,
    val postNames: List<PostName>,
    val isProf: Boolean
)