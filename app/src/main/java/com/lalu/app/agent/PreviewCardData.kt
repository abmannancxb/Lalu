package com.lalu.app.agent

import androidx.compose.ui.graphics.Color

data class PreviewCardData(
    val title: String,
    val subtitle: String,
    val accentColor: Color,
    val previewLines: List<String> = emptyList(),
    val screenshotBytes: ByteArray? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is PreviewCardData) return false
        return title == other.title &&
            subtitle == other.subtitle &&
            accentColor == other.accentColor &&
            previewLines == other.previewLines &&
            screenshotBytes.contentEquals(other.screenshotBytes)
    }

    override fun hashCode(): Int {
        var result = title.hashCode()
        result = 31 * result + subtitle.hashCode()
        result = 31 * result + accentColor.hashCode()
        result = 31 * result + previewLines.hashCode()
        result = 31 * result + (screenshotBytes?.contentHashCode() ?: 0)
        return result
    }
}
