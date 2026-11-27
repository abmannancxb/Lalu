package com.lalu.app.agent

import java.util.UUID

sealed interface ChatMessage {
    val id: String

    data class User(
        override val id: String = UUID.randomUUID().toString(),
        val text: String
    ) : ChatMessage

    data class Activity(
        override val id: String = UUID.randomUUID().toString(),
        val currentLabel: String,
        val steps: List<AgentStep> = emptyList(),
        val status: ActivityRunStatus = ActivityRunStatus.RUNNING
    ) : ChatMessage

    data class Preview(
        override val id: String = UUID.randomUUID().toString(),
        val data: PreviewCardData
    ) : ChatMessage

    data class Confirm(
        override val id: String = UUID.randomUUID().toString(),
        val request: ConfirmRequest,
        val status: ConfirmStatus = ConfirmStatus.PENDING
    ) : ChatMessage

    data class Assistant(
        override val id: String = UUID.randomUUID().toString(),
        val text: String,
        val feedback: FeedbackVote = FeedbackVote.NONE
    ) : ChatMessage
}
