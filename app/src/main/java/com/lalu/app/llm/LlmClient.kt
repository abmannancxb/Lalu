package com.lalu.app.llm

/**
 * Contract for Gemini function-calling backend proxy client.
 * Implemented in Phase 3 (proxy URL configured via Settings; never hardcodes an API key).
 */
interface LlmClient {
    suspend fun nextTurn(
        conversationHistory: List<Map<String, Any>>,
        screenContext: String? = null
    ): Result<LlmResponse>
}
