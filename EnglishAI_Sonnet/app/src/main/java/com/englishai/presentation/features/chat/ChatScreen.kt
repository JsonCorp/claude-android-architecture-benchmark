package com.englishai.presentation.features.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.englishai.domain.model.ChatMessage
import com.englishai.domain.model.MessageSender
import com.englishai.presentation.components.AIOrb
import com.englishai.presentation.components.FeatureTopBar
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

@Composable
fun ChatScreen(onBack: () -> Unit, viewModel: ChatViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(state.visibleMessages.size) {
        if (state.visibleMessages.isNotEmpty()) {
            listState.animateScrollToItem(state.visibleMessages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .imePadding(),
    ) {
        FeatureTopBar(
            title = "Daily Standup",
            sub = "B1 · 업무 회화 · 5분",
            onBack = onBack,
            trailing = {
                Row(
                    modifier = Modifier
                        .background(Color(0x1AA3FF3F), RoundedCornerShape(999.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Box(modifier = Modifier.size(6.dp).background(LimeColor, androidx.compose.foundation.shape.CircleShape))
                    Text("LIVE", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 0.4.sp)
                }
            },
        )

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            items(state.visibleMessages) { message ->
                ChatBubble(message = message)
            }
        }

        if (state.showSuggestions) {
            LazyRow(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                items(listOf("I'll review a PR", "Working on a new feature", "I have a meeting")) { suggestion ->
                    Box(
                        modifier = Modifier
                            .background(CardColor, RoundedCornerShape(999.dp))
                            .border(1.dp, BorderColor, RoundedCornerShape(999.dp))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Text(suggestion, fontSize = 12.sp, color = TextSecondary)
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(0.dp))
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            IconButton(
                onClick = {},
                modifier = Modifier
                    .size(40.dp)
                    .background(CardColor, RoundedCornerShape(12.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(12.dp)),
            ) {
                Icon(Icons.Default.Mic, contentDescription = "voice", tint = TextSecondary, modifier = Modifier.size(18.dp))
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(40.dp)
                    .background(CardColor, RoundedCornerShape(12.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BasicTextField(
                    value = state.inputText,
                    onValueChange = viewModel::setInput,
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(color = TextPrimary, fontSize = 14.sp),
                    cursorBrush = SolidColor(TextPrimary),
                    singleLine = true,
                    decorationBox = { inner ->
                        Box {
                            if (state.inputText.isEmpty()) {
                                Text("Type in English...", fontSize = 14.sp, color = TextTertiary)
                            }
                            inner()
                        }
                    },
                )
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .background(LimeColor, RoundedCornerShape(12.dp))
                    .border(0.dp, Color.Transparent, RoundedCornerShape(12.dp))
                    .then(Modifier.then(Modifier.padding(0.dp))),
            ) {
                androidx.compose.material3.IconButton(onClick = viewModel::sendOrAdvance, modifier = Modifier.size(40.dp)) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(BgColor, androidx.compose.foundation.shape.CircleShape)
                            .border(2.dp, BgColor, androidx.compose.foundation.shape.CircleShape),
                    )
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessage) {
    val isAI = message.sender == MessageSender.AI
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isAI) Arrangement.Start else Arrangement.End,
        verticalAlignment = Alignment.Bottom,
    ) {
        if (isAI) {
            AIOrb(size = 26.dp)
            Spacer(Modifier.width(8.dp))
        }

        Column(
            modifier = Modifier.widthIn(max = 300.dp),
            horizontalAlignment = if (isAI) Alignment.Start else Alignment.End,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Box(
                modifier = Modifier
                    .background(
                        if (isAI) CardColor else LimeColor,
                        if (isAI) RoundedCornerShape(18.dp, 18.dp, 18.dp, 6.dp)
                        else RoundedCornerShape(18.dp, 18.dp, 6.dp, 18.dp),
                    )
                    .then(
                        if (isAI) Modifier.border(1.dp, BorderColor, RoundedCornerShape(18.dp, 18.dp, 18.dp, 6.dp))
                        else Modifier,
                    )
                    .padding(horizontal = 14.dp, vertical = 10.dp),
            ) {
                Text(
                    message.text,
                    fontSize = 15.sp,
                    color = if (isAI) TextPrimary else BgColor,
                    fontWeight = if (isAI) FontWeight.Normal else FontWeight.SemiBold,
                    lineHeight = 22.sp,
                    letterSpacing = (-0.1).sp,
                )
            }

            if (isAI && message.translation != null) {
                Text(message.translation, fontSize = 11.sp, color = TextTertiary, modifier = Modifier.padding(start = 4.dp))
            }

            if (message.correction != null) {
                Column(
                    modifier = Modifier
                        .background(Color(0x0FA3FF3F), RoundedCornerShape(14.dp))
                        .border(1.dp, Color(0x33A3FF3F), RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text("▲", fontSize = 10.sp, color = LimeColor)
                        Text("MORE NATURAL", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = LimeColor, letterSpacing = 0.8.sp)
                    }
                    Text(message.correction.fixed, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = TextPrimary, letterSpacing = (-0.1).sp)
                    Text(message.correction.note, fontSize = 12.sp, color = TextSecondary, lineHeight = 18.sp)
                }
            }
        }
    }
}
