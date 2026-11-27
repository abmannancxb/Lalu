package com.lalu.app.tools

/**
 * Dispatches one tool call per agent step.
 * Concrete ADB, phone task, and browser tools are wired in Phases 2, 4, and 5.
 */
interface PhoneToolExecutor {
    suspend fun execute(toolName: String, arguments: Map<String, String>): ToolResult
}
