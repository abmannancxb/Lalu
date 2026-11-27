package com.lalu.app.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lalu.app.ui.theme.HindSiliguriFamily
import kotlin.math.roundToInt

private val OverlayBorderGreen = Color(0xFF4CAF50)
private val OverlaySkeletonLight = Color(0xFFE3E5E8)
private val OverlaySkeletonMid = Color(0xFFDADDE2)
private val OverlaySkeletonDark = Color(0xFFC9CED6)

@Composable
fun InAppFloatingOverlay(
    state: OverlayAppState,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    modifier: Modifier = Modifier
) {
    var offsetX by remember(state.visible) { mutableFloatStateOf(0f) }
    var offsetY by remember(state.visible) { mutableFloatStateOf(0f) }

    AnimatedVisibility(
        visible = state.visible,
        enter = fadeIn() + scaleIn(initialScale = 0.92f),
        exit = fadeOut() + scaleOut(targetScale = 0.92f),
        modifier = modifier
            .offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    offsetX += dragAmount.x
                    offsetY += dragAmount.y
                }
            }
    ) {
        val shape = RoundedCornerShape(20.dp)
        Box(
            modifier = Modifier
                .width(168.dp)
                .height(296.dp)
                .shadow(elevation = 14.dp, shape = shape)
                .clip(shape)
                .background(Color.White)
                .border(width = 3.dp, color = OverlayBorderGreen, shape = shape)
                .semantics { contentDescription = "লাইভ স্ক্রিন ওভারলে" }
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(state.headerColor)
                        .padding(start = 10.dp, end = 38.dp, top = 9.dp, bottom = 9.dp)
                ) {
                    Text(
                        text = state.appTitle,
                        color = Color.White,
                        fontFamily = HindSiliguriFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (state.showMockContent) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(9.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            repeat(3) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(60.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(OverlaySkeletonMid)
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.72f)
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(OverlaySkeletonLight)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(98.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(OverlaySkeletonDark),
                            contentAlignment = Alignment.Center
                        ) {
                            if (state.statusCaption.isNotBlank()) {
                                Text(
                                    text = state.statusCaption,
                                    color = Color(0xFF2B2E34),
                                    fontFamily = HindSiliguriFamily,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 11.sp,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(OverlaySkeletonLight)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.55f)
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(OverlaySkeletonLight)
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "লাইভ ভিউ (ডেমো)",
                            color = Color(0xFF6B7280),
                            fontFamily = HindSiliguriFamily,
                            fontSize = 10.sp
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                strokeWidth = 2.5.dp,
                                color = OverlayBorderGreen
                            )
                            Text(
                                text = "অ্যাপ চালু হচ্ছে…",
                                color = Color(0xFF555555),
                                fontFamily = HindSiliguriFamily,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(5.dp)
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(Color(0x8C000000))
                    .clickable(onClick = onToggleMute),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isMuted) {
                        Icons.AutoMirrored.Rounded.VolumeOff
                    } else {
                        Icons.AutoMirrored.Rounded.VolumeUp
                    },
                    contentDescription = if (isMuted) "সাউন্ড চালু করুন" else "সাউন্ড বন্ধ করুন",
                    tint = Color.White,
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}
