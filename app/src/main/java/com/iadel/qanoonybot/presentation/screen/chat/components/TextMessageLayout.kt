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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.iadel.qanoonybot.R
import com.iadel.qanoonybot.presentation.BrandColor
import com.iadel.qanoonybot.presentation.SystemColor
import com.iadel.qanoonybot.presentation.Typography
import com.iadel.qanoonybot.presentation.screen.chat.MessageStatus
import com.iadel.qanoonybot.presentation.screen.chat.ResourceUiState
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@Composable
fun TextMessageLayout(
    message: String,
    isMine: Boolean,
    messageTime: String,
    messageStatus: MessageStatus,
    resources: List<ResourceUiState>,
    onResourceClick: (Uuid) -> Unit,
    modifier: Modifier = Modifier,
) {
    val messageAlignment = if (isMine) Alignment.End else Alignment.Start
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
                if (!isMine) {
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

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MessageContent(
                        message = message,
                        isMine = isMine
                    )

                    if (resources.isNotEmpty() && !isMine) {
                        ResourcesList(
                            resources = resources,
                            onResourceClick = onResourceClick
                        )
                    }
                }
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
    val messageBackground = if (isMine) Color(0xFFDEE2E6) else SystemColor
    val textColor = if (isMine) Color.Black else Color.White

    val messageShape = if (isMine)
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