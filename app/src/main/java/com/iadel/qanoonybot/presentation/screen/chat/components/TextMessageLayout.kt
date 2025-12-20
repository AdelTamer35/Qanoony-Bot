package com.iadel.qanoonybot.presentation.screen.chat.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iadel.qanoonybot.R
import com.iadel.qanoonybot.presentation.BrandColor
import com.iadel.qanoonybot.presentation.PrimaryColor
import com.iadel.qanoonybot.presentation.ShadeTertiaryColor
import com.iadel.qanoonybot.presentation.SystemColor
import com.iadel.qanoonybot.presentation.Typography
import com.iadel.qanoonybot.presentation.screen.chat.MessageStatus

@Composable
fun TextMessageLayout(
    message: String,
    isMine: Boolean,
    messageTime: String,
    messageStatus: MessageStatus,
    modifier: Modifier = Modifier,

    ) {
    val messageAlignment = if (isMine) Alignment.End else Alignment.Start // TODO: is mine
    val messageInfoAlignment = if (isMine) Alignment.Start else Alignment.End

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = if (isMine) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = messageAlignment
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!isMine) { // TODO: show only when message is from bot
                    Box(
                        modifier = Modifier
                            .align(Alignment.Bottom)
                            .clip(CircleShape)
                            .background(BrandColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.robot),
                            contentDescription = "Robot Logo",
                            modifier = Modifier
                                .padding(8.dp)
                                .size(32.dp),
                        )
                    }
                }

                MessageContent(
                    message = message,
                    isMine = isMine
                )
            }

            MessageInfo(
                messageTime = messageTime,
                isMine = isMine,
                messageStatus = messageStatus,
                modifier = Modifier.align(messageInfoAlignment)
            )
        }
    }
}

@Composable
fun MessageContent(
    message: String,
    isMine: Boolean,
    modifier: Modifier = Modifier
) {
    val messageBackground =
        if (isMine) Color(0xFFDEE2E6)// TODO: is mine
        else SystemColor

    val textColor = if (isMine) Color.Black else Color.White


    val messageShape = if (isMine) // TODO: is mine
        RoundedCornerShape(
            topStart = 12.dp,
            topEnd = 12.dp,
            bottomStart = 12.dp,
            bottomEnd = 2.dp
        )
    else {
        // TODO: provide spacing system and font style
        RoundedCornerShape(
            topStart = 12.dp,
            topEnd = 12.dp,
            bottomStart = 2.dp,
            bottomEnd = 12.dp
        )
    }

    Box(
        modifier = modifier
            .clip(messageShape)
            .background(color = messageBackground, shape = messageShape)
            .padding(
                horizontal = 8.dp,
                vertical = 4.dp
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            modifier = Modifier.padding(2.dp),
            text = message,
            color = textColor,
            style = Typography.bodyLarge
        )
    }
}

@Composable
fun MessageInfo(
    messageTime: String,
    messageStatus: MessageStatus,
    isMine: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = messageTime,
            color = ShadeTertiaryColor,
            style = Typography.labelLarge
        )

        if (isMine) {
            when (messageStatus) {
                MessageStatus.LOADING -> {
                    DotsProgressIndicator(
                        numberOfDots = 3,
                        colors = listOf(
                            BrandColor,
                            PrimaryColor,
                            SystemColor,
                            ShadeTertiaryColor
                        )
                    )
                }

                MessageStatus.SENT -> {
                    Icon(
                        painter = painterResource(R.drawable.ic_check),
                        contentDescription = "Sent",
                        tint = BrandColor,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun TextMessageLayoutPreview() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextMessageLayout(
            message = "Hello, how are you?",
            isMine = true,
            messageTime = "10:00 AM",
            messageStatus = MessageStatus.SENT
        )

        TextMessageLayout(
            message = "I'm fine, thank you. How about you?",
            isMine = false,
            messageTime = "10:05 AM",
            messageStatus = MessageStatus.LOADING
        )
    }

}