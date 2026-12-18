package com.egormelnikoff.schedulerutmiit.news.data.repos

import com.egormelnikoff.schedulerutmiit.news.data.remote.NewsRemote
import com.egormelnikoff.schedulerutmiit.news.domain.model.News
import com.egormelnikoff.schedulerutmiit.news.domain.repos.NewsRepos
import javax.inject.Inject

internal class NewsReposImpl @Inject constructor(
    private val newsRemote: NewsRemote
) : NewsRepos {
    override suspend fun getNewsListV2(pageSize: Int, page: Int) =
        newsRemote.getNewsListV2(pageSize, page)

    override suspend fun getNewsV2(id: Long): News =
        newsRemote.getNewsV2(id)
}