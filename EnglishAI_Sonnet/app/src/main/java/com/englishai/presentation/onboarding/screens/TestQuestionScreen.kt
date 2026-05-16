package com.englishai.presentation.onboarding.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.domain.model.LevelTestData
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.components.OnboardingTopBar
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary

@Composable
fun TestQuestionScreen(
    questionIndex: Int,
    selectedAnswer: String?,
    onAnswer: (String) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    val question = LevelTestData.questions[questionIndex]
    val isLast = questionIndex == LevelTestData.questions.size - 1

    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingTopBar(step = 6, total = 8, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Text(
                "QUESTION ${questionIndex + 1} / ${LevelTestData.questions.size}",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = LimeColor,
                letterSpacing = 1.2.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                question.prompt,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.6).sp,
                color = TextPrimary,
                lineHeight = 32.sp,
            )
            Spacer(Modifier.height(20.dp))

            if (question.isAudio) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardColor, RoundedCornerShape(18.dp))
                        .border(1.dp, BorderColor, RoundedCornerShape(18.dp))
                        .padding(20.dp, 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(44.dp)
                            .background(LimeColor, RoundedCornerShape(22.dp)),
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = "play", tint = BgColor, modifier = Modifier.size(20.dp))
                    }
                    Text(
                        "\"Could you walk me through it?\"",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextPrimary,
                        lineHeight = 24.sp,
                        modifier = Modifier.weight(1f),
                    )
                }
            } else {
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
                                withStyle(SpanStyle(color = LimeColor, fontWeight = FontWeight.SemiBold)) {
                                    append("_____")
                                }
                                if (parts.size > 1) append(parts[1])
                            },
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary,
                            lineHeight = 32.sp,
                            letterSpacing = (-0.3).sp,
                        )
                    } else {
                        Text(
                            question.sentence,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary,
                            lineHeight = 32.sp,
                            letterSpacing = (-0.3).sp,
                        )
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                question.options.forEach { option ->
                    val isSelected = selectedAnswer == option.id
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (isSelected) Color(0x0FA3FF3F) else CardColor,
                                RoundedCornerShape(14.dp),
                            )
                            .border(
                                1.dp,
                                if (isSelected) LimeColor else BorderColor,
                                RoundedCornerShape(14.dp),
                            )
                            .clickable { onAnswer(option.id) }
                            .padding(16.dp, 16.dp),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(28.dp)
                                .background(
                                    if (isSelected) LimeColor else Color(0x0AFFFFFF),
                                    RoundedCornerShape(8.dp),
                                ),
                        ) {
                            Text(
                                option.id,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) BgColor else TextSecondary,
                            )
                        }
                        Text(
                            option.text,
                            fontSize = 15.sp,
                            color = TextPrimary,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            Spacer(Modifier.weight(1f))

            CtaButton(
                text = if (isLast) "결과 확인" else "다음 문제",
                onClick = onNext,
                enabled = selectedAnswer != null,
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }
    }
}
