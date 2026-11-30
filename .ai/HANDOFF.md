# HANDOFF

AI responsible: Claude. Issue #55, authorized by Rick in-session (direct-to-main; owner-merge rule overridden by explicit session instruction). Claude authored this change and does not review it — Rick names the reviewer. No other AI changes or overlapping claims since v0.14.0 / main f06a3ed; #55 closed.

Completed (crash debug log):
- New Application `FlipRssApp` installs a global uncaught-exception handler (CrashLog.install) in onCreate; registered via android:name=".FlipRssApp".
- `com.fliprss.app.data.CrashLog` appends each crash to filesDir/debug/crash-log.txt: timestamp, app version (from PackageManager), device + Android/API, thread name, full stack trace. Chains the previous default handler so the app still crashes/reports as before. Log bounded to the newest 256 KB (trimTo).
- Settings → Debug: shows whether a crash log exists; View (scrollable monospace dialog), Share (ACTION_SEND via the existing FileProvider), Clear. Added a files-path "debug" entry to res/xml/update_paths.xml so the log is shareable through the existing `${applicationId}.updates` authority.

Files changed: app/src/main/java/com/fliprss/app/FlipRssApp.kt (new); app/src/main/java/com/fliprss/app/data/CrashLog.kt (new); app/src/main/java/com/fliprss/app/SettingsDialog.kt; app/src/main/AndroidManifest.xml; app/src/main/res/xml/update_paths.xml; app/src/test/java/com/fliprss/app/data/CrashLogTest.kt (new).

Tests: NOT RUN in authoring environment (no Android SDK; maven.mozilla.org / dl.google.com blocked, so Gradle cannot resolve GeckoView/SDK here). Added CrashLogTest (pure JVM): report formatting contains context + stack trace; trim keeps only the newest bytes; small logs untouched. Needs SelfHosted CI build + an on-device forced-crash check.

Release status: code is on main only. Latest PUBLISHED release remains v0.14.0 (code 18); this change is NOT built or released. A new signed release (build + sign where the toolchain + key live, chunk + commit + add to .release/previews.json, then dispatch Publish APK releases) is required to ship it. Claude cannot build/sign here.

Blockers: Existing Windows CI queue / SelfHosted runner not picking up jobs (every Android run since ~Nov 20 queued) — unchanged, not touched. Production signing still unconfigured (prototype signer).

Next action: Rick/Codex build the next release including #55 and verify on device — force an uncaught crash, reopen the app, confirm Settings → Debug shows the entry, and View/Share/Clear work; confirm the app still crashes normally. Shared records updated: Yes (append-only history preserved). Remote main synchronization: Confirmed. Reviewer: Rick to name (not Claude).
