package com.englishai.presentation.onboarding.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.components.OnboardingTopBar
import com.englishai.presentation.theme.BorderHiColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

@Composable
fun NameScreen(
    name: String,
    onNameChange: (String) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        OnboardingTopBar(step = 1, total = 8, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 0.dp),
        ) {
            Text(
                "이름을 알려주세요",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.6).sp,
                color = TextPrimary,
                lineHeight = 32.sp,
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "AI 코치가 당신을 부를 이름이에요.",
                fontSize = 14.sp,
                color = TextSecondary,
                lineHeight = 21.sp,
            )

            Spacer(Modifier.height(28.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(16.dp))
                    .border(1.dp, BorderHiColor, RoundedCornerShape(16.dp))
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                BasicTextField(
                    value = name,
                    onValueChange = onNameChange,
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = (-0.2).sp,
                    ),
                    cursorBrush = SolidColor(TextPrimary),
                    singleLine = true,
                    decorationBox = { inner ->
                        Box {
                            if (name.isEmpty()) {
                                Text("Jay", fontSize = 18.sp, color = TextTertiary, fontWeight = FontWeight.Medium)
                            }
                            inner()
                        }
                    },
                )
                Text("${name.length}/20", fontSize = 12.sp, color = TextTertiary)
            }

            Spacer(Modifier.weight(1f))

            CtaButton(
                text = "다음",
                onClick = onNext,
                enabled = name.isNotBlank(),
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }
    }
}
