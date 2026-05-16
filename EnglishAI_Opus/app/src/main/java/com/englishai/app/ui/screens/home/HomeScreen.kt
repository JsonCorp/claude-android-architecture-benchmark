package com.englishai.app.ui.screens.home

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishai.app.domain.model.HomeFeature
import com.englishai.app.ui.components.AIOrb
import com.englishai.app.ui.theme.AppColors

@Composable
fun HomeScreen(
    onOpenFeature: (HomeFeature) -> Unit,
    onRestartOnboarding: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val displayName = profile.name.ifBlank { "Jay" }
    val levelCode = profile.levelCode ?: "B1"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Bg)
            .verticalScroll(rememberScrollState()),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Good evening,", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(2.dp))
                Text(
                    "$displayName 👋",
                    color = AppColors.TextPrimary,
                    style = MaterialTheme.typography.headlineMedium,
                )
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(AppColors.Card)
                    .border(1.dp, AppColors.Border, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    displayName.first().uppercase(),
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        }

        StreakBanner()
        Spacer(Modifier.height(16.dp))
        TodayCoachCard()
        Spacer(Modifier.height(16.dp))
        QuickStartGrid(features = viewModel.features, onOpen = onOpenFeature)

        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(AppColors.Bg)
                .border(1.dp, AppColors.Border, RoundedCornerShape(12.dp))
                .clickable {
                    viewModel.restartOnboarding(onRestartOnboarding)
                }
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                "↺ 온보딩 처음부터 다시 보기",
                color = AppColors.TextTertiary,
                style = MaterialTheme.typography.bodySmall,
            )
        }

        BottomNavBar(currentLevel = levelCode)
    }
}

@Composable
private fun StreakBanner() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(AppColors.Lime.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center,
        ) {
            Text("🔥", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                buildAnnotatedString {
                    withStyle(SpanStyle(color = AppColors.Lime)) { append("1") }
                    append("일 연속 — 오늘이 시작이에요")
                },
                color = AppColors.TextPrimary,
                style = MaterialTheme.typography.titleMedium,
            )
            Text("오늘 15분만 채우면 streak 시작!",
                color = AppColors.TextTertiary, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun TodayCoachCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Brush.verticalGradient(listOf(AppColors.CardHi, AppColors.Card)))
            .border(1.dp, AppColors.BorderHi, RoundedCornerShape(22.dp))
            .padding(22.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AIOrb(size = 32.dp, active = true)
            Spacer(Modifier.width(10.dp))
            Text(
                "AI COACH · TODAY",
                color = AppColors.Lime,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            )
        }
        Spacer(Modifier.height(14.dp))
        Text(
            buildAnnotatedString {
                append("오늘은 ")
                withStyle(SpanStyle(color = AppColors.Lime)) { append("스탠드업 회의") }
                append(" 표현을\n같이 연습해볼까요?")
            },
            color = AppColors.TextPrimary,
            style = MaterialTheme.typography.titleLarge,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            "\"Yesterday I worked on...\" 같은 어제 한 일을 자연스럽게 말하는 패턴이에요.",
            color = AppColors.TextSecondary,
            style = MaterialTheme.typography.bodyMedium,
        )
        Spacer(Modifier.height(18.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(AppColors.Lime)
                .padding(horizontal = 14.dp, vertical = 10.dp),
        ) {
            Text(
                "바로 시작 — 5분 →",
                color = AppColors.Bg,
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}

@Composable
private fun QuickStartGrid(
    features: List<HomeFeature>,
    onOpen: (HomeFeature) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
    ) {
        Text(
            "QUICK START",
            color = AppColors.TextTertiary,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
        )
        Spacer(Modifier.height(10.dp))
        val rows = features.chunked(2)
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                row.forEach { f -> FeatureCell(f, modifier = Modifier.weight(1f)) { onOpen(f) } }
                if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun FeatureCell(
    feature: HomeFeature,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(14.dp),
    ) {
        Text(feature.emoji, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(10.dp))
        Text(feature.title, color = AppColors.TextPrimary, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(2.dp))
        Text(feature.sub, color = AppColors.TextTertiary, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun BottomNavBar(currentLevel: String) {
    val items = listOf("⌂" to "Home", "◎" to "Learn", "◐" to "Stats", "○" to "Me")
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp, bottom = 4.dp)
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceAround,
    ) {
        items.forEachIndexed { i, (icon, label) ->
            val active = i == 0
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(icon, color = if (active) AppColors.Lime else AppColors.TextTertiary, style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(3.dp))
                Text(
                    label,
                    color = if (active) AppColors.Lime else AppColors.TextTertiary,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                )
            }
        }
        // touch currentLevel to silence unused warning - in real app would display badge
        @Suppress("UNUSED_EXPRESSION") currentLevel
    }
}
