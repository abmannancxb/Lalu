package com.lalu.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.ui.theme.HindSiliguriFamily
import com.lalu.app.ui.theme.LocalLaluColors
import com.lalu.app.ui.theme.NotoSerifBengaliFamily

private val DemoSuggestions = listOf(
    "ফেসবুক খুলে বন্ধুর সংখ্যা দেখাও",
    "বাংলাদেশের আজকের দশটা খবর দাও",
    "আমার জন্য একটা পণ্য কিনে দাও",
    "করিমকে কল করো"
)

@Composable
fun EmptyChatState(
    onSuggestionClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(colors.accent),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "L",
                color = Color.White,
                fontFamily = NotoSerifBengaliFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp
            )
        }

        Text(
            text = "আজ কী করে দেব?",
            color = colors.textPrimary,
            fontFamily = NotoSerifBengaliFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 32.sp,
            lineHeight = 42.sp
        )

        Text(
            text = "ফেজ ১ ডেমো — নিচের যেকোনো কাজ বা বাংলায় নিজের কমান্ড লিখে LALU কীভাবে কাজ করে দেখুন।",
            color = colors.textMuted,
            fontFamily = HindSiliguriFamily,
            fontSize = 15.sp,
            lineHeight = 22.sp
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DemoSuggestions.forEach { prompt ->
                Surface(
                    onClick = { onSuggestionClick(prompt) },
                    shape = RoundedCornerShape(16.dp),
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, colors.border),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 13.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = prompt,
                            color = colors.textPrimary,
                            fontFamily = HindSiliguriFamily,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}
