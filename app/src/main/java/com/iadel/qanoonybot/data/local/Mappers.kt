package com.iadel.qanoonybot.data.local

import com.iadel.qanoonybot.domain.model.Message
import com.iadel.qanoonybot.domain.model.Resource
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun MessageEntity.toDomain(): Message {
    return Message(
        id = Uuid.parse(id),
        content = content,
        isQuestion = isQuestion,
        resources = resources.map { it.toDomain() },
        time = time
    )
}

@OptIn(ExperimentalUuidApi::class)
fun Message.toEntity(): MessageEntity {
    return MessageEntity(
        id = id.toString(),
        content = content,
        isQuestion = isQuestion,
        resources = resources.map { it.toEntity() },
        time = time
    )
}

@OptIn(ExperimentalUuidApi::class)
fun ResourceEntity.toDomain(): Resource {
    return Resource(
        id = Uuid.parse(id),
        title = title,
        description = description
    )
}

@OptIn(ExperimentalUuidApi::class)
fun Resource.toEntity(): ResourceEntity {
    return ResourceEntity(
        id = id.toString(),
        title = title,
        description = description
    )
}