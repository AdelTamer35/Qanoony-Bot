package com.iadel.qanoonybot.domain.repository

import com.iadel.qanoonybot.domain.model.Message
import kotlinx.coroutines.flow.Flow
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface ChatRepository {
     fun getAllMessages(): Flow<List<Message>>
    @OptIn(ExperimentalUuidApi::class)
    suspend fun getMessageById(id: Uuid): Message
    suspend fun sendQuestion(question: String): Message
    suspend fun clearAllMessages()
}