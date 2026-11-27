package com.lalu.app.agent

import androidx.compose.ui.graphics.Color
import com.lalu.app.overlay.OverlayAppState
import com.lalu.app.tools.ToolType
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FakePhoneAgent : PhoneAgent {

    override fun runCommand(
        userText: String,
        askConfirm: suspend (ConfirmRequest) -> Boolean
    ): Flow<AgentEvent> = flow {
        val normalized = userText.trim()
        delay(350)

        when {
            FACEBOOK_REGEX.containsMatchIn(normalized) -> {
                runFacebookScenario(this)
            }
            NEWS_REGEX.containsMatchIn(normalized) -> {
                runNewsScenario(this)
            }
            SHOP_REGEX.containsMatchIn(normalized) -> {
                runShoppingScenario(this, askConfirm)
            }
            CALL_REGEX.containsMatchIn(normalized) -> {
                runCallScenario(this, normalized, askConfirm)
            }
            ALARM_REGEX.containsMatchIn(normalized) -> {
                runAlarmScenario(this)
            }
            else -> {
                emit(
                    AgentEvent.AssistantReply(
                        buildGeneralAnswer(normalized)
                    )
                )
                emit(AgentEvent.TaskFinished)
            }
        }
    }

    private suspend fun runFacebookScenario(
        collector: kotlinx.coroutines.flow.FlowCollector<AgentEvent>
    ) {
        val steps = listOf(
            AgentStep(
                title = "ফোনের স্ক্রিন পড়ছি, ফেসবুক অ্যাপের আইকন খুঁজছি।",
                kind = AgentStepKind.THOUGHT
            ),
            AgentStep(
                title = "ফেসবুক অ্যাপ খুলেছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.OPEN_APP,
                detail = "open_app(\"com.facebook.katana\")"
            ),
            AgentStep(
                title = "প্রোফাইল ট্যাব খুঁজছি।",
                kind = AgentStepKind.THOUGHT
            ),
            AgentStep(
                title = "প্রোফাইল ট্যাবে ট্যাপ করেছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.TAP,
                detail = "tap_text(\"Profile\")"
            ),
            AgentStep(
                title = "স্ক্রিন পড়েছি: বন্ধুর সংখ্যা",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.READ_SCREEN,
                detail = "read_screen() -> 418 friends"
            )
        )

        collector.emit(
            AgentEvent.OverlayUpdated(
                OverlayAppState(
                    visible = true,
                    appTitle = "অ্যাপ খুলছি…",
                    headerColor = Color(0xFF555555),
                    showMockContent = false
                )
            )
        )

        steps.forEachIndexed { index, step ->
            collector.emit(AgentEvent.StepStarted(step))
            if (index == 1) {
                collector.emit(
                    AgentEvent.OverlayUpdated(
                        OverlayAppState(
                            visible = true,
                            appTitle = "Facebook",
                            headerColor = Color(0xFF1877F2),
                            showMockContent = true,
                            statusCaption = "প্রোফাইল লোড হচ্ছে…"
                        )
                    )
                )
                collector.emit(
                    AgentEvent.PreviewUpdated(
                        PreviewCardData(
                            title = "Facebook",
                            subtitle = "com.facebook.katana • লাইভ স্ক্রিনশট (ডেমো)",
                            accentColor = Color(0xFF1877F2),
                            previewLines = listOf("প্রোফাইল পেজ খোলা হয়েছে", "বন্ধু তালিকা পড়া হচ্ছে")
                        )
                    )
                )
            } else if (index == 4) {
                collector.emit(
                    AgentEvent.OverlayUpdated(
                        OverlayAppState(
                            visible = true,
                            appTitle = "Facebook",
                            headerColor = Color(0xFF1877F2),
                            showMockContent = true,
                            statusCaption = "বন্ধুর সংখ্যা: ৪১৮ জন"
                        )
                    )
                )
            }
            delay(1050)
            collector.emit(AgentEvent.StepCompleted(step))
        }

        collector.emit(AgentEvent.OverlayUpdated(OverlayAppState(visible = false)))
        collector.emit(
            AgentEvent.AssistantReply(
                "ডেমো ফলাফল: আপনার ফেসবুক প্রোফাইলে মোট ৪১৮ জন বন্ধু আছে। ফেজ ২ ও ৩ যুক্ত হলে আসল স্ক্রিন থেকে সংখ্যাটি পড়ে বলা হবে।"
            )
        )
        collector.emit(AgentEvent.TaskFinished)
    }

    private suspend fun runNewsScenario(
        collector: kotlinx.coroutines.flow.FlowCollector<AgentEvent>
    ) {
        val steps = listOf(
            AgentStep(
                title = "LALU ব্রাউজার খুলছি।",
                kind = AgentStepKind.THOUGHT
            ),
            AgentStep(
                title = "খবরের সাইট খুলেছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.BROWSER,
                detail = "open_url(\"https://www.prothomalo.com\")"
            ),
            AgentStep(
                title = "পেজের শিরোনামগুলো পড়েছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.READ_SCREEN,
                detail = "read_page() -> ১০টি প্রধান শিরোনাম"
            ),
            AgentStep(
                title = "আরেকটি সূত্রে মিলিয়েছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.BROWSER,
                detail = "open_url(\"https://www.bbc.com/bengali\")"
            ),
            AgentStep(
                title = "দশটা খবর গুছিয়েছি।",
                kind = AgentStepKind.THOUGHT
            )
        )

        collector.emit(
            AgentEvent.OverlayUpdated(
                OverlayAppState(
                    visible = true,
                    appTitle = "অ্যাপ খুলছি…",
                    headerColor = Color(0xFF555555),
                    showMockContent = false
                )
            )
        )

        steps.forEachIndexed { index, step ->
            collector.emit(AgentEvent.StepStarted(step))
            if (index == 1) {
                collector.emit(
                    AgentEvent.OverlayUpdated(
                        OverlayAppState(
                            visible = true,
                            appTitle = "বাংলা খবর",
                            headerColor = Color(0xFFC62828),
                            showMockContent = true,
                            statusCaption = "আজকের শীর্ষ সংবাদ"
                        )
                    )
                )
                collector.emit(
                    AgentEvent.PreviewUpdated(
                        PreviewCardData(
                            title = "LALU ব্রাউজার",
                            subtitle = "খবরের পোর্টাল • লাইভ ভিউ (ডেমো)",
                            accentColor = Color(0xFFC62828),
                            previewLines = listOf("শীর্ষ সংবাদ শিরোনাম সংগ্রহ চলছে…")
                        )
                    )
                )
            }
            delay(1050)
            collector.emit(AgentEvent.StepCompleted(step))
        }

        collector.emit(AgentEvent.OverlayUpdated(OverlayAppState(visible = false)))
        collector.emit(
            AgentEvent.AssistantReply(
                "আজকের শীর্ষ খবর (ডেমো):\n" +
                    "১। ঢাকায় সকাল থেকে মেঘলা আকাশ ও হালকা বৃষ্টির সম্ভাবনা।\n" +
                    "২। নতুন প্রযুক্তি উদ্যোক্তাদের জন্য বিশেষ সহায়তা তহবিল ঘোষণা।\n" +
                    "৩। আসন্ন সিরিজের জন্য বাংলাদেশ দলের প্রস্তুতি ক্যাম্প শুরু।\n" +
                    "…ফেজ ৫-এ LALU ব্রাউজার থেকে সরাসরি আসল ১০টি শিরোনাম এনে দেওয়া হবে।"
            )
        )
        collector.emit(AgentEvent.TaskFinished)
    }

    private suspend fun runShoppingScenario(
        collector: kotlinx.coroutines.flow.FlowCollector<AgentEvent>,
        askConfirm: suspend (ConfirmRequest) -> Boolean
    ) {
        val steps = listOf(
            AgentStep(
                title = "LALU ব্রাউজার খুলছি।",
                kind = AgentStepKind.THOUGHT
            ),
            AgentStep(
                title = "দোকানের সাইট খুলেছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.BROWSER,
                detail = "open_url(\"https://shop.example.com\")"
            ),
            AgentStep(
                title = "পণ্য খুঁজেছি ও দাম মিলিয়েছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.READ_SCREEN,
                detail = "compare_prices() -> সেরা রেটিং ৪.৮★"
            ),
            AgentStep(
                title = "সেরা অপশন বেছেছি।",
                kind = AgentStepKind.THOUGHT
            ),
            AgentStep(
                title = "কার্টে যোগ করেছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.SHOPPING_CART,
                detail = "tap_text(\"Add to Cart\")"
            )
        )

        collector.emit(
            AgentEvent.OverlayUpdated(
                OverlayAppState(
                    visible = true,
                    appTitle = "অ্যাপ খুলছি…",
                    headerColor = Color(0xFF555555),
                    showMockContent = false
                )
            )
        )

        steps.forEachIndexed { index, step ->
            collector.emit(AgentEvent.StepStarted(step))
            if (index == 1) {
                collector.emit(
                    AgentEvent.OverlayUpdated(
                        OverlayAppState(
                            visible = true,
                            appTitle = "অনলাইন দোকান",
                            headerColor = Color(0xFF2E7D32),
                            showMockContent = true,
                            statusCaption = "পণ্য ও দাম যাচাই চলছে"
                        )
                    )
                )
                collector.emit(
                    AgentEvent.PreviewUpdated(
                        PreviewCardData(
                            title = "LALU ব্রাউজার",
                            subtitle = "অনলাইন শপ • চেকআউট প্রিভিউ (ডেমো)",
                            accentColor = Color(0xFF2E7D32),
                            previewLines = listOf("কার্টে পণ্য যোগ করা হয়েছে")
                        )
                    )
                )
            }
            delay(1000)
            collector.emit(AgentEvent.StepCompleted(step))
        }

        val confirmStep = AgentStep(
            title = "অর্ডার নিশ্চিতকরণের অপেক্ষায়",
            kind = AgentStepKind.ACTION,
            toolType = ToolType.CONFIRM,
            detail = "ask_confirm(\"অর্ডার নিশ্চিত করবেন?\")"
        )
        collector.emit(AgentEvent.StepStarted(confirmStep))
        collector.emit(
            AgentEvent.AssistantReply(
                "পণ্যটি কার্টে যোগ করেছি। অর্ডার নিশ্চিত করার আগে আপনার অনুমতি প্রয়োজন।"
            )
        )

        val approved = askConfirm(
            ConfirmRequest(
                title = "এই অর্ডারটি নিশ্চিত করবেন?",
                rows = listOf(
                    "পণ্য" to "ওয়্যারলেস ইয়ারবাডস (ডেমো)",
                    "মোট দাম" to "৳ ১,৮৫০",
                    "ঠিকানা" to "ধানমন্ডি, ঢাকা"
                )
            )
        )
        collector.emit(AgentEvent.StepCompleted(confirmStep))
        collector.emit(AgentEvent.OverlayUpdated(OverlayAppState(visible = false)))

        if (approved) {
            collector.emit(
                AgentEvent.AssistantReply(
                    "অর্ডার নিশ্চিত করা হয়েছে (ফেজ ১ ডেমো — কোনো আসল পেমেন্ট বা অর্ডার করা হয়নি)।"
                )
            )
        } else {
            collector.emit(
                AgentEvent.AssistantReply(
                    "অর্ডার বাতিল করেছি। কিছু কেনা হয়নি।"
                )
            )
        }
        collector.emit(AgentEvent.TaskFinished)
    }

    private suspend fun runCallScenario(
        collector: kotlinx.coroutines.flow.FlowCollector<AgentEvent>,
        userText: String,
        askConfirm: suspend (ConfirmRequest) -> Boolean
    ) {
        val contactName = extractContactHint(userText)
        val demoNumber = "+880 1712-345678"

        val steps = listOf(
            AgentStep(
                title = "কন্টাক্ট তালিকা থেকে \"$contactName\" খুঁজছি।",
                kind = AgentStepKind.THOUGHT
            ),
            AgentStep(
                title = "কন্টাক্ট খুঁজে পেয়েছি: $contactName",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.SEARCH,
                detail = "find_contact(\"$contactName\") -> $demoNumber"
            )
        )

        collector.emit(
            AgentEvent.OverlayUpdated(
                OverlayAppState(
                    visible = true,
                    appTitle = "ডায়ালার",
                    headerColor = Color(0xFF1565C0),
                    showMockContent = true,
                    statusCaption = "$contactName\n$demoNumber"
                )
            )
        )

        steps.forEach { step ->
            collector.emit(AgentEvent.StepStarted(step))
            delay(950)
            collector.emit(AgentEvent.StepCompleted(step))
        }

        val confirmStep = AgentStep(
            title = "কল করার আগে অনুমতি চাইছি",
            kind = AgentStepKind.ACTION,
            toolType = ToolType.PHONE_CALL,
            detail = "ask_confirm(\"Call $contactName $demoNumber?\")"
        )
        collector.emit(AgentEvent.StepStarted(confirmStep))

        val approved = askConfirm(
            ConfirmRequest(
                title = "$contactName ($demoNumber)-কে কল করবেন?",
                rows = listOf(
                    "কাজ" to "ফোন কল",
                    "নাম" to contactName,
                    "নম্বর" to demoNumber
                )
            )
        )
        collector.emit(AgentEvent.StepCompleted(confirmStep))
        collector.emit(AgentEvent.OverlayUpdated(OverlayAppState(visible = false)))

        if (approved) {
            collector.emit(
                AgentEvent.AssistantReply(
                    "$contactName ($demoNumber)-এ কল শুরু করার অনুমতি পেয়েছি (ফেজ ১ ডেমো — আসল কল ফেজ ৪-এ যুক্ত হবে)।"
                )
            )
        } else {
            collector.emit(
                AgentEvent.AssistantReply(
                    "কল বাতিল করা হয়েছে।"
                )
            )
        }
        collector.emit(AgentEvent.TaskFinished)
    }

    private suspend fun runAlarmScenario(
        collector: kotlinx.coroutines.flow.FlowCollector<AgentEvent>
    ) {
        val steps = listOf(
            AgentStep(
                title = "ঘড়ির অ্যাপ খুলছি।",
                kind = AgentStepKind.THOUGHT
            ),
            AgentStep(
                title = "ঘড়ির অ্যাপ খুলেছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.OPEN_APP,
                detail = "open_app(\"com.google.android.deskclock\")"
            ),
            AgentStep(
                title = "অ্যালার্মের সময় বসিয়েছি",
                kind = AgentStepKind.ACTION,
                toolType = ToolType.TAP,
                detail = "tap_text(\"Save\")"
            )
        )

        collector.emit(
            AgentEvent.OverlayUpdated(
                OverlayAppState(
                    visible = true,
                    appTitle = "ঘড়ি",
                    headerColor = Color(0xFF455A64),
                    showMockContent = true,
                    statusCaption = "অ্যালার্ম সেট হচ্ছে…"
                )
            )
        )

        steps.forEach { step ->
            collector.emit(AgentEvent.StepStarted(step))
            delay(950)
            collector.emit(AgentEvent.StepCompleted(step))
        }

        collector.emit(AgentEvent.OverlayUpdated(OverlayAppState(visible = false)))
        collector.emit(
            AgentEvent.AssistantReply(
                "অ্যালার্ম ঠিক করা হয়েছে (ফেজ ১ ডেমো)।"
            )
        )
        collector.emit(AgentEvent.TaskFinished)
    }

    private fun extractContactHint(text: String): String {
        val cleaned = text
            .replace(Regex("(কল|ফোন|করো|করুন|দাও|দিন|call|phone|please)", RegexOption.IGNORE_CASE), "")
            .replace(Regex("(কে|রে)$"), "")
            .trim()
        return if (cleaned.isNotBlank() && cleaned.length <= 24) cleaned else "করিম"
    }

    private fun buildGeneralAnswer(prompt: String): String {
        return "আপনার বার্তা পেয়েছি: \"$prompt\"।\n\n" +
            "এখন ফেজ ১ (ডেমো এজেন্ট) চলছে, তাই সাধারণ প্রশ্নের সরাসরি উত্তর এখানে দেখাচ্ছি। " +
            "অ্যাপ কন্ট্রোল ও কনফার্ম কার্ড দেখতে লিখুন: \"ফেসবুক খুলে বন্ধুর সংখ্যা দেখাও\", " +
            "\"বাংলাদেশের আজকের দশটা খবর দাও\", \"আমার জন্য একটা পণ্য কিনে দাও\", অথবা \"করিমকে কল করো\"।"
    }

    private companion object {
        val FACEBOOK_REGEX = Regex("ফেসবুক|facebook", RegexOption.IGNORE_CASE)
        val NEWS_REGEX = Regex("খবর|নিউজ|news", RegexOption.IGNORE_CASE)
        val SHOP_REGEX = Regex("কিন|কেন|shop|buy|অর্ডার", RegexOption.IGNORE_CASE)
        val CALL_REGEX = Regex("কল|ফোন|call", RegexOption.IGNORE_CASE)
        val ALARM_REGEX = Regex("অ্যালার্ম|এলার্ম|alarm", RegexOption.IGNORE_CASE)
    }
}
