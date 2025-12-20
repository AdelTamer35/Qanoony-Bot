package com.iadel.qanoonybot.domain.model

import com.iadel.qanoonybot.domain.enum.Type
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
data class Resource(
    val id: Uuid,
    val title: String,
    val content: String,
    val type: Type,
    val relatedResources: List<RelatedResources>
)