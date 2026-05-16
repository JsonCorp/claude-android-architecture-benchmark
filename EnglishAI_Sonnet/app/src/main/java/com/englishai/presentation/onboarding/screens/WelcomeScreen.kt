package com.englishai.presentation.onboarding.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.presentation.components.AIOrb
import com.englishai.presentation.components.CtaButton
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary

@Composable
fun WelcomeScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.weight(1f))

        AIOrb(size = 120.dp, active = true)

        Spacer(Modifier.height(32.dp))

        Text(
            text = "AI English Coach",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.4.sp,
            color = LimeColor,
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "매일 영어로\n살아보세요",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = (-0.8).sp,
            lineHeight = 40.sp,
            color = TextPrimary,
            textAlign = TextAlign.Center,
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "문제 푸는 앱이 아니에요.\n당신만 알아주는 AI 코치예요.",
            fontSize = 15.sp,
            color = TextSecondary,
            lineHeight = 23.sp,
            textAlign = TextAlign.Center,
        )

        Spacer(Modifier.weight(1f))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            CtaButton(text = "시작하기 →", onClick = onStart)
            TextButton(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
            ) {
                Text("이미 계정이 있어요", fontSize = 14.sp, color = TextSecondary)
            }
        }
    }
}
