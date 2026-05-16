package com.englishai.presentation.features.toeic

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import com.englishai.domain.model.ToeicData
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.components.FeatureTopBar
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

@Composable
fun ToeicScreen(onBack: () -> Unit) {
    val questions = ToeicData.questions
    var currentIndex by remember { mutableIntStateOf(0) }
    val answers = remember { mutableStateMapOf<Int, String>() }
    var showResult by remember { mutableStateOf(false) }

    val question = questions[currentIndex]
    val selectedAnswer = answers[currentIndex]
    val isLast = currentIndex == questions.size - 1

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        FeatureTopBar(
            title = "Daily TOEIC",
            sub = "B1 맞춤 · ${currentIndex + 1} / ${questions.size}",
            onBack = onBack,
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.fillMaxWidth()) {
                questions.forEachIndexed { i, _ ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(
                                if (i <= currentIndex) LimeColor else Color(0x14FFFFFF),
                                RoundedCornerShape(2.dp),
                            ),
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(question.prompt, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 1.2.sp)
            Spacer(Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(18.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(18.dp))
                    .padding(22.dp, 24.dp),
            ) {
                if (question.sentence.contains("_____")) {
                    val parts = question.sentence.split("_____")
                    Text(
                        buildAnnotatedString {
                            append(parts[0])
                            withStyle(SpanStyle(color = LimeColor, fontWeight = FontWeight.SemiBold)) { append("_____") }
                            if (parts.size > 1) append(parts[1])
                        },
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextPrimary,
                        lineHeight = 30.sp,
                        letterSpacing = (-0.3).sp,
                    )
                } else {
                    Text(question.sentence, fontSize = 20.sp, fontWeight = FontWeight.Medium, color = TextPrimary, lineHeight = 30.sp)
                }
            }

            Spacer(Modifier.height(20.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                question.options.forEach { option ->
                    val isSelected = selectedAnswer == option.id
                    val showCorrect = showResult && option.id == question.correctId
                    val showWrong = showResult && isSelected && option.id != question.correctId

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                when {
                                    showCorrect -> Color(0x0FA3FF3F)
                                    showWrong -> Color(0x0FFF5A5A)
                                    isSelected -> Color(0x0FA3FF3F)
                                    else -> CardColor
                                },
                                RoundedCornerShape(14.dp),
                            )
                            .border(
                                1.dp,
                                when {
                                    showCorrect -> LimeColor
                                    showWrong -> Color(0xFFFF5A5A)
                                    isSelected -> LimeColor
                                    else -> BorderColor
                                },
                                RoundedCornerShape(14.dp),
                            )
                            .clickable(enabled = !showResult) { answers[currentIndex] = option.id }
                            .padding(16.dp, 14.dp),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(28.dp)
                                .background(
                                    when {
                                        showCorrect -> LimeColor
                                        showWrong -> Color(0xFFFF5A5A)
                                        isSelected -> LimeColor
                                        else -> Color(0x0AFFFFFF)
                                    },
                                    RoundedCornerShape(8.dp),
                                ),
                        ) {
                            Text(
                                option.id,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected || showCorrect || showWrong) BgColor else TextSecondary,
                            )
                        }
                        Text(option.text, fontSize = 15.sp, color = TextPrimary, modifier = Modifier.weight(1f))
                    }
                }
            }

            if (showResult) {
                Spacer(Modifier.height(16.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0x0AA3FF3F), RoundedCornerShape(14.dp))
                        .border(1.dp, Color(0x33A3FF3F), RoundedCornerShape(14.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text("💡 해설", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = LimeColor, letterSpacing = 0.6.sp)
                    Text(question.explanation, fontSize = 14.sp, color = TextPrimary, lineHeight = 22.sp)
                }
            }

            Spacer(Modifier.height(20.dp))
        }

        Column(
            modifier = Modifier
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (!showResult) {
                CtaButton(
                    text = "정답 확인",
                    onClick = { showResult = true },
                    enabled = selectedAnswer != null,
                )
            } else {
                CtaButton(
                    text = if (isLast) "완료" else "다음 문제 →",
                    onClick = {
                        if (isLast) onBack()
                        else {
                            currentIndex++
                            showResult = false
                        }
                    },
                )
            }
        }
    }
}
