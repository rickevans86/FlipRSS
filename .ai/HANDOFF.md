# HANDOFF

AI responsible: Claude. Issue #62, authorized by Rick in-session (direct-to-main). Claude authored this change and does not review it — Rick names the reviewer.

Completed (unblock CI — GitHub-hosted runners):
- The Android `build` job was pinned to runs-on [SelfHosted, Windows]; with that runner offline, pushes sat queued indefinitely (commit 25ca755 queued since ~21:09 Dec 17; earlier pushes too).
- .github/workflows/android.yml: build → ubuntu-latest (PowerShell steps converted to bash: $GITHUB_OUTPUT echo, removed shell: powershell, .\gradlew.bat → ./gradlew). reading-flow (emulator connected tests) → ubuntu-latest with the standard Enable-KVM step; its if-guard (X64 + Linux/macOS) now passes so the emulator tests actually run (previously skipped on the Windows host). reader-dom already ubuntu-latest, unchanged.
- No job now depends on the self-hosted runner. GeckoView (maven.mozilla.org) and the Android SDK resolve on GitHub-hosted runners.

Files changed: .github/workflows/android.yml.

Release publishing: publish-previews.yml was already ubuntu-latest and still publishes a pre-built, pre-signed APK from .release/previews.json — unchanged. This change only fixes the stuck build/test CI; it does not build or sign a release.

Tests: workflow YAML validated (parses; all three jobs ubuntu-latest). The real check is the GitHub Actions run triggered by this push to main — watch that build/reading-flow/reader-dom now start on GitHub-hosted runners instead of queueing. The pending builds for #61 (published date) and earlier land in this run.

Status: pending code on main not yet released includes #61 (published date), #55 (crash log) and #56 (JSON Feed) are already in v0.15.0. Latest published release v0.15.0.

Next action: confirm the new run on main goes green on GitHub-hosted runners; if the emulator job is flaky/slow, consider dropping reading-flow back to a manual/scheduled trigger. Reviewer: Rick to name (not Claude). Remote main sync: Confirmed. Shared records updated: Yes.
