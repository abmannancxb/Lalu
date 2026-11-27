/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

const PHASE_1_PACKAGES = [
  {
    pkg: 'Gradle & CI',
    files: [
      'settings.gradle.kts',
      'build.gradle.kts',
      'gradle/libs.versions.toml',
      'gradle/wrapper/gradle-wrapper.properties',
      'gradlew / gradlew.bat',
      'app/build.gradle.kts',
      '.github/workflows/android.yml',
    ],
  },
  {
    pkg: 'com.lalu.app.ui',
    files: [
      'theme/LaluColors.kt, LaluTypography.kt, LaluTheme.kt',
      'ChatUiState.kt, ChatViewModel.kt, ChatViewModelFactory.kt, BengaliDigits.kt',
      'screen/ChatScreen.kt',
      'components/LaluTopBar.kt, EmptyChatState.kt, UserMessageBubble.kt, AssistantMessageItem.kt',
      'components/AgentActivityRow.kt, LivePreviewCard.kt, ConfirmActionCard.kt',
      'components/AgentStatusChip.kt, ChatInputBar.kt, SummaryBottomSheet.kt',
    ],
  },
  {
    pkg: 'com.lalu.app.agent',
    files: [
      'PhoneAgent.kt, FakePhoneAgent.kt',
      'ChatMessage.kt, AgentEvent.kt, AgentStep.kt, AgentStepKind.kt',
      'ConfirmRequest.kt, ConfirmStatus.kt, PreviewCardData.kt, ActivityRunStatus.kt, FeedbackVote.kt',
    ],
  },
  {
    pkg: 'com.lalu.app.overlay',
    files: [
      'InAppFloatingOverlay.kt',
      'OverlayAppState.kt',
      'OverlayPermissionHelper.kt',
    ],
  },
  {
    pkg: 'com.lalu.app.{adb, tools, llm, voice}',
    files: [
      'adb/AdbClient.kt, AdbConnectionState.kt',
      'tools/PhoneToolExecutor.kt, ToolType.kt, ToolResult.kt',
      'llm/LlmClient.kt, LlmResponse.kt',
      'voice/VoiceController.kt, BengaliVoiceSpeaker.kt',
    ],
  },
];

export default function App() {
  return (
    <div className="min-h-screen bg-[#121212] text-[#F3F1EA] px-6 py-10">
      <div className="max-w-2xl mx-auto space-y-6">
        <div className="flex items-center gap-3">
          <div className="w-10 h-10 rounded-full bg-[#C15F3C] text-white flex items-center justify-center font-serif text-xl font-semibold">
            L
          </div>
          <div>
            <h1 className="text-xl font-semibold tracking-tight">LALU — Native Android Project</h1>
            <p className="text-sm text-[#A19F96]">
              Kotlin · Jetpack Compose · Material3 · minSdk 30 · targetSdk 34
            </p>
          </div>
        </div>

        <div className="rounded-2xl bg-[#1E1E1E] border border-[#2E2E2D] p-5 space-y-2">
          <p className="text-sm font-medium text-[#6FBF8B]">Phase 1 Complete</p>
          <p className="text-sm text-[#A19F96] leading-relaxed">
            This workspace contains the native Android Kotlin/Compose project files ready to push
            to GitHub and build with <code className="text-[#F3F1EA]">./gradlew assembleDebug</code>{' '}
            or GitHub Actions. Open the Code tab to inspect or export the Android project.
          </p>
        </div>

        <div className="space-y-3">
          {PHASE_1_PACKAGES.map((group) => (
            <div
              key={group.pkg}
              className="rounded-2xl bg-[#1E1E1E] border border-[#2E2E2D] p-4 space-y-1.5"
            >
              <h2 className="text-sm font-semibold text-[#F3F1EA]">{group.pkg}</h2>
              <ul className="space-y-1 text-xs text-[#A19F96] font-mono">
                {group.files.map((item) => (
                  <li key={item}>{item}</li>
                ))}
              </ul>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
