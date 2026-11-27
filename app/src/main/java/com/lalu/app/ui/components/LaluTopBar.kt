package com.lalu.app.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.ui.theme.HindSiliguriFamily
import com.lalu.app.ui.theme.LocalLaluColors

@Composable
fun LaluTopBar(
    title: String,
    isDarkTheme: Boolean,
    onBackClick: () -> Unit,
    onNewChatClick: () -> Unit,
    onToggleThemeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current
    var menuExpanded by remember { mutableStateOf(false) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(60.dp)
            .padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "পিছনে",
                tint = colors.textPrimary
            )
        }

        Text(
            text = title,
            color = colors.textPrimary,
            fontFamily = HindSiliguriFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp)
        )

        IconButton(onClick = onNewChatClick) {
            Icon(
                imageVector = Icons.Outlined.Edit,
                contentDescription = "নতুন চ্যাট",
                tint = colors.textPrimary
            )
        }

        Box {
            IconButton(onClick = { menuExpanded = true }) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = "মেনু",
                    tint = colors.textPrimary
                )
            }

            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false },
                containerColor = colors.card
            ) {
                DropdownMenuItem(
                    text = {
                        Text(
                            text = if (isDarkTheme) "লাইট থিম চালু করুন" else "ডার্ক থিম চালু করুন",
                            color = colors.textPrimary,
                            fontFamily = HindSiliguriFamily,
                            fontSize = 15.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                            contentDescription = null,
                            tint = colors.textPrimary
                        )
                    },
                    onClick = {
                        menuExpanded = false
                        onToggleThemeClick()
                    }
                )
            }
        }
    }
}
