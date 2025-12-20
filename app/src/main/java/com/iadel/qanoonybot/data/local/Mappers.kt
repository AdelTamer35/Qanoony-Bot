package com.iadel.qanoonybot.data.local

import com.iadel.qanoonybot.data.local.entity.MessageEntity
import com.iadel.qanoonybot.data.local.entity.RelatedResourcesEntity
import com.iadel.qanoonybot.data.local.entity.ResourceEntity
import com.iadel.qanoonybot.domain.enum.Type
import com.iadel.qanoonybot.domain.model.Message
import com.iadel.qanoonybot.domain.model.RelatedResources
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
        content = content,
        type = if (type == ARTICLE) Type.ARTICLE else Type.TERM,
        relatedResources = relatedResources.map { it.toDomain() }
    )
}

@OptIn(ExperimentalUuidApi::class)
fun Resource.toEntity(): ResourceEntity {
    return ResourceEntity(
        id = id.toString(),
        title = title,
        content = content,
        type = type.name,
        relatedResources = relatedResources.map { it.toEntity() }
    )
}

@OptIn(ExperimentalUuidApi::class)
fun RelatedResourcesEntity.toDomain(): RelatedResources {
    return RelatedResources(
        id = Uuid.parse(id),
        title = title,
        type = if (type == ARTICLE) Type.ARTICLE else Type.TERM
    )
}

@OptIn(ExperimentalUuidApi::class)
fun RelatedResources.toEntity(): RelatedResourcesEntity {
    return RelatedResourcesEntity(
        id = id.toString(),
        title = title,
        type = type.name
    )
}

private const val ARTICLE = "article"