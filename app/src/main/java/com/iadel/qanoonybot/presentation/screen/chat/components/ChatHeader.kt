package com.iadel.qanoonybot.presentation.screen.chat.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.iadel.qanoonybot.R
import com.iadel.qanoonybot.presentation.PrimaryColor

@Composable
fun ChatHeader(
    onDeleteClick : () -> Unit
) {
    AppBar(
        title = "Qanoony Bot",
        titleColor = Color.White,
        leadingContent = {
            Image(
                painter = painterResource(R.drawable.robot),
                contentDescription = "Robot Logo",
                modifier = Modifier.size(48.dp)
            )
        },
        trailingContent = {
            AppBarOptionContainer(
                modifier = Modifier.size(48.dp),
                onClick = onDeleteClick
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_delete),
                    contentDescription = "Delete",
                    tint = Color.White
                )
            }
        },
        modifier = Modifier.background(PrimaryColor)
    )
}

@Composable
@Preview
fun ChatHeaderPreview() {
    ChatHeader({})
}