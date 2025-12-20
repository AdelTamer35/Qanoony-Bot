package com.iadel.qanoonybot.presentation.screen.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iadel.qanoonybot.R
import com.iadel.qanoonybot.domain.enum.Type
import com.iadel.qanoonybot.presentation.PrimaryColor
import com.iadel.qanoonybot.presentation.screen.chat.ResourceUiState
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@Composable
fun ResourceCard(
    resource: ResourceUiState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Title
                Text(
                    text = resource.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1F2937),
                    lineHeight = 18.sp
                )

                // Type badge
                TypeBadge(type = resource.type)
            }

            // Arrow icon
            Icon(
                painter = painterResource(R.drawable.ic_arrow_forward),
                contentDescription = "Open resource",
                tint = PrimaryColor,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun TypeBadge(type: Type) {
    val (text, backgroundColor, textColor) = when (type) {
        Type.ARTICLE -> Triple("مقال", Color(0xFFDCFCE7), Color(0xFF166534))
        Type.TERM -> Triple("مصطلح", Color(0xFFDEEDFF), Color(0xFF1E40AF))
    }

    Text(
        text = text,
        fontSize = 10.sp,
        fontWeight = FontWeight.Medium,
        color = textColor,
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 6.dp, vertical = 2.dp)
    )
}

@OptIn(ExperimentalUuidApi::class)
@Preview(showBackground = true)
@Composable
fun ResourceCardPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ResourceCard(
            resource = ResourceUiState(
                id = Uuid.random(),
                title = "القانون المدني المصري - المواد 89-145",
                type = Type.ARTICLE
            ),
            onClick = {}
        )

        ResourceCard(
            resource = ResourceUiState(
                id = Uuid.random(),
                title = "عقد البيع",
                type = Type.TERM
            ),
            onClick = {}
        )
    }
}