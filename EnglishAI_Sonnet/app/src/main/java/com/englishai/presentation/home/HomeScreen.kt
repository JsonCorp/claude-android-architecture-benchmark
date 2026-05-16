package com.englishai.presentation.home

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.englishai.presentation.components.AIOrb
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.CardHiColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

private data class QuickAction(val emoji: String, val title: String, val sub: String, val key: String)

private val QUICK_ACTIONS = listOf(
    QuickAction("💬", "회화 시작", "AI와 대화", "chat"),
    QuickAction("🎤", "쉐도잉", "발음 연습", "shadow"),
    QuickAction("📝", "Daily TOEIC", "B1 맞춤 10문제", "toeic"),
    QuickAction("✏️", "영어 일기", "오늘의 글", "diary"),
    QuickAction("✨", "오늘 표현", "5문장", "phrases"),
)

private data class NavTab(val icon: String, val label: String)

private val BOTTOM_TABS = listOf(
    NavTab("⌂", "Home"),
    NavTab("◎", "Learn"),
    NavTab("◐", "Stats"),
    NavTab("○", "Me"),
)

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onOpenFeature: (String) -> Unit,
    onRestart: () -> Unit,
) {
    val profile by viewModel.userProfile.collectAsState()
    val name = profile.name.ifBlank { "Jay" }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .statusBarsPadding(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text("Good evening,", fontSize = 13.sp, color = TextSecondary)
                    Text("$name 👋", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextPrimary, letterSpacing = (-0.4).sp)
                }
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp)
                        .background(CardColor, CircleShape)
                        .border(1.dp, BorderColor, CircleShape),
                ) {
                    Text(
                        name.first().uppercaseChar().toString(),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextSecondary,
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .background(CardColor, RoundedCornerShape(14.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                    .padding(12.dp, 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color(0x1AA3FF3F), RoundedCornerShape(10.dp)),
                ) {
                    Text("🔥", fontSize = 16.sp)
                }
                Column {
                    Text(
                        buildAnnotatedString {
                            withStyle(SpanStyle(color = LimeColor)) { append("1") }
                            append("일 연속 — 오늘이 시작이에요")
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary,
                        letterSpacing = (-0.2).sp,
                    )
                    Text("오늘 15분만 채우면 streak 시작!", fontSize = 11.sp, color = TextTertiary)
                }
            }

            Spacer(Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .background(
                        Brush.verticalGradient(listOf(CardHiColor, CardColor)),
                        RoundedCornerShape(22.dp),
                    )
                    .border(1.dp, Color(0x1FFFFFFF), RoundedCornerShape(22.dp))
                    .padding(22.dp),
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        AIOrb(size = 32.dp, active = true)
                        Text("AI Coach · Today", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 1.sp)
                    }
                    Spacer(Modifier.height(14.dp))
                    Text(
                        buildAnnotatedString {
                            append("오늘은 ")
                            withStyle(SpanStyle(color = LimeColor)) { append("스탠드업 회의") }
                            append(" 표현을\n같이 연습해볼까요?")
                        },
                        fontSize = 19.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary,
                        lineHeight = 28.sp,
                        letterSpacing = (-0.3).sp,
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "\"Yesterday I worked on...\" 같은 어제 한 일을 자연스럽게 말하는 패턴이에요.",
                        fontSize = 13.sp,
                        color = TextSecondary,
                        lineHeight = 20.sp,
                    )
                    Spacer(Modifier.height(18.dp))
                    Box(
                        modifier = Modifier
                            .background(LimeColor, RoundedCornerShape(12.dp))
                            .clickable { onOpenFeature("chat") }
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                    ) {
                        Text("바로 시작 — 5분 →", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = BgColor, letterSpacing = (-0.1).sp)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text("QUICK START", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = TextTertiary, letterSpacing = 1.sp)
                Spacer(Modifier.height(10.dp))

                val chunked = QUICK_ACTIONS.chunked(2)
                chunked.forEachIndexed { rowIdx, rowItems ->
                    if (rowIdx > 0) Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        rowItems.forEach { action ->
                            QuickActionCard(
                                action = action,
                                onClick = { onOpenFeature(action.key) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .border(1.dp, BorderColor, RoundedCornerShape(12.dp))
                    .clickable {
                        viewModel.resetOnboarding()
                        onRestart()
                    }
                    .padding(0.dp, 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text("↺ 온보딩 처음부터 다시 보기", fontSize = 12.sp, color = TextTertiary, letterSpacing = 0.2.sp)
            }

            Spacer(Modifier.height(8.dp))
        }

        BottomNavBar()
    }
}

@Composable
private fun QuickActionCard(action: QuickAction, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(CardColor, RoundedCornerShape(16.dp))
            .border(1.dp, BorderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(14.dp, 14.dp, 14.dp, 16.dp),
    ) {
        Text(action.emoji, fontSize = 22.sp)
        Spacer(Modifier.height(10.dp))
        Text(action.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, letterSpacing = (-0.2).sp)
        Text(action.sub, fontSize = 11.sp, color = TextTertiary)
    }
}

@Composable
private fun BottomNavBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(0.dp))
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceAround,
    ) {
        BOTTOM_TABS.forEachIndexed { index, tab ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp),
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            ) {
                Text(tab.icon, fontSize = 18.sp, color = if (index == 0) LimeColor else TextTertiary)
                Text(tab.label, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = if (index == 0) LimeColor else TextTertiary, letterSpacing = 0.4.sp)
            }
        }
    }
}
