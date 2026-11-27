package com.lalu.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lalu.app.ui.ChatViewModel
import com.lalu.app.ui.ChatViewModelFactory
import com.lalu.app.ui.screen.ChatScreen
import com.lalu.app.ui.theme.LaluTheme

class MainActivity : ComponentActivity() {

    private val chatViewModel: ChatViewModel by viewModels {
        ChatViewModelFactory(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val uiState by chatViewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(uiState.isDarkTheme) {
                val barStyle = if (uiState.isDarkTheme) {
                    SystemBarStyle.dark(Color.TRANSPARENT)
                } else {
                    SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                }
                enableEdgeToEdge(
                    statusBarStyle = barStyle,
                    navigationBarStyle = barStyle
                )
            }

            LaluTheme(darkTheme = uiState.isDarkTheme) {
                ChatScreen(
                    uiState = uiState,
                    onBackClick = {
                        if (uiState.messages.isNotEmpty()) {
                            chatViewModel.onNewChat()
                        } else {
                            finish()
                        }
                    },
                    onNewChatClick = chatViewModel::onNewChat,
                    onToggleThemeClick = chatViewModel::onToggleTheme,
                    onInputChanged = chatViewModel::onInputChanged,
                    onSubmitCommand = chatViewModel::onSubmitCommand,
                    onStopTask = chatViewModel::onStopTask,
                    onVoiceMicClick = chatViewModel::onVoiceMicClicked,
                    onPlusClick = {
                        chatViewModel.showToast("অ্যাটাচমেন্ট ও সেটআপ অপশন পরবর্তী ফেজে যুক্ত হবে।")
                    },
                    onOpenSummary = chatViewModel::onOpenSummary,
                    onCloseSummary = chatViewModel::onCloseSummary,
                    onConfirmDecision = chatViewModel::onConfirmDecision,
                    onReadAloud = chatViewModel::onReadAloud,
                    onFeedbackVote = chatViewModel::onFeedbackVote,
                    onToggleSpeakerMute = chatViewModel::onToggleSpeakerMute,
                    onShowMessage = chatViewModel::showToast,
                    onSnackbarDismissed = chatViewModel::onSnackbarDismissed
                )
            }
        }
    }
}
