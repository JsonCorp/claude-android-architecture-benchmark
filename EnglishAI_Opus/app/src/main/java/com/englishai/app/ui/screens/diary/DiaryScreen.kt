package com.englishai.app.ui.screens.diary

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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishai.app.domain.model.DiaryAnalysis
import com.englishai.app.domain.model.DiaryFix
import com.englishai.app.ui.components.AIOrb
import com.englishai.app.ui.components.FeatureTopBar
import com.englishai.app.ui.theme.AppColors

@Composable
fun DiaryScreen(
    onBack: () -> Unit,
    viewModel: DiaryViewModel = hiltViewModel(),
) {
    val text by viewModel.text.collectAsStateWithLifecycle()
    val analysis by viewModel.analysis.collectAsStateWithLifecycle()

    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        FeatureTopBar(
            title = "영어 일기",
            sub = "2026년 5월 16일 · 토요일",
            onBack = onBack,
            right = {
                val words = text.split(Regex("\\s+")).filter { it.isNotBlank() }.size
                Text(
                    "$words words",
                    color = AppColors.TextTertiary,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 10.dp),
                )
            },
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            BasicTextField(
                value = text,
                onValueChange = viewModel::onTextChange,
                textStyle = TextStyle(
                    color = AppColors.TextPrimary,
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                ),
                cursorBrush = SolidColor(AppColors.Lime),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
            )

            analysis?.let { AnalysisBlock(it) }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppColors.Lime)
                    .clickable { viewModel.runAnalysis() },
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    if (analysis == null) "AI에게 분석 요청" else "저장하기",
                    color = AppColors.Bg,
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        }
    }
}

@Composable
private fun AnalysisBlock(a: DiaryAnalysis) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AIOrb(size = 22.dp)
            Spacer(Modifier.width(8.dp))
            Text(
                "AI ANALYSIS",
                color = AppColors.Lime,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            )
        }
        if (a.grammarIssues.isNotEmpty()) {
            FixCard(
                tag = "GRAMMAR · ${a.grammarIssues.size}개 발견",
                tagColor = AppColors.Warn,
                fixes = a.grammarIssues,
            )
        }
        if (a.expressions.isNotEmpty()) {
            FixCard(
                tag = "NATIVE EXPRESSION",
                tagColor = AppColors.Lime,
                fixes = a.expressions,
            )
        }
        a.takeaway?.let { take ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppColors.Lime.copy(alpha = 0.04f))
                    .border(1.dp, AppColors.Lime.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    "오늘의 배움",
                    color = AppColors.Lime,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                )
                Text(take.title, color = AppColors.TextPrimary, style = MaterialTheme.typography.titleMedium)
                Text(take.sub, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun FixCard(
    tag: String,
    tagColor: androidx.compose.ui.graphics.Color,
    fixes: List<DiaryFix>,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(14.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(tagColor.copy(alpha = 0.13f)),
            )
            Spacer(Modifier.width(6.dp))
            Text(
                tag,
                color = tagColor,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            )
        }
        fixes.forEach { fix ->
            Text(
                buildAnnotatedString {
                    withStyle(SpanStyle(color = tagColor, textDecoration = TextDecoration.LineThrough)) {
                        append(fix.from)
                    }
                    withStyle(SpanStyle(color = AppColors.TextSecondary)) { append(" → ") }
                    withStyle(SpanStyle(color = AppColors.Lime, fontWeight = FontWeight.SemiBold)) {
                        append(fix.to)
                    }
                },
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(fix.note, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        }
    }
}
