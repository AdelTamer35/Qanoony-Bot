package com.iadel.qanoonybot.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDateTime

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "content")
    val content: String,
    @ColumnInfo(name = "is_question")
    val isQuestion: Boolean,
    @ColumnInfo(name = "resources")
    val resources: List<ResourceEntity>,
    @ColumnInfo(name = "time")
    val time: LocalDateTime
)

data class ResourceEntity(
    val id: String,
    val title: String,
    val content: String,
    val type: String,
    val relatedResources: List<RelatedResourcesEntity>
)

data class RelatedResourcesEntity(
    val id: String,
    val title: String,
    val type: String
)