package com.lalu.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lalu.app.agent.ActivityRunStatus
import com.lalu.app.agent.AgentEvent
import com.lalu.app.agent.ChatMessage
import com.lalu.app.agent.ConfirmStatus
import com.lalu.app.agent.FakePhoneAgent
import com.lalu.app.agent.FeedbackVote
import com.lalu.app.agent.PhoneAgent
import com.lalu.app.overlay.OverlayAppState
import com.lalu.app.voice.VoiceController
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class ChatViewModel(
    private val agent: PhoneAgent = FakePhoneAgent(),
    private val voiceController: VoiceController? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    private var activeRunJob: Job? = null
    private var timerJob: Job? = null
    private var activeActivityId: String? = null
    private var pendingConfirmId: String? = null
    private var pendingConfirmDeferred: CompletableDeferred<Boolean>? = null

    fun onInputChanged(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    fun onToggleTheme() {
        _uiState.update { it.copy(isDarkTheme = !it.isDarkTheme) }
    }

    fun onToggleSpeakerMute() {
        val nextMuted = !_uiState.value.isSpeakerMuted
        voiceController?.setMuted(nextMuted)
        _uiState.update { it.copy(isSpeakerMuted = nextMuted) }
    }

    fun onReadAloud(text: String) {
        if (voiceController == null) {
            showToast("ভয়েস ইঞ্জিন প্রস্তুত নয়।")
            return
        }
        if (_uiState.value.isSpeakerMuted) {
            voiceController.setMuted(false)
            _uiState.update { it.copy(isSpeakerMuted = false) }
        }
        voiceController.speak(text)
    }

    fun onFeedbackVote(messageId: String, vote: FeedbackVote) {
        _uiState.update { state ->
            state.copy(
                messages = state.messages.map { msg ->
                    if (msg is ChatMessage.Assistant && msg.id == messageId) {
                        val toggled = if (msg.feedback == vote) FeedbackVote.NONE else vote
                        msg.copy(feedback = toggled)
                    } else {
                        msg
                    }
                }
            )
        }
    }

    fun onOpenSummary(activityId: String? = null) {
        _uiState.update {
            it.copy(
                activeSummaryActivityId = activityId ?: activeActivityId ?: it.activeSummaryActivityId,
                summarySheetOpen = true
            )
        }
    }

    fun onCloseSummary() {
        _uiState.update { it.copy(summarySheetOpen = false) }
    }

    fun onSnackbarDismissed() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }

    fun showToast(message: String) {
        _uiState.update { it.copy(snackbarMessage = message) }
    }

    fun onVoiceMicClicked() {
        showToast("বাংলা ভয়েস ইনপুট (bn-BD) ফেজ ৬-এ যুক্ত হবে। এখন লিখে বা সাজেশন ট্যাপ করে চেষ্টা করুন।")
    }

    fun onNewChat() {
        cancelRunningTask(appendStopMessage = false)
        voiceController?.stopSpeaking()
        activeActivityId = null
        _uiState.update { state ->
            ChatUiState(
                isDarkTheme = state.isDarkTheme,
                isSpeakerMuted = state.isSpeakerMuted
            )
        }
    }

    fun onSubmitCommand(rawText: String? = null) {
        val text = (rawText ?: _uiState.value.inputText).trim()
        if (text.isEmpty()) return

        if (_uiState.value.isRunning) {
            cancelRunningTask(appendStopMessage = false)
        }

        val isFirstUserMessage = _uiState.value.messages.none { it is ChatMessage.User }
        val userMsg = ChatMessage.User(text = text)

        _uiState.update { state ->
            state.copy(
                chatTitle = if (isFirstUserMessage) text else state.chatTitle,
                messages = state.messages + userMsg,
                inputText = "",
                isRunning = true,
                currentActionLabel = "কাজ শুরু হচ্ছে…",
                elapsedSeconds = 0L,
                overlayState = OverlayAppState(visible = false)
            )
        }

        startTimer()
        activeActivityId = null

        activeRunJob = viewModelScope.launch {
            try {
                agent.runCommand(
                    userText = text,
                    askConfirm = { request ->
                        val deferred = CompletableDeferred<Boolean>()
                        val confirmMessage = ChatMessage.Confirm(request = request)
                        pendingConfirmId = confirmMessage.id
                        pendingConfirmDeferred = deferred
                        _uiState.update { state ->
                            state.copy(
                                messages = state.messages + confirmMessage,
                                currentActionLabel = "আপনার নিশ্চিতকরণের অপেক্ষায়…"
                            )
                        }
                        deferred.await()
                    }
                ).collect { event ->
                    handleAgentEvent(event)
                }
            } catch (e: CancellationException) {
                throw e
            } finally {
                stopTimer()
                pendingConfirmDeferred = null
                pendingConfirmId = null
                _uiState.update { state ->
                    state.copy(
                        isRunning = false,
                        overlayState = OverlayAppState(visible = false)
                    )
                }
            }
        }
    }

    fun onConfirmDecision(confirmMessageId: String, confirmed: Boolean) {
        _uiState.update { state ->
            state.copy(
                messages = state.messages.map { msg ->
                    if (msg is ChatMessage.Confirm && msg.id == confirmMessageId) {
                        msg.copy(
                            status = if (confirmed) ConfirmStatus.CONFIRMED else ConfirmStatus.CANCELLED
                        )
                    } else {
                        msg
                    }
                }
            )
        }
        if (pendingConfirmId == confirmMessageId) {
            pendingConfirmDeferred?.complete(confirmed)
            pendingConfirmDeferred = null
            pendingConfirmId = null
        }
    }

    fun onStopTask() {
        cancelRunningTask(appendStopMessage = true)
    }

    private fun cancelRunningTask(appendStopMessage: Boolean) {
        val wasRunning = _uiState.value.isRunning
        pendingConfirmDeferred?.cancel()
        pendingConfirmDeferred = null
        val cancelledConfirmId = pendingConfirmId
        pendingConfirmId = null

        activeRunJob?.cancel()
        activeRunJob = null
        stopTimer()

        val currentActId = activeActivityId
        _uiState.update { state ->
            val updatedMessages = state.messages.map { msg ->
                when {
                    msg is ChatMessage.Activity && msg.id == currentActId && msg.status == ActivityRunStatus.RUNNING -> {
                        msg.copy(
                            currentLabel = "থামানো হয়েছে",
                            status = ActivityRunStatus.STOPPED
                        )
                    }
                    msg is ChatMessage.Confirm && msg.id == cancelledConfirmId && msg.status == ConfirmStatus.PENDING -> {
                        msg.copy(status = ConfirmStatus.CANCELLED)
                    }
                    else -> msg
                }
            }
            val finalMessages = if (appendStopMessage && wasRunning) {
                updatedMessages + ChatMessage.Assistant(text = "কাজটি থামানো হয়েছে।")
            } else {
                updatedMessages
            }
            state.copy(
                messages = finalMessages,
                isRunning = false,
                currentActionLabel = "",
                overlayState = OverlayAppState(visible = false)
            )
        }
    }

    private fun handleAgentEvent(event: AgentEvent) {
        when (event) {
            is AgentEvent.StepStarted -> {
                ensureActivityMessage(event.step.title)
                val actId = activeActivityId ?: return
                _uiState.update { state ->
                    state.copy(
                        currentActionLabel = event.step.title,
                        messages = state.messages.map { msg ->
                            if (msg is ChatMessage.Activity && msg.id == actId) {
                                msg.copy(currentLabel = event.step.title)
                            } else {
                                msg
                            }
                        }
                    )
                }
            }
            is AgentEvent.StepCompleted -> {
                val actId = activeActivityId ?: return
                _uiState.update { state ->
                    state.copy(
                        messages = state.messages.map { msg ->
                            if (msg is ChatMessage.Activity && msg.id == actId) {
                                msg.copy(steps = msg.steps + event.step)
                            } else {
                                msg
                            }
                        }
                    )
                }
            }
            is AgentEvent.OverlayUpdated -> {
                _uiState.update { it.copy(overlayState = event.overlayState) }
            }
            is AgentEvent.PreviewUpdated -> {
                val previewMsg = ChatMessage.Preview(data = event.preview)
                _uiState.update { state ->
                    state.copy(messages = state.messages + previewMsg)
                }
            }
            is AgentEvent.AssistantReply -> {
                val replyMsg = ChatMessage.Assistant(text = event.text)
                _uiState.update { state ->
                    state.copy(messages = state.messages + replyMsg)
                }
            }
            AgentEvent.TaskFinished -> {
                val actId = activeActivityId
                _uiState.update { state ->
                    state.copy(
                        isRunning = false,
                        overlayState = OverlayAppState(visible = false),
                        messages = state.messages.map { msg ->
                            if (msg is ChatMessage.Activity && msg.id == actId) {
                                val count = BengaliDigits.format(msg.steps.size)
                                msg.copy(
                                    currentLabel = "${count}টি ধাপ সম্পন্ন",
                                    status = ActivityRunStatus.COMPLETED
                                )
                            } else {
                                msg
                            }
                        }
                    )
                }
            }
        }
    }

    private fun ensureActivityMessage(initialLabel: String) {
        if (activeActivityId != null) return
        val newActivity = ChatMessage.Activity(
            currentLabel = initialLabel,
            status = ActivityRunStatus.RUNNING
        )
        activeActivityId = newActivity.id
        _uiState.update { state ->
            state.copy(
                activeSummaryActivityId = newActivity.id,
                messages = state.messages + newActivity
            )
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        val startMs = System.currentTimeMillis()
        timerJob = viewModelScope.launch {
            while (isActive) {
                val elapsed = (System.currentTimeMillis() - startMs) / 1000L
                _uiState.update { it.copy(elapsedSeconds = elapsed) }
                delay(500L)
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    override fun onCleared() {
        super.onCleared()
        cancelRunningTask(appendStopMessage = false)
        voiceController?.release()
    }
}
