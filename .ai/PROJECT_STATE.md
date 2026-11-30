# PROJECT_STATE

Latest PUBLISHED release: v0.14.0 (code 18), signed native APK (Codex, #52). Current main HEAD adds Issue #55 (Claude): an on-device crash debug log, pushed directly to main at Rick's in-session instruction. #55 code is NOT yet built or released. No open Issues; no in-progress claims.

Crash debug log (#55):
- FlipRssApp (Application) installs a global uncaught-exception handler; CrashLog appends crashes (timestamp, app version, device/Android, thread, stack trace) to filesDir/debug/crash-log.txt, bounded to the newest 256 KB, chaining the previous handler so the app still crashes normally.
- Settings → Debug: View / Share (via the existing FileProvider; new files-path "debug") / Clear.

Earlier state retained: compact pinned reading toolbar + persisted source categories (v0.14.0); browser compaction, uBlock Origin add-on, feed Tiles/List layout, OLED/speech (v0.13.0). GeckoView in-app browser with bundled BPC + uBlock; FreshRSS GReader API client; local feeds library.

Checks: #55 NOT RUN in authoring environment (no Android/GeckoView build or device; maven.mozilla.org and dl.google.com blocked). CrashLogTest added (pure JVM). SelfHosted CI build + device verification still required. Windows CI queue / SelfHosted runner remains stuck (jobs queued) — unchanged. Production signing still unconfigured (prototype signer).

Remote main synchronization: Confirmed. Shared records updated: Yes.
