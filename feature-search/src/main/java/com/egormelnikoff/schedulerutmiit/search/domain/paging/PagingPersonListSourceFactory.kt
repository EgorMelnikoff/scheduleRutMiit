package com.egormelnikoff.schedulerutmiit.search.domain.paging

import com.egormelnikoff.schedulerutmiit.search.domain.repos.SearchRepos
import javax.inject.Inject

internal class PagingPersonListSourceFactory @Inject constructor(
    private val searchRepos: SearchRepos
) {
    fun create(
        deptId: Int,
        query: String,
        profOnly: Boolean
    ): PagingPersonListSource {
        return PagingPersonListSource(
            searchRepos = searchRepos,
            deptId = deptId,
            query = query,
            profOnly = profOnly
        )
    }
}
