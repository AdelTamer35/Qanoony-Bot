package com.iadel.qanoonybot.presentation.screen.chat

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface ChatInteractionListener {
    fun onInputMessageChanged(value: String)
    fun onSendQuestionClicked(question: String)
    fun onDeleteChatClicked()
    @OptIn(ExperimentalUuidApi::class)
    fun onResourceClicked(resourceId: Uuid)
}