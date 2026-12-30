package com.egormelnikoff.schedulerutmiit.search.ui.person_list

import androidx.compose.runtime.Immutable
import androidx.paging.PagingData
import com.egormelnikoff.schedulerutmiit.search.ui.common.model.SearchItemVo
import kotlinx.coroutines.flow.Flow

@Immutable
internal data class PersonListUiState(
    val deptId: Int,
    val deptName: String?,
    val query: String,
    val profOnly: Boolean,
    val isFilterSheetVisible: Boolean,
    val people: Flow<PagingData<SearchItemVo>>?
)
