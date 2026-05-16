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
import com.englishai.app.domain.model.Situation
import com.englishai.app.ui.components.ChoiceCard
import com.englishai.app.ui.components.OnboardingTopBar
import com.englishai.app.ui.components.PrimaryCta
import com.englishai.app.ui.theme.AppColors

@Composable
fun SituationsScreen(
    initial: Set<String>,
    onNext: (Set<String>) -> Unit,
    onBack: () -> Unit,
) {
    var selected by remember(initial) { mutableStateOf(initial) }
    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        OnboardingTopBar(step = 4, total = 8, onBack = onBack)
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 8.dp)) {
            Text("어떤 상황에서 영어가 필요하세요?", color = AppColors.TextPrimary, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(8.dp))
            Text("여러 개 선택할 수 있어요. AI가 그 상황의 표현을 더 자주 보여줘요.",
                color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(28.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Situation.entries.forEach { s ->
                    val isSelected = selected.contains(s.id)
                    ChoiceCard(
                        emoji = s.emoji,
                        label = s.label,
                        multi = true,
                        selected = isSelected,
                        onClick = {
                            selected = if (isSelected) selected - s.id else selected + s.id
                        },
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            PrimaryCta(
                text = if (selected.isEmpty()) "다음" else "다음 (${selected.size}개 선택)",
                onClick = { onNext(selected) },
                enabled = selected.isNotEmpty(),
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}
