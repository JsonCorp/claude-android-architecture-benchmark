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
import com.englishai.domain.model.JobType
import com.englishai.presentation.components.ChoiceCard
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.components.OnboardingTopBar
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary

@Composable
fun JobScreen(
    selected: JobType,
    onSelect: (JobType) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingTopBar(step = 3, total = 8, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
        ) {
            Text(
                "어떤 일을 하시나요?",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.6).sp,
                color = TextPrimary,
                lineHeight = 32.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "직무에 맞는 단어와 상황을 더 자주 추천해요.",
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
                JobType.entries.filter { it != JobType.NONE }.forEach { job ->
                    ChoiceCard(
                        icon = job.emoji,
                        label = job.label,
                        selected = selected == job,
                        onClick = { onSelect(job) },
                    )
                }
                Spacer(Modifier.height(16.dp))
            }

            CtaButton(
                text = "다음",
                onClick = onNext,
                enabled = selected != JobType.NONE,
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }
    }
}
