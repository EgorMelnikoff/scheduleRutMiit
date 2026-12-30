package com.egormelnikoff.schedulerutmiit.search.domain.repos

import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.model.Person
import com.egormelnikoff.schedulerutmiit.search.domain.model.SearchQuery
import kotlinx.coroutines.flow.Flow

internal interface SearchRepos {
    suspend fun saveToHistory(searchQuery: SearchQuery)
    fun observeHistory(): Flow<List<SearchQuery>>
    suspend fun clearHistory()
    suspend fun deleteQueryById(queryId: Long)
    suspend fun getGroupsV2(needDataFromApi: Boolean = false): List<Group>
    suspend fun getPeopleV2(
        query: String = "",
        profOnly: Boolean = true,
        deptId: Int = 37,
        page: Int = 0,
        size: Int = 20
    ): List<PeopleItem>
    suspend fun getPersonV2(id: Int): Person
}