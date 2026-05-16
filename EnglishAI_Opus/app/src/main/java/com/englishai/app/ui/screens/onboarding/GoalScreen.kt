package com.englishai.app.ui.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.englishai.app.domain.model.Goal
import com.englishai.app.ui.components.ChoiceCard
import com.englishai.app.ui.components.OnboardingTopBar
import com.englishai.app.ui.components.PrimaryCta
import com.englishai.app.ui.theme.AppColors

@Composable
fun GoalScreen(
    initialGoalId: String?,
    onNext: (String) -> Unit,
    onBack: () -> Unit,
) {
    var selected by remember(initialGoalId) { mutableStateOf(initialGoalId) }
    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        OnboardingTopBar(step = 2, total = 8, onBack = onBack)
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 8.dp)) {
            Text("왜 영어를 배우고 싶나요?", color = AppColors.TextPrimary, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(8.dp))
            Text("가장 큰 이유 하나만 골라주세요. 학습 방향이 달라져요.",
                color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(28.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Goal.entries.forEach { goal ->
                    ChoiceCard(
                        emoji = goal.emoji,
                        label = goal.label,
                        sub = goal.sub,
                        selected = selected == goal.id,
                        onClick = { selected = goal.id },
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            PrimaryCta(
                text = "다음",
                onClick = { selected?.let(onNext) },
                enabled = selected != null,
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}
