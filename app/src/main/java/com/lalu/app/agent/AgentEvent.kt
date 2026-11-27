package com.lalu.app.agent

import com.lalu.app.overlay.OverlayAppState

sealed interface AgentEvent {
    data class StepStarted(val step: AgentStep) : AgentEvent
    data class StepCompleted(val step: AgentStep) : AgentEvent
    data class OverlayUpdated(val overlayState: OverlayAppState) : AgentEvent
    data class PreviewUpdated(val preview: PreviewCardData) : AgentEvent
    data class AssistantReply(val text: String) : AgentEvent
    data object TaskFinished : AgentEvent
}
