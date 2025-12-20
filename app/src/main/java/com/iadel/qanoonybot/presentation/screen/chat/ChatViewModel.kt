package com.iadel.qanoonybot.presentation.screen.chat

import com.iadel.qanoonybot.domain.NoDataFoundException
import com.iadel.qanoonybot.domain.NoInternetException
import com.iadel.qanoonybot.domain.model.Message
import com.iadel.qanoonybot.domain.repository.ChatRepository
import com.iadel.qanoonybot.presentation.base.BaseViewModel
import com.iadel.qanoonybot.presentation.base.ErrorState
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class ChatViewModel(
    private val chatRepository: ChatRepository
) : BaseViewModel<ChatScreenState, ChatEffect>(ChatScreenState()), ChatInteractionListener {

    init {
        loadMessages()
    }

    private fun loadMessages() {
        tryToCollect(
            onStart = { updateState { it.copy(isLoading = true) } },
            collect = { chatRepository.getAllMessages() },
            onCollect = ::onCollectMessagesSuccess,
            onError = ::onError
        )
    }

    override fun onInputMessageChanged(value: String) {
        updateState { it.copy(questionInput = value) }
    }

    override fun onSendQuestionClicked(question: String) {
        tryToExecute(
            onStart = { updateState { it.copy(questionInput = "") } },
            execute = { chatRepository.sendQuestion(question) },
            onSuccess = ::onSendQuestionSuccess,
            onError = ::onError
        )
    }

    override fun onDeleteChatClicked() {
        tryToExecute(
            execute = { chatRepository.clearAllMessages() },
            onSuccess = { updateState { it.copy(messages = emptyList()) } },
            onError = ::onError
        )
    }

    @OptIn(ExperimentalUuidApi::class)
    override fun onResourceClicked(resourceId: Uuid) {
        emitEffect(ChatEffect.NavigateToResourceDetails(resourceId))
    }

    private fun onCollectMessagesSuccess(messages: List<Message>) {
        updateState {
            it.copy(
                isLoading = false,
                errorState = null,
                messages = messages.toUi()
            )
        }
    }

    private fun onSendQuestionSuccess(message: Message) {
        val message = message.toUi()
        updateState {
            it.copy(
                messages = it.messages + message,
                errorState = null
            )
        }
    }

    private fun onError(throwable: Throwable) {
        when (throwable) {
            is NoInternetException -> updateState { it.copy(errorState = ErrorState.NoInternet) }
            is NoDataFoundException -> updateState { it.copy(errorState = ErrorState.NoDataFound) }
            else -> updateState { it.copy(errorState = ErrorState.UnknownError) }
        }
    }
}