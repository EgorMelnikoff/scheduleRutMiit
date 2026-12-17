package com.egormelnikoff.schedulerutmiit.search.data.repos

import com.egormelnikoff.schedulerutmiit.search.data.local.SearchLocal
import com.egormelnikoff.schedulerutmiit.search.data.remote.SearchRemote
import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.model.Person
import com.egormelnikoff.schedulerutmiit.search.domain.model.SearchQuery
import com.egormelnikoff.schedulerutmiit.search.domain.repos.SearchRepos
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class SearchReposImpl @Inject constructor(
    private val searchLocal: SearchLocal,
    private val searchRemote: SearchRemote
) : SearchRepos {
    override suspend fun saveToHistory(searchQuery: SearchQuery) {
        searchLocal.insert(searchQuery)
    }

    override fun observeHistory(): Flow<List<SearchQuery>> = searchLocal.observeAll()

    override suspend fun clearHistory() {
        searchLocal.deleteAll()
    }

    override suspend fun deleteQueryById(queryId: Long) {
        searchLocal.deleteById(queryId)
    }

    override suspend fun getGroupsV2(): List<Group> {
        return searchRemote.getGroupsV2()
    }

    override suspend fun getPeopleV2(query: String): List<PeopleItem> {
        return searchRemote.getPeopleV2(query)
    }

    override suspend fun getPersonV2(id: Int): Person {
        return searchRemote.getPersonV2(id)
    }
}