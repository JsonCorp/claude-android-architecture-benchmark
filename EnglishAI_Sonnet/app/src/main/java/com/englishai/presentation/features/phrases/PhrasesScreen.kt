package com.englishai.presentation.features.phrases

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.domain.model.PhrasesData
import com.englishai.presentation.components.FeatureTopBar
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.CardHiColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

@Composable
fun PhrasesScreen(onBack: () -> Unit) {
    val phrases = PhrasesData.phrases
    var currentIndex by remember { mutableIntStateOf(0) }
    var revealed by remember { mutableStateOf(false) }
    val savedStates = remember { mutableStateListOf(*Array(phrases.size) { phrases[it].isSaved }) }

    val phrase = phrases[currentIndex]

    fun next() {
        revealed = false
        currentIndex = (currentIndex + 1) % phrases.size
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        FeatureTopBar(
            title = "오늘 표현",
            sub = "${currentIndex + 1} / ${phrases.size} · 업무 회화",
            onBack = onBack,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            phrases.forEachIndexed { i, _ ->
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

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(
                        Brush.verticalGradient(listOf(CardHiColor, CardColor)),
                        RoundedCornerShape(24.dp),
                    )
                    .border(1.dp, Color(0x1FFFFFFF), RoundedCornerShape(24.dp))
                    .clickable { revealed = !revealed }
                    .padding(24.dp, 28.dp),
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .background(Color(0x0AFFFFFF), RoundedCornerShape(999.dp))
                            .border(1.dp, BorderColor, RoundedCornerShape(999.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                    ) {
                        Text(phrase.tag, fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
                    }

                    Spacer(Modifier.weight(1f))

                    Text(
                        "\"${phrase.english}\"",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary,
                        lineHeight = 38.sp,
                        letterSpacing = (-0.6).sp,
                    )

                    Spacer(Modifier.height(16.dp))

                    if (revealed) {
                        Text(phrase.korean, fontSize = 17.sp, fontWeight = FontWeight.Medium, color = TextSecondary, letterSpacing = (-0.2).sp)
                    } else {
                        Text("탭해서 뜻 보기", fontSize = 12.sp, color = TextTertiary, letterSpacing = 0.4.sp, fontWeight = FontWeight.SemiBold)
                    }

                    Spacer(Modifier.weight(1f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .background(Color(0x66000000), RoundedCornerShape(999.dp))
                                .border(1.dp, BorderColor, RoundedCornerShape(999.dp))
                                .padding(horizontal = 14.dp, vertical = 8.dp),
                        ) {
                            Text("▶ 듣기", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                        }

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(38.dp)
                                .background(
                                    if (savedStates[currentIndex]) Color(0x1AA3FF3F) else Color(0x66000000),
                                    RoundedCornerShape(12.dp),
                                )
                                .border(
                                    1.dp,
                                    if (savedStates[currentIndex]) LimeColor else BorderColor,
                                    RoundedCornerShape(12.dp),
                                )
                                .clickable(onClick = { savedStates[currentIndex] = !savedStates[currentIndex] }),
                        ) {
                            Text(
                                if (savedStates[currentIndex]) "🔖" else "🔖",
                                fontSize = 14.sp,
                                color = if (savedStates[currentIndex]) LimeColor else TextSecondary,
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardColor, RoundedCornerShape(14.dp))
                    .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text("EXAMPLE", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = TextTertiary, letterSpacing = 0.6.sp)
                Text(phrase.example, fontSize = 14.sp, color = TextPrimary, lineHeight = 22.sp, letterSpacing = (-0.1).sp)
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
                Text("모르겠어요", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextSecondary)
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(2f)
                    .height(50.dp)
                    .background(LimeColor, RoundedCornerShape(14.dp))
                    .clickable { next() },
            ) {
                Text("외웠어요 →", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = BgColor)
            }
        }
    }
}
