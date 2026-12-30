package com.egormelnikoff.schedulerutmiit.depts.data.local

import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class DeptRamCache @Inject constructor() {

    private var deptList: List<DeptShort> = emptyList()

    fun getDeptList(): List<DeptShort> = deptList

    fun saveDeptList(groups: List<DeptShort>) {
        this.deptList = groups
    }
}
