package com.egormelnikoff.schedulerutmiit.search.domain.use_case

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.paging.PagingPersonListSourceFactory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class GetPersonListUseCase @Inject constructor(
    private val pagingSourceFactory: PagingPersonListSourceFactory
) {
    operator fun invoke(
        deptId: Int,
        query: String,
        profOnly: Boolean
    ): Flow<PagingData<PeopleItem>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                pagingSourceFactory.create(
                    deptId = deptId,
                    query = query,
                    profOnly = profOnly
                )
            }
        ).flow
    }
}
