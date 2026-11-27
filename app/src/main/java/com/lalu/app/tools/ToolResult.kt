package com.lalu.app.tools

data class ToolResult(
    val toolName: String,
    val success: Boolean,
    val output: String,
    val screenshotBytes: ByteArray? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ToolResult) return false
        return toolName == other.toolName &&
            success == other.success &&
            output == other.output &&
            screenshotBytes.contentEquals(other.screenshotBytes)
    }

    override fun hashCode(): Int {
        var result = toolName.hashCode()
        result = 31 * result + success.hashCode()
        result = 31 * result + output.hashCode()
        result = 31 * result + (screenshotBytes?.contentHashCode() ?: 0)
        return result
    }
}
