package com.englishai.presentation.onboarding.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.presentation.components.AIOrb
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import kotlinx.coroutines.delay

private val ANALYZING_LINES = listOf(
    "답변 분석 중...",
    "관심사 매칭 중...",
    "맞춤 학습 계획 생성 중...",
    "준비 완료!",
)

@Composable
fun AnalyzingScreen(onDone: () -> Unit) {
    var step by remember { mutableIntStateOf(0) }

    LaunchedEffect(step) {
        if (step < ANALYZING_LINES.size - 1) {
            delay(850)
            step++
        } else {
            delay(700)
            onDone()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        AIOrb(size = 120.dp, active = true)

        Box(Modifier.padding(top = 36.dp, start = 40.dp, end = 40.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                ANALYZING_LINES.forEachIndexed { index, line ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.then(
                            if (index <= step) Modifier else Modifier.then(Modifier.padding(0.dp)),
                        ),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(18.dp)
                                .background(
                                    if (index < step) LimeColor else Color.Transparent,
                                    CircleShape,
                                )
                                .border(
                                    1.5.dp,
                                    if (index <= step) LimeColor else Color(0x33FFFFFF),
                                    CircleShape,
                                ),
                        ) {
                            if (index < step) {
                                Text("✓", fontSize = 10.sp, color = Color(0xFF0B0B0F), fontWeight = FontWeight.Bold)
                            } else if (index == step) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .background(LimeColor, CircleShape),
                                )
                            }
                        }
                        Text(
                            line,
                            fontSize = 14.sp,
                            color = if (index <= step) TextPrimary else Color(0x40FFFFFF),
                            letterSpacing = (-0.2).sp,
                        )
                    }
                }
            }
        }
    }
}
