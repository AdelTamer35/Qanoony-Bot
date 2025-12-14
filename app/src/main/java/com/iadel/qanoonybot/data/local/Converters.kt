package com.iadel.qanoonybot.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.datetime.LocalDateTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class Converters {

    private val gson = Gson()

    @TypeConverter
    fun fromUuid(uuid: Uuid): String = uuid.toString()

    @TypeConverter
    fun toUuid(uuidString: String): Uuid = Uuid.parse(uuidString)

    @TypeConverter
    fun fromLocalDateTime(dateTime: LocalDateTime): String = dateTime.toString()

    @TypeConverter
    fun toLocalDateTime(dateTimeString: String): LocalDateTime =
        LocalDateTime.parse(dateTimeString)

    @TypeConverter
    fun fromResourceList(resources: List<ResourceEntity>): String {
        return gson.toJson(resources)
    }

    @TypeConverter
    fun toResourceList(resourcesJson: String): List<ResourceEntity> {
        val type = object : TypeToken<List<ResourceEntity>>() {}.type
        return gson.fromJson(resourcesJson, type)
    }
}