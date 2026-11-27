package com.lalu.app.ui

import com.lalu.app.agent.ActivityRunStatus
import com.lalu.app.agent.AgentStep
import com.lalu.app.agent.ChatMessage
import com.lalu.app.overlay.OverlayAppState

data class ChatUiState(
    val chatTitle: String = "LALU",
    val messages: List<ChatMessage> = emptyList(),
    val inputText: String = "",
    val isDarkTheme: Boolean = true,
    val isRunning: Boolean = false,
    val currentActionLabel: String = "",
    val elapsedSeconds: Long = 0L,
    val overlayState: OverlayAppState = OverlayAppState(),
    val isSpeakerMuted: Boolean = false,
    val activeSummaryActivityId: String? = null,
    val summarySheetOpen: Boolean = false,
    val snackbarMessage: String? = null
) {
    val activeSummaryActivity: ChatMessage.Activity?
        get() {
            val targetId = activeSummaryActivityId
            return if (targetId != null) {
                messages.filterIsInstance<ChatMessage.Activity>().find { it.id == targetId }
            } else {
                messages.filterIsInstance<ChatMessage.Activity>().lastOrNull()
            }
        }

    val summarySteps: List<AgentStep>
        get() = activeSummaryActivity?.steps ?: emptyList()

    val summaryStatus: ActivityRunStatus
        get() = activeSummaryActivity?.status ?: ActivityRunStatus.COMPLETED
}
