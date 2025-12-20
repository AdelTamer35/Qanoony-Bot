package com.iadel.qanoonybot.presentation.screen.chat.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.iadel.qanoonybot.R
import com.iadel.qanoonybot.presentation.PrimaryColor
import com.iadel.qanoonybot.presentation.Typography

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ChatInputBar(
    userInput: String,
    onTextChange: (String) -> Unit,
    onSendButtonClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .dropShadow(
                shape = RectangleShape, shadow = Shadow(
                    radius = 8.dp,
                    spread = 0.dp,
                    color = Color.Black.copy(alpha = .06f),
                    offset = DpOffset(0.dp, 2.dp),
                    blendMode = BlendMode.SrcOver
                )
            )
            .background(Color(0xFFF2F4F7))
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Row(
            modifier = Modifier
                .background(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF2F4F7)
                )
                .defaultMinSize(minHeight = 48.dp)
                .weight(1f),
            verticalAlignment = Alignment.Bottom
        ) {
            TextField(
                value = userInput,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text(
                        text = "Type your message here...",
                        color = Color.Gray,
                        style = Typography.labelLarge
                    )
                },
                minLines = 1,
                maxLines = 4,
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,

                    focusedIndicatorColor = Color.Transparent,   // ✅ remove underline
                    unfocusedIndicatorColor = Color.Transparent, // ✅ remove underline
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent,

                    cursorColor = PrimaryColor,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray
                )
            )

            AnimatedVisibility(
                visible = userInput.isNotBlank(),
                enter = slideInHorizontally(
                    initialOffsetX = { fullWidth -> fullWidth * 2 },
                    animationSpec = tween(400)
                ),
                exit = slideOutHorizontally(
                    targetOffsetX = { fullWidth -> fullWidth * 2 },
                    animationSpec = tween(400)
                ),
                modifier = Modifier.padding(vertical = 14.dp, horizontal = 12.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_send),
                    contentDescription = null,
                    tint = PrimaryColor,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable(
                            onClick = { onSendButtonClick(userInput) }, indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                        )
                )
            }
        }
    }
}


@Composable
@Preview
fun ChatInputBarPreview() {
    var userInput = ""
    ChatInputBar(
        userInput = userInput,
        onTextChange = {
            userInput = it
        },
        onSendButtonClick = {}
    )
}