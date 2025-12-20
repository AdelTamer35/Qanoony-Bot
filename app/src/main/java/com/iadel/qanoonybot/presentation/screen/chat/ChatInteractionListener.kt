package com.iadel.qanoonybot.presentation.screen.chat

interface ChatInteractionListener {
    fun onInputMessageChanged(value: String)
    fun onSendQuestionClicked(question: String)
    fun onDeleteChatClicked()
}