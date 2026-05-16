package com.englishai.app.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.englishai.app.ui.theme.AppColors

@Composable
fun AIOrb(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    active: Boolean = false,
) {
    val transition = rememberInfiniteTransition(label = "orb")
    val pulse by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (active) 1.18f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse",
    )
    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(size)) {
            val outerRadius = this.size.minDimension / 2f - 1.dp.toPx()
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            drawCircle(
                color = AppColors.Lime,
                radius = outerRadius,
                center = center,
                style = Stroke(width = 1.5.dp.toPx()),
            )
            val innerRadius = outerRadius * 0.28f * pulse
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(AppColors.Lime, AppColors.Lime.copy(alpha = 0.35f)),
                    center = center,
                    radius = innerRadius * 2.4f,
                ),
                radius = innerRadius,
                center = center,
            )
        }
    }
}
