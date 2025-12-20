package com.iadel.qanoonybot.presentation.screen.chat.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iadel.qanoonybot.R
import com.iadel.qanoonybot.presentation.Typography


@Composable
fun EmptyChatHistory(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ChatHistoryLogo()
        Text(
            text = "There are no previous messages!, and this is a great opportunity to start with a new inquiry",
            color = Color.Black,
            style = Typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )
        Text(
            text = "Always remember: He who knows the law has power. How can I help you today?",
            modifier = Modifier.padding(top = 2.dp),
            textAlign = TextAlign.Center,
            color = Color.Black,
            style = Typography.bodyMedium
        )
    }
}

@Composable
private fun ChatHistoryLogo() {
    Image(
        painter = painterResource(R.drawable.chat_history),
        contentDescription = "Chat History Logo",
        modifier = Modifier.size(250.dp)
    )
}

@Preview
@Composable
fun EmptyChatHistoryPreview() {
    EmptyChatHistory()
}