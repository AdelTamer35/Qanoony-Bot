package com.iadel.qanoonybot.presentation.screen.chat

import com.iadel.qanoonybot.domain.model.Message
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
fun Message.toUi(): TextMessageUiState {
    return TextMessageUiState(
        id = id,
        message = content,
        isMine = isQuestion,
        messageTime = time,
        messageStatus = MessageStatus.SENT,
    )
}

fun List<Message>.toUi(): List<TextMessageUiState> {
    return map { it.toUi() }
}