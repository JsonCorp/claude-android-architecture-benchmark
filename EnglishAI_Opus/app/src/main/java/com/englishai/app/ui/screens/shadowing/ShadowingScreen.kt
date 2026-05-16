package com.englishai.app.ui.screens.shadowing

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
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishai.app.domain.model.ShadowingScore
import com.englishai.app.domain.model.ShadowingSentence
import com.englishai.app.ui.components.FeatureTopBar
import com.englishai.app.ui.theme.AppColors
import kotlin.math.sin

@Composable
fun ShadowingScreen(
    onBack: () -> Unit,
    viewModel: ShadowingViewModel = hiltViewModel(),
) {
    val sentence by viewModel.sentence.collectAsStateWithLifecycle()
    val recording by viewModel.recording.collectAsStateWithLifecycle()
    val score by viewModel.score.collectAsStateWithLifecycle()

    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        FeatureTopBar(
            title = "쉐도잉",
            sub = "문장 ${sentence.index + 1} / ${sentence.total} · 발음 코칭",
            onBack = onBack,
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            SentenceCard(sentence)
            RecordingCard(recording = recording, onTap = viewModel::toggleRecording)
            score?.let { ScoreCard(it) }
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
                    .clickable { viewModel.retry() },
                contentAlignment = Alignment.Center,
            ) {
                Text("다시 시도", color = AppColors.TextPrimary, style = MaterialTheme.typography.titleMedium)
            }
            Box(
                modifier = Modifier
                    .weight(2f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppColors.Lime),
                contentAlignment = Alignment.Center,
            ) {
                Text("다음 문장 →", color = AppColors.Bg, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun SentenceCard(s: ShadowingSentence) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(20.dp))
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "TODAY'S SENTENCE",
                color = AppColors.TextTertiary,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(AppColors.Bg)
                    .border(1.dp, AppColors.Border, RoundedCornerShape(999.dp))
                    .padding(horizontal = 10.dp, vertical = 5.dp),
            ) {
                Text("▶ 0.8x", color = AppColors.TextSecondary, style = MaterialTheme.typography.labelSmall)
            }
        }
        Spacer(Modifier.height(14.dp))
        val highlightedSentence = buildAnnotatedString {
            val parts = s.sentence.split(s.highlight)
            if (parts.size == 2) {
                append(parts[0])
                withStyle(SpanStyle(color = AppColors.Lime)) { append(s.highlight) }
                append(parts[1])
            } else {
                append(s.sentence)
            }
        }
        Text(
            "\"",
            color = AppColors.TextPrimary,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
        )
        Text(
            highlightedSentence,
            color = AppColors.TextPrimary,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
        )
        Spacer(Modifier.height(12.dp))
        Text(s.tip, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun RecordingCard(recording: Boolean, onTap: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(20.dp))
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            (0 until 38).forEach { i ->
                val seed = sin(i * 1.7) * 0.5 + sin(i * 0.4) * 0.3 + 0.5
                val h = (seed.coerceIn(0.15, 1.0) * 70).toInt()
                val color = if (i < 26) AppColors.Lime else AppColors.Border
                Box(
                    modifier = Modifier
                        .padding(horizontal = 1.dp)
                        .width(3.dp)
                        .height(h.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(color),
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(if (recording) AppColors.Danger else AppColors.Lime)
                .clickable(onClick = onTap),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                if (recording) Icons.Default.Stop else Icons.Default.Mic,
                contentDescription = if (recording) "정지" else "녹음",
                tint = AppColors.Bg,
                modifier = Modifier.size(28.dp),
            )
        }
        Spacer(Modifier.height(12.dp))
        Text(
            if (recording) "녹음 중... 다 말하면 한 번 더 탭" else "버튼을 누르고 따라 읽어보세요",
            color = AppColors.TextTertiary,
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun ScoreCard(s: ShadowingScore) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(20.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                s.total.toString(),
                color = AppColors.Lime,
                style = MaterialTheme.typography.displayLarge,
            )
            Spacer(Modifier.width(12.dp))
            Text(
                "/ 100 — Good!",
                color = AppColors.TextSecondary,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 6.dp),
            )
        }
        listOf(
            "속도" to s.pace,
            "억양" to s.intonation,
            "강세" to s.stress,
            "자연스러움" to s.natural,
        ).forEach { (label, value) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    label,
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.width(70.dp),
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(AppColors.Border),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(value / 100f)
                            .height(4.dp)
                            .background(
                                when {
                                    value >= 85 -> AppColors.Lime
                                    value >= 75 -> AppColors.Sky
                                    else -> AppColors.Warn
                                }
                            ),
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    value.toString(),
                    color = AppColors.TextPrimary,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                )
            }
        }
        Text(
            "💡 \"working\" — ${s.feedback}",
            color = AppColors.TextSecondary,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
