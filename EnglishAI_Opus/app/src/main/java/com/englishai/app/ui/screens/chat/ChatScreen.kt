package com.englishai.app.ui.screens.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishai.app.domain.model.ChatMessage
import com.englishai.app.ui.components.AIOrb
import com.englishai.app.ui.components.FeatureTopBar
import com.englishai.app.ui.components.Pill
import com.englishai.app.ui.theme.AppColors

@Composable
fun ChatScreen(
    onBack: () -> Unit,
    viewModel: ChatViewModel = hiltViewModel(),
) {
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        FeatureTopBar(
            title = "Daily Standup",
            sub = "B1 · 업무 회화 · 5분",
            onBack = onBack,
            right = {
                Pill(
                    text = "● LIVE",
                    color = AppColors.Lime,
                    background = AppColors.Lime.copy(alpha = 0.1f),
                    borderColor = Color.Transparent,
                )
            },
        )

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            items(messages, key = { it.id }) { msg -> MessageRow(msg) }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.Bg)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.Card)
                    .border(1.dp, AppColors.Border, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp),
                contentAlignment = Alignment.CenterStart,
            ) {
                if (input.isEmpty()) {
                    Text(
                        "Type in English...",
                        color = AppColors.TextTertiary,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                BasicTextField(
                    value = input,
                    onValueChange = { input = it },
                    textStyle = TextStyle(color = AppColors.TextPrimary, fontSize = 14.sp),
                    cursorBrush = SolidColor(AppColors.Lime),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            Spacer(Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.Lime)
                    .clickable {
                        if (input.isNotBlank()) {
                            viewModel.send(input.trim())
                            input = ""
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.Send,
                    contentDescription = "보내기",
                    tint = AppColors.Bg,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun MessageRow(msg: ChatMessage) {
    val isUser = msg.who == ChatMessage.Sender.USER
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom,
    ) {
        if (!isUser) {
            AIOrb(size = 26.dp)
            Spacer(Modifier.width(8.dp))
        }
        Column(horizontalAlignment = if (isUser) Alignment.End else Alignment.Start) {
            Bubble(text = msg.text, isUser = isUser)
            if (msg.ko != null && !isUser) {
                Spacer(Modifier.height(4.dp))
                Text(
                    msg.ko,
                    color = AppColors.TextTertiary,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            if (msg.correction != null) {
                Spacer(Modifier.height(4.dp))
                CorrectionCard(
                    fixed = msg.correction.fixed,
                    note = msg.correction.note,
                )
            }
        }
    }
}

@Composable
private fun Bubble(text: String, isUser: Boolean) {
    val bg = if (isUser) AppColors.Lime else AppColors.Card
    val fg = if (isUser) AppColors.Bg else AppColors.TextPrimary
    Box(
        modifier = Modifier
            .clip(
                RoundedCornerShape(
                    topStart = 18.dp,
                    topEnd = 18.dp,
                    bottomStart = if (isUser) 18.dp else 6.dp,
                    bottomEnd = if (isUser) 6.dp else 18.dp,
                ),
            )
            .background(bg)
            .padding(horizontal = 14.dp, vertical = 10.dp),
    ) {
        Text(
            text,
            color = fg,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = if (isUser) FontWeight.SemiBold else FontWeight.Normal,
            ),
        )
    }
}

@Composable
private fun CorrectionCard(fixed: String, note: String) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(AppColors.Lime.copy(alpha = 0.06f))
            .border(1.dp, AppColors.Lime.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(AppColors.Lime)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                "MORE NATURAL",
                color = AppColors.Lime,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(fixed, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(4.dp))
        Text(note, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
    }
}
