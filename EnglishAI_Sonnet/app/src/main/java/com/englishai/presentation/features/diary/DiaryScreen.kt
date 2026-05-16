package com.englishai.presentation.features.diary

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.presentation.components.AIOrb
import com.englishai.presentation.components.FeatureTopBar
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.OrangeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

@Composable
fun DiaryScreen(onBack: () -> Unit) {
    var text by remember {
        mutableStateOf("Today I had a long meeting with the design team. We discuss about new onboarding flow for almost two hours. I felt little tired but it was productive.")
    }
    var analyzed by remember { mutableStateOf(true) }
    val wordCount = text.trim().split("\\s+".toRegex()).filter { it.isNotEmpty() }.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        FeatureTopBar(
            title = "영어 일기",
            sub = "2026년 5월 15일 · 금요일",
            onBack = onBack,
            trailing = {
                Text("$wordCount words", fontSize = 11.sp, color = TextTertiary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
            },
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            BasicTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                textStyle = TextStyle(
                    color = TextPrimary,
                    fontSize = 15.sp,
                    lineHeight = 25.sp,
                    letterSpacing = (-0.1).sp,
                ),
                cursorBrush = SolidColor(TextPrimary),
                decorationBox = { inner ->
                    Box {
                        if (text.isEmpty()) {
                            Text("오늘 있었던 일을 영어로 적어보세요.", fontSize = 15.sp, color = TextTertiary)
                        }
                        inner()
                    }
                },
            )

            if (analyzed) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(BorderColor),
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    AIOrb(size = 22.dp)
                    Text("AI ANALYSIS", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 1.sp)
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardColor, RoundedCornerShape(14.dp))
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(14.dp)
                                .background(Color(0x22FF9B5A), RoundedCornerShape(4.dp)),
                        ) {
                            Box(modifier = Modifier.size(4.dp).background(OrangeColor, androidx.compose.foundation.shape.CircleShape))
                        }
                        Text("GRAMMAR · 2개 발견", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = OrangeColor, letterSpacing = 0.6.sp)
                    }
                    Text(
                        buildAnnotatedString {
                            withStyle(SpanStyle(color = OrangeColor, textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough)) { append("discuss about") }
                            withStyle(SpanStyle(color = TextSecondary)) { append(" → ") }
                            withStyle(SpanStyle(color = LimeColor, fontWeight = FontWeight.SemiBold)) { append("discussed") }
                        },
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                    )
                    Text("\"discuss\"는 타동사라 about이 안 들어가요. 그리고 과거 시제로!", fontSize = 12.sp, color = TextSecondary, lineHeight = 18.sp)
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardColor, RoundedCornerShape(14.dp))
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(14.dp)
                                .background(Color(0x22A3FF3F), RoundedCornerShape(4.dp)),
                        ) {
                            Text("✦", fontSize = 8.sp, color = LimeColor)
                        }
                        Text("NATIVE EXPRESSION", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 0.6.sp)
                    }
                    Text(
                        buildAnnotatedString {
                            withStyle(SpanStyle(color = TextSecondary)) { append("\"I felt little tired\"") }
                            withStyle(SpanStyle(color = TextTertiary)) { append(" → ") }
                            withStyle(SpanStyle(color = TextPrimary, fontWeight = FontWeight.SemiBold)) { append("\"I felt a bit drained\"") }
                        },
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                    )
                    Text("회의 후 피곤한 느낌엔 \"drained\"가 더 자연스러워요.", fontSize = 12.sp, color = TextSecondary, lineHeight = 18.sp)
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0x0AA3FF3F), RoundedCornerShape(14.dp))
                        .border(1.dp, Color(0x33A3FF3F), RoundedCornerShape(14.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text("오늘의 배움", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 0.6.sp)
                    Text("discuss + 목적어 (about ❌)", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, letterSpacing = (-0.2).sp)
                    Text("내일 회화 카드에서 한 번 더 만나볼게요.", fontSize = 12.sp, color = TextSecondary, lineHeight = 18.sp)
                }
            }
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(50.dp)
                .background(LimeColor, RoundedCornerShape(14.dp)),
        ) {
            Text(
                if (analyzed) "저장하기" else "AI에게 분석 요청",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = BgColor,
            )
        }
    }
}
