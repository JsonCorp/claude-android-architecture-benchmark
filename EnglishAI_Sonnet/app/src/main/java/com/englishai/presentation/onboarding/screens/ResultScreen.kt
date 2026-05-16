package com.englishai.presentation.onboarding.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.englishai.presentation.components.AIOrb
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.components.OnboardingTopBar
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

@Composable
fun ResultScreen(name: String, onFinish: () -> Unit) {
    val displayName = name.ifBlank { "Jay" }

    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingTopBar(step = 8, total = 8)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Text("YOUR LEVEL", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 1.4.sp)
            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("B1", fontSize = 56.sp, fontWeight = FontWeight.Bold, letterSpacing = (-2).sp, color = TextPrimary, lineHeight = 56.sp)
                Text("Intermediate", fontSize = 16.sp, color = TextSecondary)
            }

            Spacer(Modifier.height(6.dp))

            Text(
                buildAnnotatedString {
                    append("${displayName}님은 ")
                    withStyle(SpanStyle(color = TextPrimary, fontWeight = FontWeight.SemiBold)) { append("일상 대화") }
                    append("는 자신있고,\n")
                    withStyle(SpanStyle(color = TextPrimary, fontWeight = FontWeight.SemiBold)) { append("업무 표현") }
                    append("에서 자연스러움을 더 키울 수 있어요.")
                },
                fontSize = 15.sp,
                color = TextSecondary,
                lineHeight = 23.sp,
            )

            Spacer(Modifier.height(20.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(18.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(18.dp))
                    .padding(18.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    listOf("A1", "A2", "B1", "B2", "C1", "C2").forEach { l ->
                        Text(
                            l,
                            fontSize = 11.sp,
                            fontWeight = if (l == "B1") FontWeight.Bold else FontWeight.Normal,
                            color = if (l == "B1") LimeColor else TextTertiary,
                            letterSpacing = 0.4.sp,
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .background(Color(0x0FFFFFFF), RoundedCornerShape(4.dp)),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.5f)
                            .height(8.dp)
                            .background(
                                Brush.horizontalGradient(listOf(Color(0x88A3FF3F), LimeColor)),
                                RoundedCornerShape(4.dp),
                            ),
                    )
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = (0f).dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.Center)
                                .fillMaxWidth(0.5f),
                            contentAlignment = Alignment.CenterEnd,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .background(LimeColor, CircleShape)
                                    .border(3.dp, Color(0xFF0B0B0F), CircleShape),
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(18.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(18.dp))
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    AIOrb(size = 32.dp)
                    Text("${displayName}님을 위한 학습 계획", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, letterSpacing = (-0.2).sp)
                }

                listOf(
                    Triple("하루 목표", "15분", "회화 + 표현 1세트"),
                    Triple("집중 영역", "업무 회화", "회의, 이메일, 동료와 대화"),
                    Triple("주제", "개발자 일상", "코드 리뷰, 데일리 스탠드업"),
                ).forEachIndexed { idx, (key, value, sub) ->
                    if (idx > 0) {
                        Spacer(Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(BorderColor),
                        )
                        Spacer(Modifier.height(12.dp))
                    } else {
                        Spacer(Modifier.height(14.dp))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(key, fontSize = 12.sp, color = TextTertiary, modifier = Modifier.width(80.dp))
                        Column {
                            Text(value, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, letterSpacing = (-0.2).sp)
                            Text(sub, fontSize = 12.sp, color = TextSecondary)
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            CtaButton(
                text = "홈으로 →",
                onClick = onFinish,
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }
    }
}
