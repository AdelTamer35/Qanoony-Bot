package com.iadel.qanoonybot.presentation.screen.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.iadel.qanoonybot.presentation.screen.chat.components.ChatHeader
import com.iadel.qanoonybot.presentation.screen.chat.components.ChatInputBar
import com.iadel.qanoonybot.presentation.screen.chat.components.EmptyChatHistory
import com.iadel.qanoonybot.presentation.screen.chat.components.Scaffold
import com.iadel.qanoonybot.presentation.screen.chat.components.TextMessageLayout
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDateTime
import org.koin.compose.viewmodel.koinViewModel
import kotlin.uuid.ExperimentalUuidApi

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val chatListState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(state.messages.size) {
        if (state.messages.isNotEmpty()) {
            coroutineScope.launch {
                chatListState.animateScrollToItem(state.messages.size - 1)
            }
        }
    }

    ChatContent(
        state = state,
        chatListState = chatListState,
        interactionListener = viewModel,
        modifier = modifier
    )
}

@Composable
private fun ChatContent(
    state: ChatScreenState,
    chatListState: LazyListState,
    interactionListener: ChatInteractionListener,
    modifier: Modifier
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        contentAlignment = Alignment.Center
    ) {
        Scaffold(
            topBar = { ChatHeader(onDeleteClick = interactionListener::onDeleteChatClicked) },
            bottomBar = {
                ChatInputBar(
                    userInput = state.questionInput,
                    onTextChange = interactionListener::onInputMessageChanged,
                    onSendButtonClick = interactionListener::onSendQuestionClicked
                )
            }
        ) {
            ChatList(
                chatListState = chatListState,
                messages = state.messages,
                modifier = modifier
            )
        }
    }
}

@Composable
@OptIn(ExperimentalUuidApi::class)
private fun ChatList(
    chatListState: LazyListState,
    messages: List<TextMessageUiState>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        state = chatListState,
        reverseLayout = false,  // ✅ Latest messages at bottom
        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)  // ✅ Space between messages
    ) {

        if (messages.isEmpty()) {
            item {
                EmptyChatHistory(modifier = Modifier.padding(top = 32.dp))
            }
        }

        itemsIndexed(
            items = messages,
            key = { _, message -> message.id.toString() }  // ✅ Correct key usage
        ) { index, message ->
            TextMessageLayout(
                message = message.message,
                isMine = message.isMine,
                messageTime = formatMessageTime(message.messageTime),
                messageStatus = message.messageStatus
            )
        }
    }
}

// ✅ Helper function to format time
@Composable
private fun formatMessageTime(dateTime: LocalDateTime): String {
    return "${dateTime.hour.toString().padStart(2, '0')}:${
        dateTime.minute.toString().padStart(2, '0')
    }"
}