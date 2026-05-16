package com.englishai.app.ui.screens.leveltest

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.englishai.app.domain.model.TestQuestion
import com.englishai.app.ui.components.OnboardingTopBar
import com.englishai.app.ui.components.PrimaryCta
import com.englishai.app.ui.theme.AppColors

@Composable
fun TestQuestionScreen(
    question: TestQuestion,
    questionIndex: Int,
    totalQuestions: Int,
    selectedId: String?,
    onSelect: (String) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    isLast: Boolean,
) {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        OnboardingTopBar(step = 6, total = 8, onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 4.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Text(
                "QUESTION ${questionIndex + 1} / $totalQuestions",
                color = AppColors.Lime,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            )
            Spacer(Modifier.height(8.dp))
            Text(question.prompt, color = AppColors.TextPrimary, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(20.dp))

            if (question.isAudio) {
                AudioPromptCard(question.en)
            } else {
                SentencePromptCard(question.en)
            }

            Spacer(Modifier.height(20.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                question.options.forEach { opt ->
                    val isSelected = selectedId == opt.id
                    val borderColor = if (isSelected) AppColors.Lime else AppColors.Border
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (isSelected) AppColors.Lime.copy(alpha = 0.06f) else AppColors.Card)
                            .border(1.dp, borderColor, RoundedCornerShape(14.dp))
                            .clickable { onSelect(opt.id) }
                            .padding(horizontal = 18.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) AppColors.Lime else AppColors.Border),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                opt.id.uppercase(),
                                color = if (isSelected) AppColors.Bg else AppColors.TextSecondary,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                        Spacer(Modifier.width(14.dp))
                        Text(
                            opt.text,
                            color = AppColors.TextPrimary,
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
            PrimaryCta(
                text = if (isLast) "결과 확인" else "다음 문제",
                onClick = onNext,
                enabled = selectedId != null,
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SentencePromptCard(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(18.dp))
            .padding(horizontal = 22.dp, vertical = 24.dp),
    ) {
        Text(
            text.replace("_____", "______"),
            color = AppColors.TextPrimary,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
        )
    }
}

@Composable
private fun AudioPromptCard(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(18.dp))
            .padding(horizontal = 18.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(AppColors.Lime),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Default.PlayArrow, contentDescription = "재생", tint = AppColors.Bg)
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(19) { i ->
                    val barColor = if (i < 6) AppColors.Lime else AppColors.Border
                    val h = listOf(8, 14, 20, 12, 18, 24, 16, 22, 10, 18, 14, 20, 12, 8, 16, 12, 18, 14, 8)[i]
                    Box(
                        modifier = Modifier
                            .padding(end = 2.dp)
                            .width(3.dp)
                            .height(h.dp)
                            .background(barColor),
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
            Text("\"$text\"", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.width(8.dp))
        Text("0:03", color = AppColors.TextTertiary, style = MaterialTheme.typography.bodySmall)
    }
}
