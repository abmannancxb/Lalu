package com.lalu.app.agent

import com.lalu.app.tools.ToolType
import java.util.UUID

data class AgentStep(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val kind: AgentStepKind,
    val toolType: ToolType? = null,
    val detail: String? = null,
    val timestampMs: Long = System.currentTimeMillis()
)
