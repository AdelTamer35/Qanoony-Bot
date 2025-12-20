package com.iadel.qanoonybot.presentation.screen.chat

import com.iadel.qanoonybot.presentation.base.ErrorState
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class ChatScreenState(
    val messages: List<TextMessageUiState> = emptyList(),
    val isLoading: Boolean = false,
    val questionInput: String = "",
    val errorState: ErrorState? = null
)

@OptIn(ExperimentalUuidApi::class)
data class TextMessageUiState(
    val id: Uuid = Uuid.random(),
    val message: String = "",
    val isMine: Boolean = true,
    val messageTime: LocalDateTime = LocalDateTime.now(),
    val messageStatus: MessageStatus = MessageStatus.LOADING
)

enum class MessageStatus {
    LOADING,
    SENT,
}

@OptIn(ExperimentalTime::class)
fun LocalDateTime.Companion.now(timeZone: TimeZone = TimeZone.currentSystemDefault()): LocalDateTime {
    return Clock.System.now().toLocalDateTime(timeZone)
}

// ✅ Extension function to subtract time periods
@OptIn(ExperimentalTime::class)
fun LocalDateTime.minus(period: kotlinx.datetime.DateTimePeriod): LocalDateTime {
    val instant = this.toInstant(TimeZone.currentSystemDefault())
    val newInstant = instant.minus(period, TimeZone.currentSystemDefault())
    return newInstant.toLocalDateTime(TimeZone.currentSystemDefault())
}