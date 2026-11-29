package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.converters.CurriculumConverters
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.entity.SavedPlanEntity

@Database(
    entities = [
        SavedPlanEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(CurriculumConverters::class)
internal abstract class CurriculumDatabase : RoomDatabase() {
    abstract fun savedPlanDao(): SavedPlanDao

    companion object {
        @Volatile
        private var INSTANCE: CurriculumDatabase? = null

        fun getDatabase(context: Context, converters: CurriculumConverters): CurriculumDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CurriculumDatabase::class.java,
                    "curriculum"
                )
                    .addTypeConverter(converters)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
