package com.englishai.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.englishai.presentation.theme.BgColor
import com.englishai.presentation.theme.BorderColor
import com.englishai.presentation.theme.CardColor
import com.englishai.presentation.theme.LimeColor
import com.englishai.presentation.theme.TextPrimary
import com.englishai.presentation.theme.TextSecondary
import com.englishai.presentation.theme.TextTertiary

@Composable
fun AIOrb(modifier: Modifier = Modifier, size: Dp = 56.dp, active: Boolean = false) {
    val infiniteTransition = rememberInfiniteTransition(label = "orb")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (active) 1.15f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "orbScale",
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .border(1.5.dp, LimeColor, CircleShape)
            .background(Color.Transparent, CircleShape),
    ) {
        Box(
            modifier = Modifier
                .size(size * 0.28f)
                .scale(if (active) scale else 1f)
                .background(LimeColor, CircleShape),
        )
    }
}

@Composable
fun CtaButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = LimeColor,
            contentColor = BgColor,
            disabledContainerColor = Color(0x0FFFFFFF),
            disabledContentColor = TextTertiary,
        ),
    ) {
        Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, letterSpacing = (-0.2).sp)
    }
}

@Composable
fun OnboardingTopBar(
    step: Int,
    total: Int,
    onBack: (() -> Unit)? = null,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.height(36.dp),
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "뒤로",
                        tint = TextSecondary,
                    )
                }
            } else {
                Spacer(Modifier.width(36.dp))
            }
            Spacer(Modifier.width(12.dp))
            Text(
                "$step / $total",
                fontSize = 12.sp,
                color = TextTertiary,
                letterSpacing = 0.4.sp,
            )
        }
        ProgressBar(step = step, total = total)
    }
}

@Composable
fun ProgressBar(step: Int, total: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(3.dp)
            .background(Color(0x0FFFFFFF), RoundedCornerShape(2.dp)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(step.toFloat() / total.toFloat())
                .height(3.dp)
                .background(LimeColor, RoundedCornerShape(2.dp)),
        )
    }
}

@Composable
fun ChoiceCard(
    icon: String,
    label: String,
    sub: String? = null,
    selected: Boolean,
    onClick: () -> Unit,
    multiSelect: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .background(
                if (selected) Color(0x0FA3FF3F) else CardColor,
                RoundedCornerShape(18.dp),
            )
            .border(
                1.dp,
                if (selected) LimeColor else BorderColor,
                RoundedCornerShape(18.dp),
            )
            .clickable(onClick = onClick)
            .padding(16.dp, 16.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(40.dp)
                .background(
                    if (selected) Color(0x1AA3FF3F) else Color(0x0AFFFFFF),
                    RoundedCornerShape(12.dp),
                ),
        ) {
            Text(icon, fontSize = 20.sp)
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(label, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, letterSpacing = (-0.2).sp)
            if (sub != null) {
                Text(sub, fontSize = 13.sp, color = TextSecondary, modifier = Modifier.padding(top = 2.dp))
            }
        }

        if (multiSelect) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(22.dp)
                    .background(
                        if (selected) LimeColor else Color.Transparent,
                        RoundedCornerShape(7.dp),
                    )
                    .border(
                        1.5.dp,
                        if (selected) LimeColor else Color(0x33FFFFFF),
                        RoundedCornerShape(7.dp),
                    ),
            ) {
                if (selected) {
                    Text("✓", fontSize = 12.sp, color = BgColor, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(22.dp)
                    .background(
                        if (selected) LimeColor else Color.Transparent,
                        CircleShape,
                    )
                    .border(
                        1.5.dp,
                        if (selected) LimeColor else Color(0x33FFFFFF),
                        CircleShape,
                    ),
            ) {
                if (selected) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(BgColor, CircleShape),
                    )
                }
            }
        }
    }
}

@Composable
fun FeatureTopBar(
    title: String,
    sub: String? = null,
    onBack: () -> Unit,
    trailing: @Composable (() -> Unit)? = null,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 0.dp,
                color = Color.Transparent,
                shape = RoundedCornerShape(0.dp),
            )
            .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "뒤로",
                tint = TextPrimary,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, letterSpacing = (-0.2).sp)
            if (sub != null) {
                Text(sub, fontSize = 11.sp, color = TextTertiary, modifier = Modifier.padding(top = 1.dp))
            }
        }
        trailing?.invoke()
    }
}
