package com.englishai.app.ui.screens.leveltest

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.englishai.app.domain.model.Level
import com.englishai.app.domain.model.LevelResult
import com.englishai.app.ui.components.AIOrb
import com.englishai.app.ui.components.OnboardingTopBar
import com.englishai.app.ui.components.PrimaryCta
import com.englishai.app.ui.theme.AppColors

@Composable
fun ResultScreen(
    result: LevelResult,
    name: String,
    onContinue: () -> Unit,
) {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        OnboardingTopBar(step = 8, total = 8, onBack = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Column {
                Text(
                    "YOUR LEVEL",
                    color = AppColors.Lime,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                )
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        result.level.code,
                        color = AppColors.TextPrimary,
                        style = MaterialTheme.typography.displayLarge,
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        result.level.label,
                        color = AppColors.TextSecondary,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(bottom = 6.dp),
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    result.strengthLine + "\n" + result.weaknessLine,
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
            LevelBar(level = result.level)
            PlanCard(name = name, plan = result.plan)
        }
        Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
            PrimaryCta("홈으로 →", onClick = onContinue)
        }
    }
}

@Composable
private fun LevelBar(level: Level) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(18.dp))
            .padding(18.dp),
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Level.entries.forEach { l ->
                val isCurrent = l == level
                Text(
                    l.code,
                    color = if (isCurrent) AppColors.Lime else AppColors.TextTertiary,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                    ),
                    modifier = Modifier.weight(1f),
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(AppColors.Border),
        ) {
            val fraction = (level.ordinalIndex + 1f) / Level.entries.size.toFloat()
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction)
                    .height(8.dp)
                    .background(AppColors.Lime),
            )
        }
    }
}

@Composable
private fun PlanCard(name: String, plan: List<com.englishai.app.domain.model.LevelPlanRow>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(18.dp))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AIOrb(size = 32.dp)
            Spacer(Modifier.width(10.dp))
            Text(
                "${name.ifBlank { "Jay" }}님을 위한 학습 계획",
                color = AppColors.TextPrimary,
                style = MaterialTheme.typography.titleMedium,
            )
        }
        plan.forEachIndexed { i, row ->
            if (i != 0) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(AppColors.Border)
                )
            }
            Row(modifier = Modifier.fillMaxWidth().wrapContentHeight()) {
                Text(
                    row.key,
                    color = AppColors.TextTertiary,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.width(80.dp).padding(top = 2.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        row.value,
                        color = AppColors.TextPrimary,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        row.sub,
                        color = AppColors.TextSecondary,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
    }
}

