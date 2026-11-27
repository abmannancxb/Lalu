package com.lalu.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.ThumbDown
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.rounded.ThumbDown
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.agent.FeedbackVote
import com.lalu.app.ui.theme.LocalLaluColors
import com.lalu.app.ui.theme.NotoSerifBengaliFamily

@Composable
fun AssistantMessageItem(
    text: String,
    feedback: FeedbackVote,
    onCopyClick: () -> Unit,
    onReadAloudClick: () -> Unit,
    onThumbsUpClick: () -> Unit,
    onThumbsDownClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = text,
            color = colors.textPrimary,
            fontFamily = NotoSerifBengaliFamily,
            fontSize = 19.sp,
            lineHeight = 31.sp
        )

        Row(
            modifier = Modifier.offset(x = (-10).dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            IconButton(onClick = onCopyClick) {
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = "কপি করুন",
                    tint = colors.textMuted,
                    modifier = Modifier.size(20.dp)
                )
            }

            IconButton(onClick = onReadAloudClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = "জোরে পড়ুন",
                    tint = colors.textMuted,
                    modifier = Modifier.size(20.dp)
                )
            }

            IconButton(onClick = onThumbsUpClick) {
                Icon(
                    imageVector = if (feedback == FeedbackVote.UP) {
                        Icons.Rounded.ThumbUp
                    } else {
                        Icons.Outlined.ThumbUp
                    },
                    contentDescription = "ভালো",
                    tint = if (feedback == FeedbackVote.UP) colors.textPrimary else colors.textMuted,
                    modifier = Modifier.size(20.dp)
                )
            }

            IconButton(onClick = onThumbsDownClick) {
                Icon(
                    imageVector = if (feedback == FeedbackVote.DOWN) {
                        Icons.Rounded.ThumbDown
                    } else {
                        Icons.Outlined.ThumbDown
                    },
                    contentDescription = "খারাপ",
                    tint = if (feedback == FeedbackVote.DOWN) colors.textPrimary else colors.textMuted,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
