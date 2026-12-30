package com.egormelnikoff.schedulerutmiit.search.data.repos

import com.egormelnikoff.schedulerutmiit.search.data.local.SearchLocal
import com.egormelnikoff.schedulerutmiit.search.data.local.SearchRamCache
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
    private val searchRemote: SearchRemote,
    private val searchRamCache: SearchRamCache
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

    override suspend fun getGroupsV2(needDataFromApi: Boolean): List<Group> {
        val cachedGroups = searchRamCache.getGroups()

        if (cachedGroups.isNotEmpty() && !needDataFromApi) {
            return cachedGroups
        }

        return searchRemote.getGroupsV2().also { groups ->
            searchRamCache.saveGroups(groups)
        }
    }

    override suspend fun getPeopleV2(
        query: String,
        profOnly: Boolean,
        deptId: Int,
        page: Int,
        size: Int,
    ): List<PeopleItem> {
        return searchRemote.getPeopleV2(
            query = query,
            profOnly = profOnly,
            deptId = deptId,
            page = page,
            size = size
        )
    }

    override suspend fun getPersonV2(id: Int): Person {
        return searchRemote.getPersonV2(id)
    }
}