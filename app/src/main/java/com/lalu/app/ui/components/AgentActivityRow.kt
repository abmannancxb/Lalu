package com.lalu.app.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.agent.ActivityRunStatus
import com.lalu.app.ui.theme.HindSiliguriFamily
import com.lalu.app.ui.theme.LocalLaluColors

@Composable
fun AgentActivityRow(
    label: String,
    status: ActivityRunStatus,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current
    val pulseAlpha = if (status == ActivityRunStatus.RUNNING) {
        val transition = rememberInfiniteTransition(label = "activityPulse")
        val animated by transition.animateFloat(
            initialValue = 1f,
            targetValue = 0.48f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 800),
                repeatMode = RepeatMode.Reverse
            ),
            label = "activityAlpha"
        )
        animated
    } else {
        1f
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 46.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.Schedule,
            contentDescription = null,
            tint = colors.textMuted,
            modifier = Modifier.size(22.dp)
        )

        Text(
            text = label,
            color = colors.textMuted,
            fontFamily = HindSiliguriFamily,
            fontSize = 18.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .alpha(pulseAlpha)
        )

        Icon(
            imageVector = Icons.Rounded.ChevronRight,
            contentDescription = "সারসংক্ষেপ দেখুন",
            tint = colors.textMuted,
            modifier = Modifier.size(22.dp)
        )
    }
}
