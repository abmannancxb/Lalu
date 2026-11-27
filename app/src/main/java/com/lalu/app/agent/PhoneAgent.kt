package com.lalu.app.agent

import kotlinx.coroutines.flow.Flow

/**
 * Core phone agent contract.
 * Phase 1 uses FakePhoneAgent; Phase 3 swaps in the real Gemini function-calling agent loop.
 */
interface PhoneAgent {
    fun runCommand(
        userText: String,
        askConfirm: suspend (ConfirmRequest) -> Boolean
    ): Flow<AgentEvent>
}
