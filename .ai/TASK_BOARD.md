# TASK_BOARD

Updated 2026-12-01 by Claude. Live issue board: no open Issues; claims clear.

- #55 (ai:claude) — Add on-device crash debug log (uncaught-exception handler writing
  filesDir/debug/crash-log.txt; View/Share/Clear in Settings → Debug). Implemented and
  pushed directly to main at Rick's in-session instruction; closed. CrashLogTest added
  (pure JVM); full build NOT RUN in authoring env. Code on main only — not yet built or
  released (latest published remains v0.14.0). Awaiting next signed release build + Rick
  device verification and reviewer assignment.

Earlier: #52 closed after verified native v0.14.0 publication; #49/#50/#51 shipped the
Claude browser/feed update v0.13.0.

Existing Windows CI queue / SelfHosted runner remains stuck (jobs queued); unchanged.
