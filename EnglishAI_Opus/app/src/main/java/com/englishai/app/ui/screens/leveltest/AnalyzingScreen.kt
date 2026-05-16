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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.englishai.app.ui.components.AIOrb
import com.englishai.app.ui.theme.AppColors
import kotlinx.coroutines.delay

@Composable
fun AnalyzingScreen(onDone: () -> Unit) {
    val lines = listOf(
        "답변 분석 중...",
        "관심사 매칭 중...",
        "맞춤 학습 계획 생성 중...",
        "준비 완료!",
    )
    var step by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (step < lines.size - 1) {
            delay(850)
            step++
        }
        delay(700)
        onDone()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Bg)
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AIOrb(size = 120.dp, active = true)
        Spacer(Modifier.height(36.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            lines.forEachIndexed { i, line ->
                val active = i <= step
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(if (i < step) AppColors.Lime else Color.Transparent)
                            .border(
                                1.5.dp,
                                if (active) AppColors.Lime else AppColors.Border,
                                CircleShape,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (i == step) {
                            Box(
                                Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(AppColors.Lime)
                            )
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(
                        line,
                        color = if (active) AppColors.TextPrimary else AppColors.TextPrimary.copy(alpha = 0.25f),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
        }
    }
}
