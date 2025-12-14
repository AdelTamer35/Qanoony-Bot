package com.iadel.qanoonybot.domain.model

import kotlinx.datetime.LocalDateTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
data class Message(
    val id: Uuid,
    val content: String,
    val isQuestion: Boolean,
    val resources: List<Resource>,
    val time: LocalDateTime
)

@OptIn(ExperimentalUuidApi::class)
data class Resource(
    val id: Uuid,
    val title: String,
    val description: String
)