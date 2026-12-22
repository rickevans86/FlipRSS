# HANDOFF

Agent: Codex. Task #63, assigned by Rick in chat.

Completed: masked FreshRSS GReader Auth-token sign-in alongside password login; username resolved via read-only user-info and matched to token identity before existing encrypted session persistence. Existing controller cancellation/account-switch safeguards reused. API-root `/api/` normalization preserves ingress/proxy prefix without duplication. README clarifies Auth vs ingress/write tokens; this client does not establish Home Assistant ingress sessions/cookies.

Branch/PR: codex/63-api-token-login; https://github.com/rickevans86/FlipRSS/pull/64. App/tests fb974406d626320a9de7baf42e8481aa543f2a7e; following commit updates records only.
Tests: hosted run https://github.com/rickevans86/FlipRSS/actions/runs/51053972831: testDebugUnitTest, lintDebug, assembleDebug and reader-dom PASS. Both AccountDialogTest emulator tests PASS: token mode needs no username; masking, method-switch/forget clearing and saved-instance restoration excluding the token. Functional/security JVM tests cover endpoint roots/prefixes/ports/escaping, GoogleLogin headers, malformed/rejected tokens, account identity, redirects, validated persistence/restoration, failed replacement and cancellation/sign-out. git diff --check PASS. No local SDK/full JDK; checks ran on existing hosted toolchain. No live owner server/token used.

Outstanding: full reading-flow FAILS on pre-existing SettingsDialog.kt:27 FlowRow NoSuchMethodError, also present in pre-task main run 50391477645. Reported separately as #65 (unassigned/proposed); do not attribute it to the new token tests. The FreshRSS tab has a direct Connect FreshRSS button; the Settings route is affected by #65.
Next action: Rick names independent reviewer/merges #64 and assigns #65. Codex authored; no independent review claimed. No merge or release performed. Main remains 9400d15.
Shared records updated: Yes. Remote synchronization: Confirmed.

Earlier work: Claude #61 article dates and #62 hosted runners are on main. Latest published v0.15.0/code19. Signing identity/backup requirements remain in PROJECT_STATE; never create another signing key merely because an ephemeral workspace lacks it.
