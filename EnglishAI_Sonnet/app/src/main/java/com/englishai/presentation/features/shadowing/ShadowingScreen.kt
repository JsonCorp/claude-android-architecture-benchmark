package com.englishai.presentation.features.shadowing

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.presentation.components.FeatureTopBar
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.OrangeColor
import com.englishai.presentation.theme.RedColor
import com.englishai.presentation.theme.SkyColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary
import kotlin.math.sin

private data class ScoreMetric(val label: String, val score: Int, val note: String)

private val METRICS = listOf(
    ScoreMetric("속도", 92, "자연스러움"),
    ScoreMetric("억양", 84, "조금 더 부드럽게"),
    ScoreMetric("강세", 78, "\"working\" 강세 주기"),
    ScoreMetric("자연스러움", 90, "거의 원어민 톤"),
)

@Composable
fun ShadowingScreen(onBack: () -> Unit) {
    var isRecording by remember { mutableStateOf(false) }
    var showResult by remember { mutableStateOf(true) }

    val waveHeights = remember {
        (0 until 38).map { i ->
            val seed = sin(i * 1.7) * 0.5 + sin(i * 0.4) * 0.3 + 0.5
            maxOf(0.15f, minOf(1f, seed.toFloat()))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        FeatureTopBar(title = "쉐도잉", sub = "문장 1 / 5 · 발음 코칭", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(20.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(20.dp))
                    .padding(20.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("TODAY'S SENTENCE", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = TextTertiary, letterSpacing = 1.sp)
                    Box(
                        modifier = Modifier
                            .background(Color(0x0AFFFFFF), RoundedCornerShape(999.dp))
                            .border(1.dp, BorderColor, RoundedCornerShape(999.dp))
                            .padding(horizontal = 10.dp, vertical = 5.dp),
                    ) {
                        Text("▶ 0.8x", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = TextSecondary)
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    buildAnnotatedString {
                        append("\"I've been ")
                        withStyle(SpanStyle(color = LimeColor)) { append("working on") }
                        append(" this feature for the past few days.\"")
                    },
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary,
                    lineHeight = 32.sp,
                    letterSpacing = (-0.3).sp,
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "업무 진행 상황을 자연스럽게 말할 때 쓰는 현재완료진행형이에요.",
                    fontSize = 13.sp,
                    color = TextSecondary,
                    lineHeight = 20.sp,
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(20.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(20.dp))
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    waveHeights.forEachIndexed { i, h ->
                        if (i > 0) Spacer(Modifier.width(2.dp))
                        Box(
                            modifier = Modifier
                                .width(3.dp)
                                .height((h * 70).dp)
                                .background(
                                    if (i < 26) LimeColor else Color(0x26FFFFFF),
                                    RoundedCornerShape(2.dp),
                                ),
                        )
                    }
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(72.dp)
                        .background(
                            if (isRecording) RedColor else LimeColor,
                            CircleShape,
                        ),
                ) {
                    IconButton(
                        onClick = { isRecording = !isRecording },
                        modifier = Modifier.size(72.dp),
                    ) {
                        Icon(
                            if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                            contentDescription = if (isRecording) "stop" else "record",
                            tint = Color(0xFF0B0B0F),
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }

                Text(
                    if (isRecording) "녹음 중... 다 말하면 한 번 더 탭" else "버튼을 누르고 따라 읽어보세요",
                    fontSize = 12.sp,
                    color = TextTertiary,
                    letterSpacing = 0.2.sp,
                )
            }

            if (showResult) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardColor, RoundedCornerShape(20.dp))
                        .border(1.dp, BorderColor, RoundedCornerShape(20.dp))
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text("87", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = LimeColor, letterSpacing = (-1.5).sp, lineHeight = 36.sp)
                        Text("/ 100 — Good!", fontSize = 13.sp, color = TextSecondary)
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        METRICS.forEach { metric ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Text(metric.label, fontSize = 12.sp, color = TextSecondary, modifier = Modifier.width(70.dp))
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(4.dp)
                                        .background(Color(0x0FFFFFFF), RoundedCornerShape(2.dp)),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(metric.score / 100f)
                                            .height(4.dp)
                                            .background(
                                                when {
                                                    metric.score >= 85 -> LimeColor
                                                    metric.score >= 75 -> SkyColor
                                                    else -> OrangeColor
                                                },
                                                RoundedCornerShape(2.dp),
                                            ),
                                    )
                                }
                                Text(metric.score.toString(), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, modifier = Modifier.width(30.dp))
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(BorderColor),
                    )

                    Text(
                        buildAnnotatedString {
                            append("💡 ")
                            withStyle(SpanStyle(color = TextPrimary)) { append("\"working\"") }
                            append("의 강세를 조금 더 주면 훨씬 자연스러워요.")
                        },
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 18.sp,
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .background(CardColor, RoundedCornerShape(14.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(14.dp)),
            ) {
                Text("다시 시도", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(2f)
                    .height(50.dp)
                    .background(LimeColor, RoundedCornerShape(14.dp)),
            ) {
                Text("다음 문장 →", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF0B0B0F))
            }
        }
    }
}
