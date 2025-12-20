package com.iadel.qanoonybot.presentation.screen.chat.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.iadel.qanoonybot.R
import com.iadel.qanoonybot.presentation.BrandColor
import com.iadel.qanoonybot.presentation.PrimaryColor
import com.iadel.qanoonybot.presentation.ShadeTertiaryColor
import com.iadel.qanoonybot.presentation.SystemColor
import com.iadel.qanoonybot.presentation.Typography
import com.iadel.qanoonybot.presentation.screen.chat.MessageStatus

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