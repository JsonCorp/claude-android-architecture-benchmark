package com.englishai.presentation.onboarding.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.domain.model.SituationType
import com.englishai.presentation.components.ChoiceCard
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.components.OnboardingTopBar
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary

@Composable
fun SituationsScreen(
    selected: List<SituationType>,
    onToggle: (SituationType) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingTopBar(step = 4, total = 8, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
        ) {
            Text(
                "어떤 상황에서 영어가 필요하세요?",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.6).sp,
                color = TextPrimary,
                lineHeight = 32.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "여러 개 선택할 수 있어요. AI가 그 상황의 표현을 더 자주 보여줘요.",
                fontSize = 14.sp,
                color = TextSecondary,
                lineHeight = 21.sp,
            )
            Spacer(Modifier.height(28.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SituationType.entries.forEach { situation ->
                    ChoiceCard(
                        icon = situation.emoji,
                        label = situation.label,
                        selected = situation in selected,
                        onClick = { onToggle(situation) },
                        multiSelect = true,
                    )
                }
                Spacer(Modifier.height(16.dp))
            }

            val countText = if (selected.isEmpty()) "다음" else "다음 (${selected.size}개 선택)"
            CtaButton(
                text = countText,
                onClick = onNext,
                enabled = selected.isNotEmpty(),
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }
    }
}
