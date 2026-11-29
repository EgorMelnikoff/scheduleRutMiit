package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.converters

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.entity.DescriptionEntity
import kotlinx.serialization.json.Json
import javax.inject.Inject

@ProvidedTypeConverter
internal class CurriculumConverters @Inject constructor(
    private val json: Json
) {
    @TypeConverter
    fun fromDescription(description: DescriptionEntity): String =
        json.encodeToString(description)

    @TypeConverter
    fun toDescription(value: String): DescriptionEntity =
        json.decodeFromString(value)
}
