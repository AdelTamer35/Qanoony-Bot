package com.iadel.qanoonybot.presentation.screen.chat

import com.iadel.qanoonybot.domain.model.Message
import com.iadel.qanoonybot.domain.model.Resource
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun Message.toUi(): TextMessageUiState {
    return TextMessageUiState(
        id = id,
        message = content,
        isMine = isQuestion,
        resources = resources.map { it.toUi() },
        messageTime = time,
        messageStatus = MessageStatus.SENT,
    )
}

@OptIn(ExperimentalUuidApi::class)
fun Resource.toUi(): ResourceUiState {
    return ResourceUiState(
        id = id,
        title = title,
        type = type
    )
}

fun List<Message>.toUi(): List<TextMessageUiState> {
    return map { it.toUi() }
}