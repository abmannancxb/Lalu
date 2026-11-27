package com.lalu.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.ui.theme.HindSiliguriFamily
import com.lalu.app.ui.theme.LocalLaluColors

@Composable
fun ChatInputBar(
    text: String,
    isRunning: Boolean,
    onTextChange: (String) -> Unit,
    onPlusClick: () -> Unit,
    onMicClick: () -> Unit,
    onPrimaryActionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current
    var isFocused by remember { mutableStateOf(false) }
    val expanded = isFocused || text.isNotEmpty()
    val hasText = text.isNotBlank()

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(if (expanded) 30.dp else 34.dp),
        color = colors.card,
        border = BorderStroke(1.dp, colors.border)
    ) {
        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                InputTextField(
                    text = text,
                    onTextChange = onTextChange,
                    onFocusChange = { isFocused = it },
                    onImeSend = {
                        if (!isRunning && text.isNotBlank()) {
                            onPrimaryActionClick()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(
                        onClick = onPlusClick,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = "যোগ করুন",
                            tint = colors.textPrimary,
                            modifier = Modifier.size(25.dp)
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    IconButton(
                        onClick = onMicClick,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Mic,
                            contentDescription = "বলুন",
                            tint = colors.textPrimary,
                            modifier = Modifier.size(23.dp)
                        )
                    }

                    PrimaryActionButton(
                        isRunning = isRunning,
                        hasText = hasText,
                        onClick = onPrimaryActionClick
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IconButton(
                    onClick = onPlusClick,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(colors.userBubble)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "যোগ করুন",
                        tint = colors.textPrimary,
                        modifier = Modifier.size(25.dp)
                    )
                }

                InputTextField(
                    text = text,
                    onTextChange = onTextChange,
                    onFocusChange = { isFocused = it },
                    onImeSend = {
                        if (!isRunning && text.isNotBlank()) {
                            onPrimaryActionClick()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp)
                )

                IconButton(
                    onClick = onMicClick,
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Mic,
                        contentDescription = "বলুন",
                        tint = colors.textPrimary,
                        modifier = Modifier.size(23.dp)
                    )
                }

                PrimaryActionButton(
                    isRunning = isRunning,
                    hasText = hasText,
                    onClick = onPrimaryActionClick
                )
            }
        }
    }
}

@Composable
private fun InputTextField(
    text: String,
    onTextChange: (String) -> Unit,
    onFocusChange: (Boolean) -> Unit,
    onImeSend: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current

    Box(
        modifier = modifier,
        contentAlignment = Alignment.CenterStart
    ) {
        if (text.isEmpty()) {
            Text(
                text = "বলুন বা লিখুন",
                color = colors.textMuted,
                fontFamily = HindSiliguriFamily,
                fontSize = 18.sp
            )
        }
        BasicTextField(
            value = text,
            onValueChange = onTextChange,
            textStyle = TextStyle(
                color = colors.textPrimary,
                fontFamily = HindSiliguriFamily,
                fontSize = 18.sp,
                lineHeight = 25.sp
            ),
            maxLines = 5,
            cursorBrush = SolidColor(colors.accent),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions = KeyboardActions(onSend = { onImeSend() }),
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { onFocusChange(it.isFocused) }
        )
    }
}

@Composable
private fun PrimaryActionButton(
    isRunning: Boolean,
    hasText: Boolean,
    onClick: () -> Unit
) {
    val colors = LocalLaluColors.current
    val icon = when {
        isRunning -> Icons.Rounded.Stop
        hasText -> Icons.Rounded.ArrowUpward
        else -> Icons.Rounded.GraphicEq
    }
    val label = when {
        isRunning -> "থামান"
        hasText -> "পাঠান"
        else -> "বলুন"
    }

    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(colors.textPrimary)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = colors.background,
            modifier = Modifier.size(22.dp)
        )
    }
}
