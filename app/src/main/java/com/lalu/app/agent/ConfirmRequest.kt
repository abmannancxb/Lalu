package com.lalu.app.agent

import java.util.UUID

data class ConfirmRequest(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val rows: List<Pair<String, String>>,
    val confirmLabel: String = "নিশ্চিত করুন",
    val cancelLabel: String = "বাতিল"
)
