package com.lalu.app.llm

sealed interface LlmResponse {
    data class ToolCall(
        val thought: String?,
        val toolName: String,
        val arguments: Map<String, String>
    ) : LlmResponse

    data class DirectReply(
        val text: String
    ) : LlmResponse
}
