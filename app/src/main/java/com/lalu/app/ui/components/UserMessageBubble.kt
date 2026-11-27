package com.lalu.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.ui.theme.HindSiliguriFamily
import com.lalu.app.ui.theme.LocalLaluColors

@Composable
fun UserMessageBubble(
    text: String,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 310.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(colors.userBubble)
                .padding(horizontal = 18.dp, vertical = 13.dp)
        ) {
            Text(
                text = text,
                color = colors.textPrimary,
                fontFamily = HindSiliguriFamily,
                fontSize = 18.sp,
                lineHeight = 27.sp
            )
        }
    }
}
