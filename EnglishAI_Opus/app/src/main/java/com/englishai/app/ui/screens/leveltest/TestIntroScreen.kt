package com.englishai.app.ui.screens.leveltest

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.englishai.app.ui.components.AIOrb
import com.englishai.app.ui.components.OnboardingTopBar
import com.englishai.app.ui.components.PrimaryCta
import com.englishai.app.ui.theme.AppColors

@Composable
fun TestIntroScreen(onStart: () -> Unit, onBack: () -> Unit) {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        OnboardingTopBar(step = 5, total = 8, onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.weight(1f))
            AIOrb(size = 88.dp, active = true)
            Spacer(Modifier.height(28.dp))
            Text(
                "잠깐, 레벨을 확인할게요",
                color = AppColors.TextPrimary,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                buildAnnotatedString {
                    append("짧은 문장 3개를 골라주세요.\n약 ")
                    withStyle(SpanStyle(color = AppColors.Lime, fontWeight = FontWeight.SemiBold)) {
                        append("1분")
                    }
                    append(" 정도 걸려요.")
                },
                color = AppColors.TextSecondary,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(28.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(AppColors.Card)
                    .border(1.dp, AppColors.Border, RoundedCornerShape(16.dp))
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                listOf(
                    "01" to "자연스러운 문장 고르기",
                    "02" to "간단한 문법 빈칸",
                    "03" to "듣기 — 한 문장",
                ).forEach { (n, t) ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            n,
                            color = AppColors.Lime,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        )
                        Spacer(Modifier.width(14.dp))
                        Text(t, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            PrimaryCta("레벨 테스트 시작", onClick = onStart)
            Spacer(Modifier.height(16.dp))
        }
    }
}
