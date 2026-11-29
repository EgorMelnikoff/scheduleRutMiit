package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.entity.SavedPlanEntity
import kotlinx.coroutines.flow.Flow

@Dao
internal interface SavedPlanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(plan: SavedPlanEntity)

    @Query("DELETE FROM SavedPlan WHERE idEduPlan = :planId")
    suspend fun deleteById(planId: Long)

    @Query("SELECT * FROM SavedPlan")
    fun observeAll(): Flow<List<SavedPlanEntity>>
}
