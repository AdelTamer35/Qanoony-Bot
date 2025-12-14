package com.iadel.qanoonybot.data.repository

import com.iadel.qanoonybot.data.local.MessageDao
import com.iadel.qanoonybot.data.local.toDomain
import com.iadel.qanoonybot.data.local.toEntity
import com.iadel.qanoonybot.domain.model.Message
import com.iadel.qanoonybot.domain.model.Resource
import com.iadel.qanoonybot.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class ChatRepositoryImpl(
    private val messageDao: MessageDao
) : ChatRepository {

    override fun getAllMessages(): Flow<List<Message>> {
        return messageDao.getAllMessages().map { it.map { it.toDomain() } }
    }

    override suspend fun getMessageById(id: Uuid): Message {
        return messageDao.getMessageById(id.toString()).toDomain()
    }

    override suspend fun sendQuestion(question: String): Message {
        TODO("Not yet implemented")
    }

    override suspend fun clearAllMessages() {
        messageDao.clearAllMessages()
    }
}