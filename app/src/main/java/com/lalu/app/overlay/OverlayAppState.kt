package com.lalu.app.overlay

import androidx.compose.ui.graphics.Color

data class OverlayAppState(
    val visible: Boolean = false,
    val appTitle: String = "অ্যাপ খুলছি…",
    val headerColor: Color = Color(0xFF555555),
    val showMockContent: Boolean = false,
    val statusCaption: String = "",
    val screenshotBytes: ByteArray? = null
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is OverlayAppState) return false
        return visible == other.visible &&
            appTitle == other.appTitle &&
            headerColor == other.headerColor &&
            showMockContent == other.showMockContent &&
            statusCaption == other.statusCaption &&
            screenshotBytes.contentEquals(other.screenshotBytes)
    }

    override fun hashCode(): Int {
        var result = visible.hashCode()
        result = 31 * result + appTitle.hashCode()
        result = 31 * result + headerColor.hashCode()
        result = 31 * result + showMockContent.hashCode()
        result = 31 * result + statusCaption.hashCode()
        result = 31 * result + (screenshotBytes?.contentHashCode() ?: 0)
        return result
    }
}
