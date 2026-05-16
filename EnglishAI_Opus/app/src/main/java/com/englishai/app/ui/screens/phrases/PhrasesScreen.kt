package com.englishai.app.ui.screens.phrases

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.englishai.app.domain.model.Phrase
import com.englishai.app.ui.components.FeatureTopBar
import com.englishai.app.ui.theme.AppColors

@Composable
fun PhrasesScreen(
    onBack: () -> Unit,
    viewModel: PhrasesViewModel = hiltViewModel(),
) {
    val phrases by viewModel.phrases.collectAsStateWithLifecycle()
    val index by viewModel.index.collectAsStateWithLifecycle()
    val revealed by viewModel.revealed.collectAsStateWithLifecycle()
    val phrase = phrases.getOrNull(index) ?: return

    Column(modifier = Modifier
        .fillMaxSize()
        .background(AppColors.Bg)) {
        FeatureTopBar(
            title = "오늘 표현",
            sub = "${index + 1} / ${phrases.size} · 업무 회화",
            onBack = onBack,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            phrases.forEachIndexed { i, _ ->
                val color = if (i <= index) AppColors.Lime else AppColors.Border
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(3.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(color),
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 18.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            PhraseCard(
                phrase = phrase,
                revealed = revealed,
                onTap = viewModel::toggleReveal,
                onSave = viewModel::toggleSave,
                modifier = Modifier.weight(1f),
            )
            ExampleCard()
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppColors.Card)
                    .border(1.dp, AppColors.Border, RoundedCornerShape(14.dp))
                    .clickable { viewModel.next() },
                contentAlignment = Alignment.Center,
            ) {
                Text("모르겠어요", color = AppColors.TextSecondary, style = MaterialTheme.typography.titleMedium)
            }
            Box(
                modifier = Modifier
                    .weight(2f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(AppColors.Lime)
                    .clickable { viewModel.next() },
                contentAlignment = Alignment.Center,
            ) {
                Text("외웠어요 →", color = AppColors.Bg, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun PhraseCard(
    phrase: Phrase,
    revealed: Boolean,
    onTap: () -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.verticalGradient(listOf(AppColors.CardHi, AppColors.Card)))
            .border(1.dp, AppColors.BorderHi, RoundedCornerShape(24.dp))
            .clickable(onClick = onTap)
            .padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(AppColors.Bg)
                .border(1.dp, AppColors.Border, RoundedCornerShape(999.dp))
                .padding(horizontal = 10.dp, vertical = 4.dp),
        ) {
            Text(phrase.tag, color = AppColors.TextSecondary, style = MaterialTheme.typography.labelSmall)
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                "\"${phrase.en}\"",
                color = AppColors.TextPrimary,
                style = MaterialTheme.typography.headlineMedium,
            )
            if (revealed) {
                Text(phrase.ko, color = AppColors.TextSecondary, style = MaterialTheme.typography.titleLarge)
            } else {
                Text(
                    "탭해서 뜻 보기",
                    color = AppColors.TextTertiary,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color.Black.copy(alpha = 0.4f))
                    .border(1.dp, AppColors.Border, RoundedCornerShape(999.dp))
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = "듣기",
                    tint = AppColors.TextPrimary,
                    modifier = Modifier.size(14.dp),
                )
                Spacer(Modifier.width(6.dp))
                Text("듣기", color = AppColors.TextPrimary, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold))
            }
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (phrase.saved) AppColors.Lime.copy(alpha = 0.1f) else Color.Black.copy(alpha = 0.4f))
                    .border(
                        1.dp,
                        if (phrase.saved) AppColors.Lime else AppColors.Border,
                        RoundedCornerShape(12.dp),
                    )
                    .clickable(onClick = onSave),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    if (phrase.saved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = if (phrase.saved) "저장됨" else "저장",
                    tint = if (phrase.saved) AppColors.Lime else AppColors.TextSecondary,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun ExampleCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(AppColors.Card)
            .border(1.dp, AppColors.Border, RoundedCornerShape(14.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            "EXAMPLE",
            color = AppColors.TextTertiary,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
        )
        Text(
            buildAnnotatedString {
                append("\"We don't have the numbers yet — ")
                withStyle(SpanStyle(color = AppColors.Lime)) { append("let me get back to you on that") }
                append(".\"")
            },
            color = AppColors.TextPrimary,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}
