package com.iadel.qanoonybot.presentation.screen.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.iadel.qanoonybot.presentation.screen.chat.components.ChatHeader
import com.iadel.qanoonybot.presentation.screen.chat.components.ChatInputBar
import com.iadel.qanoonybot.presentation.screen.chat.components.ChatList
import com.iadel.qanoonybot.presentation.screen.chat.components.Scaffold
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalUuidApi::class)
@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = koinViewModel(),
    onNavigateToResourceDetails: (String) -> Unit = {}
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


    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ChatEffect.NavigateToResourceDetails -> {
                    onNavigateToResourceDetails(effect.resourceId.toString())
                }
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

@OptIn(ExperimentalUuidApi::class)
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
                onResourceClick = interactionListener::onResourceClicked,
                modifier = modifier
            )
        }
    }
}

