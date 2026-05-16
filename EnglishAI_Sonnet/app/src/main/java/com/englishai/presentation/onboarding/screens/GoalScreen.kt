package com.englishai.presentation.onboarding.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.englishai.domain.model.GoalType
import com.englishai.presentation.components.ChoiceCard
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.components.OnboardingTopBar
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary

@Composable
fun GoalScreen(
    selected: GoalType,
    onSelect: (GoalType) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingTopBar(step = 2, total = 8, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
        ) {
            Text(
                "왜 영어를 배우고 싶나요?",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.6).sp,
                color = TextPrimary,
                lineHeight = 32.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "가장 큰 이유 하나만 골라주세요. 학습 방향이 달라져요.",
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
                GoalType.entries.filter { it != GoalType.NONE }.forEach { goal ->
                    ChoiceCard(
                        icon = goal.emoji,
                        label = goal.label,
                        sub = goal.sub,
                        selected = selected == goal,
                        onClick = { onSelect(goal) },
                    )
                }
                Spacer(Modifier.height(16.dp))
            }

            CtaButton(
                text = "다음",
                onClick = onNext,
                enabled = selected != GoalType.NONE,
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }
    }
}
