package com.egormelnikoff.schedulerutmiit.search.domain.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.repos.SearchRepos
import retrofit2.HttpException
import java.io.IOException

internal class PagingPersonListSource(
    private val searchRepos: SearchRepos,
    private val deptId: Int,
    private val query: String,
    private val profOnly: Boolean
) : PagingSource<Int, PeopleItem>() {

    override fun getRefreshKey(state: PagingState<Int, PeopleItem>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(
        params: LoadParams<Int>
    ): LoadResult<Int, PeopleItem> {
        return try {
            val currentPage = params.key ?: 0

            val people = searchRepos.getPeopleV2(
                query = query,
                profOnly = profOnly,
                deptId = deptId,
                page = currentPage,
                size = params.loadSize
            )

            LoadResult.Page(
                data = people,
                prevKey = if (currentPage == 0) null else currentPage - 1,
                nextKey = if (people.size < params.loadSize) null else currentPage + 1
            )
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        }
    }
}
