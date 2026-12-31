package com.egormelnikoff.schedulerutmiit.search.domain.paging

import com.egormelnikoff.schedulerutmiit.search.domain.repos.SearchRepos
import javax.inject.Inject

internal class PagingPersonListSourceFactory @Inject constructor(
    private val searchRepos: SearchRepos
) {
    fun create(
        deptId: Int,
        query: String,
    ): PagingPersonListSource {
        return PagingPersonListSource(
            searchRepos = searchRepos,
            deptId = deptId,
            query = query,
        )
    }
}
