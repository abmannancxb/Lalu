package com.lalu.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.agent.ActivityRunStatus
import com.lalu.app.agent.AgentStep
import com.lalu.app.agent.AgentStepKind
import com.lalu.app.tools.ToolType
import com.lalu.app.ui.theme.HindSiliguriFamily
import com.lalu.app.ui.theme.LocalLaluColors
import com.lalu.app.ui.theme.NotoSerifBengaliFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryBottomSheet(
    steps: List<AgentStep>,
    status: ActivityRunStatus,
    onDismiss: () -> Unit
) {
    val colors = LocalLaluColors.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
        containerColor = colors.card,
        scrimColor = colors.scrim,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(top = 10.dp)
                    .width(44.dp)
                    .height(5.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(colors.border)
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "বন্ধ করুন",
                        tint = colors.textPrimary
                    )
                }

                Text(
                    text = "সারসংক্ষেপ",
                    color = colors.textPrimary,
                    fontFamily = HindSiliguriFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 21.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(48.dp))
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 28.dp)
            ) {
                items(steps, key = { it.id }) { step ->
                    SummaryTimelineRow(step = step)
                }

                item(key = "summary_footer") {
                    SummaryFooterRow(status = status)
                }
            }
        }
    }
}

@Composable
private fun SummaryTimelineRow(step: AgentStep) {
    val colors = LocalLaluColors.current
    var expanded by remember(step.id) { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier
                .width(34.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (step.kind == AgentStepKind.ACTION) {
                Box(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(colors.background)
                        .border(1.dp, colors.border, RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = toolIconFor(step.toolType),
                        contentDescription = null,
                        tint = colors.textPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .size(11.dp)
                        .clip(CircleShape)
                        .background(colors.textMuted)
                )
            }

            Box(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .width(2.dp)
                    .weight(1f)
                    .background(colors.border)
            )
        }

        if (step.kind == AgentStepKind.ACTION) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable(enabled = !step.detail.isNullOrBlank()) {
                        expanded = !expanded
                    }
                    .padding(top = 4.dp, bottom = 18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = step.title,
                        color = colors.textPrimary,
                        fontFamily = HindSiliguriFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        lineHeight = 26.sp,
                        modifier = Modifier.weight(1f)
                    )

                    Icon(
                        imageVector = if (expanded) {
                            Icons.Rounded.KeyboardArrowDown
                        } else {
                            Icons.Rounded.ChevronRight
                        },
                        contentDescription = null,
                        tint = colors.textMuted,
                        modifier = Modifier.size(22.dp)
                    )
                }

                if (expanded && !step.detail.isNullOrBlank()) {
                    Text(
                        text = step.detail,
                        color = colors.textMuted,
                        fontFamily = HindSiliguriFamily,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(colors.background)
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        } else {
            Text(
                text = step.title,
                color = colors.textPrimary,
                fontFamily = NotoSerifBengaliFamily,
                fontSize = 18.sp,
                lineHeight = 28.sp,
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 3.dp, bottom = 20.dp)
            )
        }
    }
}

@Composable
private fun SummaryFooterRow(status: ActivityRunStatus) {
    val colors = LocalLaluColors.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.width(34.dp),
            contentAlignment = Alignment.Center
        ) {
            when (status) {
                ActivityRunStatus.COMPLETED -> {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = colors.success,
                        modifier = Modifier.size(26.dp)
                    )
                }
                ActivityRunStatus.RUNNING -> {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.4.dp,
                        color = colors.accent
                    )
                }
                ActivityRunStatus.STOPPED -> {
                    Icon(
                        imageVector = Icons.Outlined.Cancel,
                        contentDescription = null,
                        tint = colors.textMuted,
                        modifier = Modifier.size(25.dp)
                    )
                }
            }
        }

        Text(
            text = when (status) {
                ActivityRunStatus.COMPLETED -> "কাজ সম্পন্ন হয়েছে।"
                ActivityRunStatus.RUNNING -> "কাজ চলছে…"
                ActivityRunStatus.STOPPED -> "কাজ থামানো হয়েছে।"
            },
            color = colors.textPrimary,
            fontFamily = NotoSerifBengaliFamily,
            fontSize = 18.sp,
            lineHeight = 28.sp
        )
    }
}

private fun toolIconFor(toolType: ToolType?): ImageVector {
    return when (toolType) {
        ToolType.OPEN_APP -> Icons.Outlined.Apps
        ToolType.TAP -> Icons.Outlined.TouchApp
        ToolType.READ_SCREEN -> Icons.Outlined.Visibility
        ToolType.BROWSER -> Icons.Outlined.Language
        ToolType.SHOPPING_CART -> Icons.Outlined.ShoppingCart
        ToolType.PHONE_CALL -> Icons.Outlined.Call
        ToolType.SEARCH -> Icons.Outlined.Search
        ToolType.CONFIRM -> Icons.Outlined.CheckCircle
        else -> Icons.Outlined.TouchApp
    }
}
