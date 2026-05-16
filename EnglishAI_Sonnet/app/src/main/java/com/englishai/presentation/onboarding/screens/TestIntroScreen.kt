package com.englishai.presentation.onboarding.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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

@Composable
fun TestIntroScreen(onNext: () -> Unit, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingTopBar(step = 5, total = 8, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.weight(1f))

            AIOrb(size = 88.dp, active = true)

            Spacer(Modifier.height(28.dp))

            Text(
                "잠깐, 레벨을 확인할게요",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.6).sp,
                color = TextPrimary,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                buildAnnotatedString {
                    append("짧은 문장 3개를 골라주세요.\n약 ")
                    withStyle(SpanStyle(color = LimeColor, fontWeight = FontWeight.SemiBold)) {
                        append("1분")
                    }
                    append(" 정도 걸려요.")
                },
                fontSize = 15.sp,
                color = TextSecondary,
                lineHeight = 24.sp,
                textAlign = TextAlign.Center,
            )

            Spacer(Modifier.height(28.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(16.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(16.dp))
                    .padding(16.dp, 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                listOf(
                    "01" to "자연스러운 문장 고르기",
                    "02" to "간단한 문법 빈칸",
                    "03" to "듣기 — 한 문장",
                ).forEach { (num, title) ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Text(num, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 0.6.sp)
                        Text(title, fontSize = 14.sp, color = TextPrimary)
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            CtaButton(
                text = "레벨 테스트 시작",
                onClick = onNext,
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }
    }
}
