package com.egormelnikoff.schedulerutmiit.search.data.remote

import com.egormelnikoff.schedulerutmiit.search.data.remote.mapper.toDomain
import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.model.Person
import javax.inject.Inject

internal class SearchRemote @Inject constructor(
    private val searchApi: SearchApi,
) {
    suspend fun getGroupsV2(): List<Group> {
        val groups = searchApi.getGroups()
        return groups.map { it.toDomain() }
    }

    suspend fun getPeopleV2(
        query: String,
        profOnly: Boolean,
        deptId: Int,
        page: Int,
        size: Int,
    ): List<PeopleItem> {
        val people = searchApi.getPeople(
            name = query,
            profOnly = profOnly,
            dept = deptId,
            num = page,
            chunk = size
        )
        return people.simplePersons.map { it.toDomain() }
    }

    suspend fun getPersonV2(id: Int): Person {
        val people = searchApi.getPerson(
            id = id
        )
        return people.first().toDomain()
    }
}