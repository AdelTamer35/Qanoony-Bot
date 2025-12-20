package com.iadel.qanoonybot.presentation.screen.chat.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.iadel.qanoonybot.presentation.screen.chat.TextMessageUiState
import kotlinx.datetime.LocalDateTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Composable
@OptIn(ExperimentalUuidApi::class)
fun ChatList(
    chatListState: LazyListState,
    messages: List<TextMessageUiState>,
    onResourceClick: (Uuid) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        state = chatListState,
        reverseLayout = false,
        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        if (messages.isEmpty()) {
            item {
                EmptyChatHistory(modifier = Modifier.padding(top = 32.dp))
            }
        }

        itemsIndexed(
            items = messages,
            key = { _, message -> message.id.toString() }
        ) { _, message ->
            TextMessageLayout(
                message = message.message,
                isMine = message.isMine,
                resources = message.resources,
                onResourceClick = onResourceClick,
                messageTime = formatMessageTime(message.messageTime),
                messageStatus = message.messageStatus
            )
        }
    }
}

@Composable
private fun formatMessageTime(dateTime: LocalDateTime): String {
    return "${dateTime.hour.toString().padStart(2, '0')}:${
        dateTime.minute.toString().padStart(2, '0')
    }"
}