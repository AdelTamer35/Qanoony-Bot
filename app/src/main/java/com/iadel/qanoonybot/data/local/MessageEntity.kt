package com.iadel.qanoonybot.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDateTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: Uuid,
    @ColumnInfo(name = "content")
    val content: String,
    @ColumnInfo(name = "is_question")
    val isQuestion: Boolean,
    @ColumnInfo(name = "resources")
    val resources: List<ResourceEntity>,
    @ColumnInfo(name = "time")
    val time: LocalDateTime
)

@OptIn(ExperimentalUuidApi::class)
data class ResourceEntity(
    val id: Uuid,
    val title: String,
    val description: String
)