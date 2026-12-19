package com.egormelnikoff.schedulerutmiit.search.domain.use_case

import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.repos.SearchRepos
import com.egormelnikoff.schedulerutmiit.search.utils.SearchType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class SearchUseCase @Inject constructor(
    private val searchRepos: SearchRepos
) {
    // Унести в SearchRamCache
    private var cachedGroups: List<Group> = listOf()

    suspend operator fun invoke(
        searchParams: Pair<String, SearchType>
    ): SearchResult = withContext(Dispatchers.IO) {
        if (cachedGroups.isEmpty()) {
            searchRepos.getGroupsV2().let { groups ->
                cachedGroups = groups
            }
        }

        var groups: List<Group>? = null
        var people: List<PeopleItem>? = null

        if ((searchParams.second == SearchType.ALL || searchParams.second == SearchType.GROUPS) && cachedGroups.isNotEmpty()) {
            groups = cachedGroups.filterByQuery(searchParams.first)

        }

        if (searchParams.second == SearchType.ALL || searchParams.second == SearchType.PEOPLE) {
            people = searchRepos.getPeopleV2(searchParams.first)
        }

        return@withContext SearchResult(
            groups = groups,
            people = people
        )
    }

    fun List<Group>.filterByQuery(
        query: String
    ) = this.filter { group ->
        val cleanValue = group.name.filter { !it.isWhitespace() }
        val cleanQuery = query.filter { !it.isWhitespace() }

        cleanValue.contains(cleanQuery, ignoreCase = true)
    }
}