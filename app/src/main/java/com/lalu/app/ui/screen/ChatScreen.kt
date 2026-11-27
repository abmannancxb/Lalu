package com.lalu.app.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.lalu.app.agent.ChatMessage
import com.lalu.app.agent.FeedbackVote
import com.lalu.app.overlay.InAppFloatingOverlay
import com.lalu.app.ui.ChatUiState
import com.lalu.app.ui.components.AgentActivityRow
import com.lalu.app.ui.components.AgentStatusChip
import com.lalu.app.ui.components.AssistantMessageItem
import com.lalu.app.ui.components.ChatInputBar
import com.lalu.app.ui.components.ConfirmActionCard
import com.lalu.app.ui.components.EmptyChatState
import com.lalu.app.ui.components.LaluTopBar
import com.lalu.app.ui.components.LivePreviewCard
import com.lalu.app.ui.components.SummaryBottomSheet
import com.lalu.app.ui.components.UserMessageBubble
import com.lalu.app.ui.theme.LocalLaluColors
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(
    uiState: ChatUiState,
    onBackClick: () -> Unit,
    onNewChatClick: () -> Unit,
    onToggleThemeClick: () -> Unit,
    onInputChanged: (String) -> Unit,
    onSubmitCommand: (String?) -> Unit,
    onStopTask: () -> Unit,
    onVoiceMicClick: () -> Unit,
    onPlusClick: () -> Unit,
    onOpenSummary: (String?) -> Unit,
    onCloseSummary: () -> Unit,
    onConfirmDecision: (String, Boolean) -> Unit,
    onReadAloud: (String) -> Unit,
    onFeedbackVote: (String, FeedbackVote) -> Unit,
    onToggleSpeakerMute: () -> Unit,
    onShowMessage: (String) -> Unit,
    onSnackbarDismissed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalLaluColors.current
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val clipboardManager = LocalClipboardManager.current
    val snackbarHostState = remember { SnackbarHostState() }

    val showScrollToBottom by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val lastVisible = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            layoutInfo.totalItemsCount > 0 && lastVisible < layoutInfo.totalItemsCount - 1
        }
    }

    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.lastIndex)
        }
    }

    LaunchedEffect(uiState.snackbarMessage) {
        val message = uiState.snackbarMessage
        if (!message.isNullOrBlank()) {
            snackbarHostState.showSnackbar(message)
            onSnackbarDismissed()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .imePadding()
        ) {
            LaluTopBar(
                title = uiState.chatTitle,
                isDarkTheme = uiState.isDarkTheme,
                onBackClick = onBackClick,
                onNewChatClick = onNewChatClick,
                onToggleThemeClick = onToggleThemeClick
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (uiState.messages.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        EmptyChatState(
                            onSuggestionClick = { prompt -> onSubmitCommand(prompt) }
                        )
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 20.dp,
                            end = 20.dp,
                            top = 8.dp,
                            bottom = 24.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        items(uiState.messages, key = { it.id }) { message ->
                            when (message) {
                                is ChatMessage.User -> {
                                    UserMessageBubble(text = message.text)
                                }
                                is ChatMessage.Activity -> {
                                    AgentActivityRow(
                                        label = message.currentLabel,
                                        status = message.status,
                                        onClick = { onOpenSummary(message.id) }
                                    )
                                }
                                is ChatMessage.Preview -> {
                                    LivePreviewCard(data = message.data)
                                }
                                is ChatMessage.Confirm -> {
                                    ConfirmActionCard(
                                        request = message.request,
                                        status = message.status,
                                        onCancelClick = { onConfirmDecision(message.id, false) },
                                        onConfirmClick = { onConfirmDecision(message.id, true) }
                                    )
                                }
                                is ChatMessage.Assistant -> {
                                    AssistantMessageItem(
                                        text = message.text,
                                        feedback = message.feedback,
                                        onCopyClick = {
                                            clipboardManager.setText(AnnotatedString(message.text))
                                            onShowMessage("কপি করা হয়েছে")
                                        },
                                        onReadAloudClick = { onReadAloud(message.text) },
                                        onThumbsUpClick = {
                                            onFeedbackVote(message.id, FeedbackVote.UP)
                                        },
                                        onThumbsDownClick = {
                                            onFeedbackVote(message.id, FeedbackVote.DOWN)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 12.dp)
                ) {
                    AnimatedVisibility(
                        visible = showScrollToBottom,
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        Surface(
                            onClick = {
                                coroutineScope.launch {
                                    if (uiState.messages.isNotEmpty()) {
                                        listState.animateScrollToItem(uiState.messages.lastIndex)
                                    }
                                }
                            },
                            shape = CircleShape,
                            color = colors.card,
                            border = BorderStroke(1.dp, colors.border),
                            shadowElevation = 6.dp,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.KeyboardArrowDown,
                                    contentDescription = "নিচে যান",
                                    tint = colors.textPrimary
                                )
                            }
                        }
                    }
                }
            }

            AgentStatusChip(
                visible = uiState.isRunning,
                currentAction = uiState.currentActionLabel,
                elapsedSeconds = uiState.elapsedSeconds,
                onClick = { onOpenSummary(null) }
            )

            ChatInputBar(
                text = uiState.inputText,
                isRunning = uiState.isRunning,
                onTextChange = onInputChanged,
                onPlusClick = onPlusClick,
                onMicClick = onVoiceMicClick,
                onPrimaryActionClick = {
                    when {
                        uiState.isRunning -> onStopTask()
                        uiState.inputText.isNotBlank() -> onSubmitCommand(null)
                        else -> onVoiceMicClick()
                    }
                }
            )
        }

        InAppFloatingOverlay(
            state = uiState.overlayState,
            isMuted = uiState.isSpeakerMuted,
            onToggleMute = onToggleSpeakerMute,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .statusBarsPadding()
                .padding(top = 68.dp, end = 14.dp)
        )

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 84.dp)
        )

        if (uiState.summarySheetOpen) {
            SummaryBottomSheet(
                steps = uiState.summarySteps,
                status = uiState.summaryStatus,
                onDismiss = onCloseSummary
            )
        }
    }
}
