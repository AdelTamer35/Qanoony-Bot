package com.iadel.qanoonybot.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.iadel.qanoonybot.data.local.entity.RelatedResourcesEntity
import com.iadel.qanoonybot.data.local.entity.ResourceEntity
import kotlinx.datetime.LocalDateTime

class Converters {

    private val gson = Gson()

    @TypeConverter
    fun fromLocalDateTime(dateTime: LocalDateTime): String = dateTime.toString()

    @TypeConverter
    fun toLocalDateTime(dateTimeString: String): LocalDateTime =
        LocalDateTime.parse(dateTimeString)

    @TypeConverter
    fun fromResourceList(resources: List<ResourceEntity>): String {
        val type = object : TypeToken<List<ResourceEntity>>() {}.type
        return gson.toJson(resources, type)
    }

    @TypeConverter
    fun toResourceList(json: String): List<ResourceEntity> {
        if (json.isBlank()) return emptyList()
        val type = object : TypeToken<List<ResourceEntity>>() {}.type
        return gson.fromJson(json, type)
    }

    @TypeConverter
    fun fromRelatedResourceList(list: List<RelatedResourcesEntity>): String {
        val type = object : TypeToken<List<RelatedResourcesEntity>>() {}.type
        return gson.toJson(list, type)
    }

    @TypeConverter
    fun toRelatedResourceList(json: String): List<RelatedResourcesEntity> {
        if (json.isBlank()) return emptyList()
        val type = object : TypeToken<List<RelatedResourcesEntity>>() {}.type
        return gson.fromJson(json, type)
    }
}