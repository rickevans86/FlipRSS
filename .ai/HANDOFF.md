# HANDOFF

Agent: Codex, Rick-assigned #65 Settings crash.
Completed: replaced all three Settings FlowRow calls with SettingsOptionsLayout, a stable Compose Layout with wrapping, spacing and RTL placement. Avoids the missing experimental FlowRow runtime method without changing Compose dependencies. Added emulator tests for opening Settings with an existing crash log, viewing/clearing it, theme/layout selection and large text.
In progress: hosted testDebugUnitTest/lintDebug/assembleDebug and emulator validation pending PR creation.
Branch/PR: codex/65-settings-crash, based on main9400d15; PR pending.
Tests: git diff --check passed; Android tests pending on hosted CI. Local toolchain unavailable. Prior emulator reports reproduced NoSuchMethodError at SettingsDialog.kt:27 before any fix.
Blockers: none for implementing/testing #65. No independent review or main merge claimed; Rick names reviewer/merges.
Related work: #63 token login PR64 awaits review. #66 unsigned release candidate PR67 passed release unit/lint/build/all720 assets but is unsigned and still contains this pre-fix Settings code; needs the fix integrated/rebuilt before publication. Original v0.15.0 signer unavailable; owner has a template signing-setup ZIP, not actual credentials; proposed ANDROID_* secret names are not yet consumed by workflows. Never publish unsigned/debug candidates or regenerate a key.
Shared records updated: Yes. Remote synchronization: Confirmed.
