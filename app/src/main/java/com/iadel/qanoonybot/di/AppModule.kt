package com.iadel.qanoonybot.di

import com.iadel.qanoonybot.data.local.AppDatabase
import com.iadel.qanoonybot.data.repository.ChatRepositoryImpl
import com.iadel.qanoonybot.domain.repository.ChatRepository
import com.iadel.qanoonybot.presentation.screen.chat.ChatViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { AppDatabase.getDatabase(androidContext()) }
    single { get<AppDatabase>().messageDao() }
    single<ChatRepository> { ChatRepositoryImpl(messageDao = get()) }
    viewModel { ChatViewModel(chatRepository = get()) }
}