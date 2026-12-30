package com.egormelnikoff.schedulerutmiit.search.data.local

import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class SearchRamCache @Inject constructor() {

    private var groups: List<Group> = emptyList()

    fun getGroups(): List<Group> = groups

    fun saveGroups(groups: List<Group>) {
        this.groups = groups
    }
}
