package com.iadel.qanoonybot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.iadel.qanoonybot.presentation.QanoonyBotTheme
import com.iadel.qanoonybot.presentation.screen.chat.ChatScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QanoonyBotTheme {
                ChatScreen()
            }
        }
    }
}