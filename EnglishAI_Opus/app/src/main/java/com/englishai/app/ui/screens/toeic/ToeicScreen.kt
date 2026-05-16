package com.englishai.app.ui.screens.toeic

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishai.app.domain.model.ToeicQuestion
import com.englishai.app.ui.components.AIOrb
import com.englishai.app.ui.components.FeatureTopBar
import com.englishai.app.ui.theme.AppColors

@Composable
fun ToeicScreen(
    onBack: () -> Unit,
    viewModel: ToeicViewModel = hiltViewModel(),
) {
    val index by viewModel.index.collectAsStateWithLifecycle()
    val picked by viewModel.picked.collectAsStateWithLifecycle()
    val results by viewModel.results.collectAsStateWithLifecycle()
    val done by viewModel.done.collectAsStateWithLifecycle()

    if (done) {
        ResultScreen(
            correctCount = results.count { it.correct },
            total = viewModel.total,
            results = results,
            onBack = onBack,
            onRestart = viewModel::restart,
        )
        return
    }

    val q = viewModel.currentQuestion()
    val submitted = results.size > index

    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        FeatureTopBar(
            title = "Daily TOEIC",
            sub = "B1 맞춤 · 매일 ${viewModel.total}문제",
            onBack = onBack,
            right = {
                Text(
                    "${index + 1} / ${viewModel.total}",
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(AppColors.Card)
                        .border(1.dp, AppColors.Border, RoundedCornerShape(999.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                )
            },
        )
        ProgressDots(index = index, total = viewModel.total, results = results)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            QuestionMeta(q)
            StemCard(q = q, submitted = submitted)
            OptionsList(q = q, picked = picked, submitted = submitted, onPick = viewModel::pick)
            if (submitted) {
                ExplanationCard(q = q, correct = results[index].correct)
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            val ctaText: String
            val ctaEnabled: Boolean
            val ctaAction: () -> Unit
            if (submitted) {
                ctaText = if (index + 1 >= viewModel.total) "결과 보기 →" else "다음 문제 →"
                ctaEnabled = true
                ctaAction = { viewModel.nextOrFinish() }
            } else {
                ctaText = "제출"
                ctaEnabled = picked != null
                ctaAction = { viewModel.submit() }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (ctaEnabled) AppColors.Lime else AppColors.Border)
                    .clickable(enabled = ctaEnabled, onClick = ctaAction),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    ctaText,
                    color = if (ctaEnabled) AppColors.Bg else AppColors.TextTertiary,
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        }
    }
}

@Composable
private fun ProgressDots(index: Int, total: Int, results: List<ToeicResult>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        (0 until total).forEach { i ->
            val color = when {
                i < index -> if (results[i].correct) AppColors.Lime else AppColors.Danger
                i == index -> AppColors.Lime
                else -> AppColors.Border
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(3.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(color),
            )
        }
    }
}

@Composable
private fun QuestionMeta(q: ToeicQuestion) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(AppColors.Lime.copy(alpha = 0.1f))
                .padding(horizontal = 10.dp, vertical = 4.dp),
        ) {
            Text(
                q.part,
                color = AppColors.Lime,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            )
        }
        Spacer(Modifier.width(8.dp))
        Text(q.type, color = AppColors.TextTertiary, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun StemCard(q: ToeicQuestion, submitted: Boolean) {
    val display = if (submitted) {
        q.stem.replace("_____", q.options.first { it.id == q.correctId }.text)
    } else q.stem.replace("_____", "______")
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(18.dp))
            .padding(20.dp),
    ) {
        Text(
            display,
            color = AppColors.TextPrimary,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
        )
    }
}

@Composable
private fun OptionsList(
    q: ToeicQuestion,
    picked: String?,
    submitted: Boolean,
    onPick: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        q.options.forEach { opt ->
            val isPicked = picked == opt.id
            val isCorrect = opt.id == q.correctId
            val (bg, border, badgeBg, badgeFg) = when {
                submitted && isCorrect -> listOf(AppColors.Lime.copy(alpha = 0.06f), AppColors.Lime, AppColors.Lime, AppColors.Bg)
                submitted && isPicked && !isCorrect -> listOf(AppColors.Danger.copy(alpha = 0.08f), AppColors.Danger, AppColors.Danger, Color.White)
                isPicked -> listOf(AppColors.Lime.copy(alpha = 0.04f), AppColors.Lime, AppColors.Lime, AppColors.Bg)
                else -> listOf(AppColors.Card, AppColors.Border, AppColors.Border, AppColors.TextSecondary)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(bg)
                    .border(1.dp, border, RoundedCornerShape(14.dp))
                    .clickable(enabled = !submitted) { onPick(opt.id) }
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(badgeBg),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        opt.id,
                        color = badgeFg,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    )
                }
                Spacer(Modifier.width(12.dp))
                Text(opt.text, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
private fun ExplanationCard(q: ToeicQuestion, correct: Boolean) {
    val accent = if (correct) AppColors.Lime else AppColors.Danger
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(accent.copy(alpha = 0.04f))
            .border(1.dp, accent.copy(alpha = 0.27f), RoundedCornerShape(14.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            "${if (correct) "정답!" else "아쉬워요"}  ·  ANSWER: ${q.correctId}",
            color = accent,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
        )
        Text(q.note, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ResultScreen(
    correctCount: Int,
    total: Int,
    results: List<ToeicResult>,
    onBack: () -> Unit,
    onRestart: () -> Unit,
) {
    val pct = if (total == 0) 0 else (correctCount * 100 / total)
    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        FeatureTopBar(title = "오늘의 결과", sub = "Daily TOEIC · B1 레벨", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(Brush.verticalGradient(listOf(AppColors.CardHi, AppColors.Card)))
                    .border(1.dp, AppColors.BorderHi, RoundedCornerShape(22.dp))
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    "TODAY'S SCORE",
                    color = AppColors.Lime,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                )
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        correctCount.toString(),
                        color = AppColors.TextPrimary,
                        style = MaterialTheme.typography.displayLarge,
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "/ $total",
                        color = AppColors.TextTertiary,
                        style = MaterialTheme.typography.titleLarge,
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    "정답률 ${pct}% · 약 4분 소요",
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(AppColors.Card)
                    .border(1.dp, AppColors.Border, RoundedCornerShape(16.dp))
                    .padding(16.dp),
            ) {
                Text(
                    "BREAKDOWN",
                    color = AppColors.TextTertiary,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                )
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    (0 until total).forEach { i ->
                        val r = results.getOrNull(i)
                        val color = when {
                            r == null -> AppColors.Border
                            r.correct -> AppColors.Lime
                            else -> AppColors.Danger
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(28.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(color.copy(alpha = 0.2f))
                                .border(1.dp, color, RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                (i + 1).toString(),
                                color = color,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(AppColors.Card)
                    .border(1.dp, AppColors.Border, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AIOrb(size = 24.dp)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "AI 코멘트",
                        color = AppColors.Lime,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                    )
                }
                Text(
                    "시제 문제는 거의 다 맞췄어요. 전치사 어휘 쪽이 약하니, 내일은 그쪽 5문제를 더 넣어볼게요.",
                    color = AppColors.TextPrimary,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppColors.Card)
                    .border(1.dp, AppColors.Border, RoundedCornerShape(14.dp))
                    .clickable(onClick = onRestart),
                contentAlignment = Alignment.Center,
            ) {
                Text("다시 풀기", color = AppColors.TextSecondary, style = MaterialTheme.typography.titleMedium)
            }
            Box(
                modifier = Modifier
                    .weight(2f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppColors.Lime)
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center,
            ) {
                Text("홈으로 →", color = AppColors.Bg, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}
