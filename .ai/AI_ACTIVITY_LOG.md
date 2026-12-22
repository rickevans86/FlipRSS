# AI_ACTIVITY_LOG

_Append-only. Add one dated entry at the end. Never edit or reorder earlier entries._

- 2026-11-15 — **Claude** — Bootstrapped the 3-AI collaboration system: created
  `AGENTS.md` (canonical protocol + filled PROJECT DETAILS) and the six `.ai/`
  files. Recorded the agreed design (native Android / Kotlin+Compose client for
  FreshRSS via the GReader API, Flipboard-style UI). No application code added.
  Branch `claude/coordination-setup`.

- 2026-11-15 — **ChatGPT Codex** — Issue #2, authorized by Rick’s prototype request.
  Implemented native offline Compose prototype (magazine grid, topics, swipe
  reader, persistent read/bookmark state), Gradle wrapper/project, bundled demo
  articles/photos with credits, unit/UI tests and Android build/emulator CI.
  Files: `app/**`, root Gradle files/wrappers, `.github/workflows/android.yml`,
  `README.md`, `PHOTO_CREDITS.md`, AGENTS.md project status and `.ai/**`.
  Local unit tests (3), lint, debug APK and test APK builds passed; instrumentation
  execution pending CI/device (cloud emulator blocked by disk constraints, no KVM).
  Branch `codex/2-prototype`; no merge performed. Claude’s merged PR #1 confirmed;
  stale bootstrap ownership/handoff corrected. Rick names the independent reviewer.

- 2026-11-15 — **ChatGPT Codex** — Published implementation commit `1f3eaaf`
  for #2 and opened PR #3 (https://github.com/rickevans86/FlipRSS/pull/3).
  Confirmed Issue #2 has `ai:codex`, `status:review`; requested Rick’s review and
  independent reviewer selection. Synced handoff/task-board/PR links. Final local
  checks passed (3 unit tests, lint 0 errors/7 warnings, debug and test APKs).
  CI/device results pending. PR remains unmerged.

- 2026-11-15 — **ChatGPT Codex** — Checked PR #3 CI run 43603822915 and its
  check annotations. Both jobs failed to start because GitHub reports recent
  account payment failures or a spending-limit restriction. No CI code/test
  execution occurred and no CI APK artifact exists. Local checks remain passed;
  device validation is pending. Updated handoff/state with the external blocker.

- 2026-11-15 — **ChatGPT Codex** — At Rick’s request, #2 / PR #3 CI retry.
  Routed both Android jobs to Rick’s `SelfHosted` label, report host OS/arch,
  serialize emulator after build and skip unsupported Windows/ARM emulator hosts.
  Removed hosted Ubuntu sudo/KVM changes and duplicate branch push triggers.
  Workflow actionlint and diff checks passed. App source unchanged; remote
  build/device results pending the new workflow run.

- 2026-11-15 — **ChatGPT Codex** — Confirmed self-hosted retry run 43646504809
  queued on label `SelfHosted` without an assigned runner. No new CI tests ran.
  Workflow syntax/diff checks passed; issue #2 returned to review. Removed file
  claim and synchronized handoff/state. PR #3 remains open and unmerged.

- 2026-11-18 — **ChatGPT Codex** — #2 / PR #3: Rick requested a new build,
  then explicitly authorized pushing to main and running Actions, superseding
  the earlier Rick-only merge rule for this publication. Locally forced APK
  packaging and reran 3 unit tests (0 failures/errors); lint passed with 0 errors
  and 7 warnings; APK signature verified. No application source changed.
  Updated shared handoff/state/task board and integrated latest main without
  discarding Claude’s scaffold/revert history. Authorized PR merge/Actions
  outcome to be confirmed in GitHub, not inferred from this pre-merge record.

- 2026-11-18 — **ChatGPT Codex** — Per Rick’s explicit instruction to push to
  main and run Actions, merged PR #3 as `1195fd8`; issue #2 closed automatically.
  Confirmed main push triggered run 44223942127, queued for `SelfHosted`.
  Rick then confirmed the runner is Windows. Updated only workflow/shared records:
  Windows labels, built-in Windows PowerShell, UTF-8 runner outputs and gradlew.bat.
  Emulator action skips Windows. actionlint/diff checks passed. Local APK
  packaging, 3 rerun unit tests and lint previously passed this session; no new
  remote success/device execution claimed. Windows update will trigger a new run.

- 2026-11-18 — **ChatGPT Codex** — #4, authorized by Rick: built and published
  v0.1.0-prototype GitHub prerelease from main `92613d6`. Release build, all 3
  release unit tests and lint passed (0 errors/1 warning; 57 tasks executed).
  APK non-debuggable, signed with existing prototype test identity (no production
  key configured/published), v2/v3 and alignment verified. APK 11,496,577 bytes;
  SHA-256 `8c392db42fd0640797faa33ef611506dd9d44cf2c5ea34527bb4c46f6cfddceb`.
  Release-asset upload returned HTTP 401; APK/checksum/metadata hosted separately
  at artifact commit `0b94348`, downloaded through GitHub blob API and verified.
  Published release/tag confirmed at https://github.com/rickevans86/FlipRSS/releases/tag/v0.1.0-prototype .
  Updated all six shared .ai/ files on records branch codex/4-prototype-release.
  No application source changes or device tests; Windows run was cancelled.

- 2026-11-18 — **ChatGPT Codex** — #6, authorized by Rick: implemented FreshRSS
  login, secure token persistence, catalogue/counts, paged live stories, feeds/
  topics/saved/reader UI and read/unread/star writes with token renewal, rollback
  and stale-account/request guards. Demo state remains separate. Jsoup text/cover
  extraction off UI thread, Coil images, HTTPS default/explicit HTTP, redirects
  disabled and no credential logging or API auth on images. Source `edcac98`.
  Files: app/**, README.md, AGENTS.md project details and all six .ai/ files.
  All 18 unit tests passed in each debug/release variant; lint/build passed and
  instrumentation APK compiled. No device/real-account tests. Preview APK v2
  test-signed and verified; 13,164,707 bytes, SHA-256
  `048a009c790c3c1960450dce2deae53966d669d847b6b48c7de67d83428b07ae`.
  Download branch codex/6-freshrss-download, immutable commit `6f6673b`; retrieved
  APK bytes verified. Preserved prior release log/decisions from PR #5, whose
  duplicate shared-record PR will be superseded. No #6 main merge or new release.

- 2026-11-18 — **ChatGPT Codex** — Opened FreshRSS PR #7 for #6; confirmed
  `ai:codex` / `status:review`. Preserved all release log/decision entries from
  PR #5 and closed that duplicate records-only PR as superseded; #4 now tracks
  records in PR #7. Preview/download verified; no main merge or new release.

- 2026-11-18 — **ChatGPT Codex** — #8: implemented Rick’s Add Feed, persistent
  top hide-read, confirmed/scoped mark-all-read including unloaded server items,
  and settings (theme/system bars, reader size, auto-read, images). Uses existing
  auth/write tokens, unread query filtering, cutoff/account/scope guards and
  confirmed-success refresh/error paths. Source 302a180, stacked on #6 / PR #7.
  Files: app/**, README/AGENTS project details and all six .ai/ files. All 28 JVM
  tests passed per debug/release variant; lint 0 errors/1 warning each; build and
  instrumentation APK compilation passed. No device/real-server execution.
  Preview v0.3 test-signed/non-debuggable; 13,197,475 bytes, SHA-256
  `15a59d88a5dc4dd421e94ebd02d347989c2f73904c03d47539bb6b0cc6afff69`.
  Artifact commit 1bdaf3d downloaded and checksum verified. No main merge or new
  release; follow-up PR must be retargeted after PR #7 merges.

- 2026-11-18 — **ChatGPT Codex** — Opened PR #9 for #8, base codex/6-freshrss
  (PR #7). Confirmed issue status review and recorded preview/checks. Main and
  published releases unchanged. Merge #7 first, retarget #9 to main and sync
  records before merging; Rick selects the independent reviewer.

- 2026-11-18 — **ChatGPT Codex** — Implemented #10 article speech on
  codex/10-article-speech, source 4b0dd285. Added Android TTS controller, reader
  controls, lifecycle/audio-focus cleanup, long-text chunking, voice errors/retry,
  package visibility, version 4 and text tests; updated README and six .ai files.
  31 JVM tests pass per debug/release variant; both builds/lint pass (0 errors,
  1 existing KTX warning each); instrumentation compiled, not executed. No actual
  audio/device/live-server tests. Preview artifact b639c9e, 13,217,955 bytes,
  SHA-256 81bf3914680dc07e028a1800da819b8ad561a4538f8f2ab9544a2740b494ee8d;
  test-signed release variant, signature/alignment/version/SDK checks pass.
  Stacked on PR #9 / #7; Rick selects reviewer and merges. No main merge or
  published release performed.

- 2026-11-18 — **ChatGPT Codex** — Opened PR #11 for #10, base
  codex/8-reading-controls (PR #9), and confirmed issue status review. Retrieved
  preview APK through GitHub blob API and verified bytes/SHA-256. Updated handoff,
  project state and task board from live Issues. Merge chain: #7 then retarget #9,
  then retarget #11; Rick selects independent reviewer. Main/release unchanged.

- 2026-11-18 — **ChatGPT Codex** — #12, explicitly authorized by Rick:
  implemented standalone local RSS/Atom, optional FreshRSS source switching and
  hide-empty-category preference. APK source 63f47b52, version 5. Files: app/**,
  README/AGENTS, release workflow/script/tests/manifest, Android CI, six .ai files.
  All 42 JVM tests pass per debug/release variant; both builds/lint pass (0 errors,
  1 existing warning each), instrumentation compiled. Four publisher tests and
  actionlint pass. No actual device/audio/real-account testing. Test-signed APK
  artifact 1ff1e66, 13,234,339 bytes, SHA-256
  1a21f4bab30d7aebb731556e63e949affc74853be84eb0d1850bb104f0f00f6c; signature/
  alignment/version/SDK and downloaded blob checksum verified. Published v0.2,
  v0.3, v0.4 and v0.5 GitHub prerelease pages with APK links; prior v0.1 retained.
  Direct asset upload returned HTTP 401. Triggered Windows SelfHosted publisher
  run 44247234997, queued; no asset-upload success claimed. Stacked on #11/#9/#7;
  Rick selects reviewer/merges; no main merge performed.

- 2026-11-18 — **ChatGPT Codex** — Opened PR #13 for #12, base PR #11,
  confirmed issue review label and updated records from live GitHub. Published
  v0.5 release page and verified APK download; all v0.1–v0.5 pages confirmed.
  Triggered latest publishing run 44247783494 (pending behind queued backfill
  44247234997). No assets attached yet; HTTP 401/session limitation documented.
  Shared records updated, source/artifact branches synchronized. No main merge.

- 2026-11-18 — **ChatGPT Codex** — #14, authorized by Rick: implemented regular
  release naming FlipRSS.apk, verified foreground GitHub updater/Android installer,
  always-visible Saved/read bookmarks and page heading/account-banner cleanup.
  Source de926519. Files: app updater/network/UI/controller/manifest/provider/tests,
  publisher/workflow/manifest/tests, README and six .ai files. 49 JVM tests pass per
  debug/release variant, both builds/lint pass (0 errors, 1 existing warning each),
  instrumentation compiles, 5 publisher tests and actionlint pass. No actual phone/
  installer/permission/audio/live-account testing. APK 13,234,395 bytes, SHA-256
  ddf8033b0f01af9512887b4c8ce38ac06738afc54c705cee57b1a0de4600acf4, artifact
  3cd57a6. Signature/alignment/version/SDK/download hash and v0.5 signer equality
  verified. Published regular/latest v0.6.0. Direct asset upload again HTTP 401;
  changed publisher to any SelfHosted runner and standard filenames. Cancelled
  superseded runs 44247234997/44247783494; run 44251809984 queued. No main merge
  or native-asset completion claimed. Rick selects independent reviewer.

- 2026-11-18 — **ChatGPT Codex** — Opened PR #15 for #14, base PR #13, and
  confirmed issue review status from live GitHub. Cancelled superseded publisher
  run 44251809984 and triggered final six-build manifest run 44252735121 (queued).
  v0.6.0 confirmed regular/latest, native assets still empty; download link
  verified. Recorded outstanding runner/phone/independent review requirements.
  Source/artifact/release records synchronized; no main merge.

- 2026-11-18 — **ChatGPT Codex** — #16, Rick explicitly authorized all merges
  and native asset publication. Merged PR #7→#9→#11→#13→#15 into main using
  merge commits and retargeting; main 41548fc. Preserved history/binary separation.
  Main app/workflow/README matched tested final feature branch. No app change or
  independent self-review claimed. Direct upload still HTTP 401; moved publisher
  only to GitHub-hosted Ubuntu (public repo) on codex/16-publish-assets. Five Node
  tests and actionlint pass; prior 49 tests/variant remain applicable to unchanged
  app. Files: publication workflow, README and six .ai records. Native asset
  upload not yet complete; follow-up PR/action required.

- 2026-11-18 — **ChatGPT Codex** — Completed #16 at Rick's explicit merge-all/
  publish-assets instruction. PRs #7/#9/#11/#13/#15 merged sequentially; hosted
  publisher PR #17 merged at 12b2587. Main app tree equals tested de926519 source.
  Native asset publishing action 44254047153 SUCCESS; all six releases have
  FlipRSS.apk, SHA256SUMS.txt and build-info.json. Every APK asset digest matches
  manifest; downloaded v0.6.0 native bytes (13,234,395) and SHA-256
  ddf8033b0f01af9512887b4c8ce38ac06738afc54c705cee57b1a0de4600acf4 verified.
  Closed #4/#6/#8/#10/#12/#14/#16. Files: publishing workflow, README and all
  six shared records. Five publisher tests/actionlint pass; unchanged app's prior
  49 tests per debug/release and build/lint remain applicable. No actual phone/
  installer/audio/live-account tests or independent review claimed; Windows build
  CI still queued. Binary history/signing key preserved separately. Publication
  blocker resolved using GitHub-hosted GITHUB_TOKEN, direct session still HTTP 401.

- 2026-11-18 — **ChatGPT Codex** — #19, authorized by Rick: implemented pure-
  black OLED neutral surfaces/system bars and persistent optional popular RSS
  Search tab, curated 15-feed directory/topic filtering and prefilled active-
  source add confirmation. App source 6f0ba16. Files: app theme/settings/nav/feed
  dialogs/directory/tests, README, release manifest and six .ai files. All 54 JVM
  tests pass per debug/release variant, both builds/lint pass (0 errors, 1 existing
  warning), instrumentation compiles; no actual phone/OLED/UI/account writes.
  All 15 included feed URLs returned HTTP 200/XML in read-only checks. Five
  publisher tests/actionlint pass. Hosted action 44256865471 SUCCESS, published
  v0.7.0-preview native FlipRSS.apk/checksum/metadata. Signature/alignment/version/
  SDK/signer equality and native downloaded hash verified. APK 13,250,779 bytes,
  SHA-256 a3b428e3958b52fc6ad0a7a06539dddc8798c89a2470fa0f7a19cdbb8cbf5f18,
  artifact 68fc7e2. Source awaits Rick-selected independent review/main merge; no
  new main merge performed or independent self-review claimed.

- 2026-11-18 — **ChatGPT Codex** — Opened PR #20 for #19 (base main) and
  confirmed review status. Native v0.7.0-preview APK bytes/hash and hosted
  publisher success verified. Updated handoff/project/task board with PR refs.
  No new main merge; Rick selects independent reviewer and validates on phone.

- 2026-11-18 — **ChatGPT Codex** — #21, Rick authorized main implementation,
  build and publication. Merged foundation PR #20 (0bd0077); implemented independent
  source tabs/combined Saved/routed writes, local-only Search,+ only FreshRSS, local
  feed URL/copy/confirmed server subscription, default-off scroll read, daily cached
  Feeder/Feedspot imports and website/direct-feed discovery. Source 7dc9763. Files
  app/**, README/release manifest and six .ai records. All 64 JVM tests pass per
  debug/release variant; builds/lint pass (0 errors, 1 existing warning), device
  tests compile only. Five publisher tests/actionlint pass. Production parsers
  extracted 114/454 public links from live downloaded pages; production-header
  HTTP checks both 200. No actual phone/installer/audio/account writes. APK
  artifact 04a95a4, 13,283,547 bytes, SHA-256
  39e89edc9e63ae0bd6c4b9f3a173b63a99c7013674cf94f8833eb26001bccaf6; signature/
  alignment/package/version/SDK and prior signer equality checked. Authorized
  merge and native publication follow; no independent self-review claimed.

- 2026-11-18 — **ChatGPT Codex** — Completed #21 at Rick's explicit instruction
  on main/build/publish. Foundation #20 merged at 0bd0077; implementation #22 at
  8a62d3d. Main app tree matches tested 7dc9763. Hosted publisher 44295156332
  SUCCESS; v0.8.0 confirmed latest regular, native FlipRSS.apk/checksum/metadata
  attached. All eight releases' APK digests match manifest; downloaded v0.8.0
  (13,283,547 bytes) SHA-256 39e89edc9e63ae0bd6c4b9f3a173b63a99c7013674cf94f8833eb26001bccaf6
  verified. Closed #19/#21, records/README updated, claims cleared. All 64 JVM tests
  per debug/release pass, both builds/lint (0 errors, 1 existing warning), device
  compilation, 5 publisher tests/actionlint pass. Live pages parsed 114/454 public
  links; no actual phone/installer/audio/account-write tests or independent review
  claimed. Source/binary histories/signing key preserved. Final records-only merge
  authorized by Rick, no additional app change.

- 2026-11-18 — **ChatGPT Codex** — #24: reproduced and fixed Feedspot's shared-
  ancestor first-heading bug, old-name cache invalidation and explicit 20-result
  search paging. Source 72b2956. Files importer/cache/search/nav/tests/version,
  README and six .ai records. 68 JVM tests pass per debug/release, build/lint pass
  (0 errors, 1 existing warning), instrumentation compiled only. Actual parser
  verified 453 URLs/449 titles, one NBC News, WordPress correct. No physical UI/
  audio/account checks. Merge and combined publication with added #25 speech
  request follow; no APK publication or independent self-review claimed here.

- 2026-11-18 — **ChatGPT Codex** — #25 natural speech request while #24 fix
  active. Merged Search correction #26 at 2b9525c. Added quality-ranked Android
  engine/voice selection, explicit online opt-in, preview, rate/pitch persistence
  and reader/settings entry points; source b1fb05f. Files speech/profile/controller/
  UI/settings/tests/version, README/release manifest/six records. 73 JVM tests
  pass per debug/release, build/lint pass (0 errors, 1 existing warning), device
  tests compile only. Five publisher tests/actionlint pass. No audible/phone/
  naturalness/account checks. Optional cloud preference unanswered; announced
  Android default used, no API key/account. APK artifact a166595, 13,299,931 bytes,
  SHA-256 823aba453b4923c0dbbb906349e36de510739902fa41c553dc3d462dd683fda4;
  signing/alignment/version/SDK/signer equality checked. Combined regular v0.9.0
  merge/publication follows; no native upload or independent review claimed yet.

- 2026-11-18 — **ChatGPT Codex** — Completed #24/#25, Search correction #26
  merged at 2b9525c and voice #27 at 155c680. Main app tree matches b1fb05f.
  Hosted publication 44300897612 SUCCESS; regular/latest v0.9.0 native APK/
  checksum/build-info attached. All nine APK asset digests match manifest; latest
  downloaded bytes (13,299,931) SHA-256
  823aba453b4923c0dbbb906349e36de510739902fa41c553dc3d462dd683fda4 verified.
  73 JVM tests per debug/release, both builds/lint (0 errors, 1 existing warning),
  instrumentation compilation, five publisher tests/actionlint passed. Actual
  phone/audio/naturalness/installer/account writes and independent review not
  claimed. Search old cache auto-cleared, 20-result pages; Android engine/voice/
  preview/tuning with explicit online opt-in shipped, no cloud key/account.
  Closed tasks, README/six records updated, no claims, binary/signing separation
  preserved. Final records-only merge continues authorized publication workflow.

- 2026-11-18 — **ChatGPT Codex** — ChatGPT Codex implemented #29: source-list bottom Mark all read, shared top/footer confirmation policy, persistent Confirm mark all read default on, source/category/cutoff and busy guards retained. Saved/Search excluded. Intermediate 0.9.1/code 11 is not separately published; #30 adds fuller public article text before one combined release. No other AI changes found in live issues/PRs/main since v0.9.0. Continuing Rick-authorized main/build/publish workflow; no independent self-review. Physical device/account tests not run.

- #29 validation: 76 JVM tests each debug/release pass, lint 0 errors / 1 existing warning, instrumentation compilation passed. Source c300c18.

- 2026-11-18 — **ChatGPT Codex** — #29 merged #31; #30 source 57db2bc implements public article text loading/retry/settings/cache/speech. Exact TechCrunch HTML smoke: 144 → 2,573 characters/9 blocks. 85 tests per debug/release pass; packaging/lint publication pending. No device validation or independent review claimed.

- #30 validation complete: 85 JVM tests each debug/release, builds/lint (0 errors/1 existing warning), instrumentation compile, five publisher tests/actionlint pass. Signed native v0.10.0 code12 artifact 6590f2e, 13,316,315 bytes, SHA-256 636928bfaed9eb0df748fb8f1a732ce4a5751a92100538dabbb5c6719cd75cf5. Signature/alignment/package/SDK/non-debuggable/signer equality verified; external metadata links source57db2bc because AGP worktree VCS unsupported. PR/main/publication follows; no independent review/device tests claimed.

- 2026-11-18 — **ChatGPT Codex** — Completed #29/#30. #31 merged2001f09,
  #32 merged74669a0, main app tree equals source57db2bc. Hosted publisher
  44400302581 SUCCESS; regular/latest v0.10.0 native FlipRSS.apk/checksum/build-info
  attached. All ten APK digests match manifest; latest downloaded13,316,315 bytes,
  SHA256636928bfaed9eb0df748fb8f1a732ce4a5751a92100538dabbb5c6719cd75cf5.
  85 JVM tests per debug/release, both builds/lint (0 errors/1 existing warning),
  instrumentation compile, five publisher tests/actionlint pass. Exact TechCrunch
  public HTML smoke144→2573chars/9blocks. Signature/alignment/version/SDK/signer
  equality verified; prototype test signer retained, no key published. Closed
  issues, README/six records updated, no claims. Device/audio/account-write tests
  and independent review not claimed. Final records-only PR follows.

- 2026-11-18 — **ChatGPT Codex** — #34 implemented reader screen-on lifecycle effect and two compiled device tests, source 25630005a5fc8f82a89af4907e8c2229ab5a286c. 85 JVM tests each debug/release, builds/lint (0 errors/1 existing warning), instrumentation compile, five publisher tests/actionlint pass. Disk-full interruption fixed by cleaning older generated outputs; source/keys/artifacts retained. Signed v0.10.1/code13 artifact 1ed3fd5, 13316315 bytes, SHA256 92b640a5fafb48d85996fed1417e4de97392c6a5e2aa8e46386c5a52d47822ee; signer/alignment/version/package/SDK checked. PR/publication pending, no runtime device/audio or independent review claimed.

- 2026-11-18 — **ChatGPT Codex** — #34 completed/closed, #35 merged at c0ef63d.
  Main app tree equals tested source 2563000. Hosted publisher 44411187965 SUCCESS;
  regular/latest v0.10.1 native FlipRSS.apk/checksum/build-info published. All
  eleven release APK digests match manifest. Latest native download verified:
  13,316,315 bytes, SHA256
  92b640a5fafb48d85996fed1417e4de97392c6a5e2aa8e46386c5a52d47822ee.
  85 JVM tests per debug/release, builds/lint (0 errors/1 existing warning),
  instrumentation compilation, five publisher tests/actionlint pass. Screen
  lifecycle/preservation tests compiled only; phone/timeout/audio not run.
  Signing/alignment/version/SDK/prior signer equality checked, no key published.
  Disk-full interruption resolved through generated-output cleanup, successful
  retry. README/six records synchronized, claims clear. No independent review
  claimed. Final records-only follow-up continues authorized publication workflow.

- 2026-11-19 — **ChatGPT Codex** — #37 implemented Gecko browser, pinned MIT BPC4.4.9.6 with controls/options/popup, basic web prompts, guarded navigation and separate browser profile. Source0289c2ccc82068025d7d7b2a9e9b3406e8d6fcd7; required SDK37.2/AGP9.5.1/Kotlin2.4.21/Gradle9.6 migration, retained target35/min26. 90 JVM tests each debug/release, release build/lint0errors17warnings, earlier debug lint0errors18warnings, instrumentation compile, 9 publisher tests/actionlint pass. Exact XPI/all assets/39 native libraries verified. Signed universal artifactda7515a5a2ad38cf979bae6fd2fb04d1ab320464, 261392018bytes, SHA25607f8cbba43ce1db0b9582388741f3e268776e3521b412f897ce248376dabd21c. New multipart publisher and updater512MB support; old80MB clients need one direct install. No physical device/extension/site-bypass or independent review claimed. Records/PR/publication follow; no signing key published.

- 2026-11-19 — **ChatGPT Codex** — #37 completed/closed, #38 merged d361fdb.
  Main app equals source0289c2c / tree366dd1d. Hosted multipart publisher
  44443483017 SUCCESS (1m30s); regular/latest v0.11.0 native FlipRSS.apk,
  checksum/build-info attached. All twelve native APK digests verified, latest
  native bytes/metadata/checksum downloaded and checked: 261,392,018 bytes,
  SHA25607f8cbba43ce1db0b9582388741f3e268776e3521b412f897ce248376dabd21c.
  90 JVM tests EACH debug/release, release build/lint0errors17warnings, earlier
  debug lint0errors18warnings, instrumentation compile, 9 publisher tests/actionlint
  pass. XPI/all assets/39 native libraries/signing/SDK/ABI/alignment verified.
  Browser/add-on/site-bypass/device/audio/installer and independent review not
  claimed. BPC defaults off; <=0.10.1 requires one direct install (old80MB cap).
  Same signer retained, no key published. README/six records synchronized, claims
  clear, issue closed. Final records-only merge continues authorized workflow.

## 2026-11-19 — Rendered reader implementation and signed v0.12.0 preparation (#40, Codex)

Implemented #40 browser/bridge/renderer/native reader import and Read aloud integration, tests/CI, version15 and release manifest. Source9dda973/app9bdca51; artifact3f2278e47886e18d221f126c09339c37289ecb6f. 107 tests each variant,6 Chromium fixtures,9 publisher tests,actionlint,release build/lint0errors17warnings and instrumentation compile pass. Prior signer/assets/39 libraries/alignment/package verified. No physical Gecko/BPC/site/audio tests or independent review claimed. Publication pending. Live GitHub checked, no overlap. Continuing Rick-authorized main/build/publish workflow.

## 2026-11-19 — Verified rendered-reader v0.12.0 release (#40, Codex)

Codex completed #40; PR #41 merged f4774bf under Rick continuing main/build/publish workflow. Source9dda973/app9bdca51 matches main. Artifact3f2278e; publisher44537613170 SUCCESS. Regular/latest v0.12.0 native FlipRSS.apk 261408558 bytes SHA256b55d2dbba7bdedd5fa7940eadcefa229fc51094e658dc9992dcaff05caec99f5. All13 releases native assets/digests verified; latest APK, metadata and checksum downloaded and match. 107 JVM tests each variant,6 Chromium fixtures,9 publisher tests/actionlint,release build/lint0errors17warnings pass; instrumentation compile only. Hosted PR reader-dom also succeeds; Windows Android job queued, local release checks are evidence. Physical Gecko/BPC/The Age/audio/installer tests and independent review NOT RUN. Same signer; no key published. Six records/README synchronized, task closed, claims clear.

## 2026-11-20 — Implemented independent source tab settings (#43, Codex)

Codex implemented #43 settings/store/navigation/UI/tests/version/README. Source78756ccea778b26b909319bd6f1264419f865131/app94fbed4c7d68aff17cfdb04a2c9215b249768312; signed v0.12.1/code16, immutable artifact28186f022e1d76014abf449d86616de42871ef14. 109 JVM tests each variant, release build/lint0errors12warnings, instrumentation compile,9 publisher tests/actionlint with custom label config pass. Signature/alignment/prior signer/assets/39 libraries/version/SDK/ABI verified. No physical Android/Gecko/installer or independent review claimed. Publication pending; no other AI changes or claims. No unrelated runner work.

## 2026-11-20 — Verified source-tab settings v0.12.1 release (#43, Codex)

AI: Codex. Completed #43/PR#44 (merge2e3606e) under continuing explicit Rick main/build/publish authorization. Source78756cc/app94fbed4 equals main; immutable artifact28186f0. Publisher44737339847 SUCCESS; regular/latest v0.12.1 native FlipRSS.apk 261408558 bytes SHA256df1c963eda36fc0bfb022ce4f1cd761caa5a58607832b9379eae32fc3d05d5a5. All14 native release digests and3assets checked; latest native bytes/build-info/checksum downloaded and match.109 JVM tests each variant, release build/lint0errors12warnings, instrumentation compilation,9 publisher tests/actionlint with custom label config passed. All assets/39 libraries/package/signing/alignment/SDK/ABI/prior signer verified. Phone UI/preferences/installer tests and independent review NOT RUN. Six records/README synchronized, live board rebuilt, task closed and claims clear; no unrelated runner work.

## 2026-11-20 — Reconciled shared AI records (#46, Codex)

Rick requested “Update ai files.” Codex refreshed all six .ai records from live
GitHub: main cb08049, #44/#45 merged, #43 closed, latest regular v0.12.1 native
assets/APK digest and publisher44737339847 success. No other AI changes or claims
found. App tree94fbed4 still equals release source78756cc. Documented queued
Windows CI and pending phone/Gecko/BPC/audio validation without claiming success.
Preserved existing activity/decision history; rebuilt live issue board and cleared
completed claims. Branch codex/46-ai-records; records PR closes #46 on merge.
Checks: .ai-only diff, unchanged app tree, append-only history, git diff --check.
Build/unit/device tests not rerun for documentation only; prior release test
results are historical evidence. No app/version/release/runner changes made.

- 2026-11-21 — **Claude** — Issue #48, authorized by Rick in-session (direct-to-main).
  Compacted the in-app browser to page title + External only (removed close/back/
  forward/reload/tab-switcher/add-on icon, address bar + Go, and Read in app); close
  and back now use the Android system back gesture. Removed the in-browser add-on
  puzzle entry; add-on controls remain in app Settings → "Browser and add-on" (the
  settings-only browser now closes on dismiss). Made browsing non-persistent: GeckoView
  private-mode sessions/popups, all tabs closed on exit, extensions allowedInPrivate
  Browsing so BPC/uBlock still run. Added uBlock Origin 1.76.7.0 (MV2, GPL-3.0) as a
  second bundled add-on, built unmodified from pinned source (gorhill/uBlock 4d6a3adc)
  with uAssets lists, unpacked into app/src/main/assets/ublock/, pinned xpi
  third_party/ublock/uBlock0_1.76.7.0.firefox.xpi (SHA256 302d0966...), installed via
  ensureBuiltIn with an independent toggle/pref ("ublock-enabled") and background-only
  blocking. Added a feed layout setting (Tiles/List) at Settings → Appearance; LIST
  renders compact rows with a right-hand thumbnail. Files: browser/{BrowserActivity,
  BrowserEngine,BrowserModel}.kt, MainActivity.kt, SettingsDialog.kt, data/{AppSettings,
  AndroidSettingsStore}.kt, assets/ublock/** (new), assets/notices/{browser.txt,
  GPL-3.0.txt}, THIRD_PARTY_NOTICES.md, third_party/ublock/*.xpi, test/.../
  UBlockBundledAddonTest.kt. Tests: Not run (no Android/GeckoView build or device in
  this environment; maven.mozilla.org off the allowlist). Pushed directly to main per
  Rick's instruction. Claude authored this change and does not review it; Rick names
  the reviewer.

## 2026-11-21 — Built Claude update and corrected release asset packaging (#49, Codex)

AI: Codex, #49. Claude retains feature authorship (#48/main2985325). Built v0.13.0/code17 from be13b5c50b08d47bfb3f081544fd0138b671c37e/app00f7466ec51ce32c7c54460c160e05adcf4e76e5. Found initial APK omitted72 required uBlock locale files due Android default underscore-folder filtering; fixed packaging and rebuilt. All720 assets now match. Added reusable APK asset verifier;4 smoke fixtures pass.110 JVM tests each variant, release build/lint0errors12warnings, instrumentation compilation,9 publisher tests/actionlint pass. Signature/prior signer/alignment/version/SDK/ABI/39 native libraries verified. Immutable artifact3cac8bab1f2e3cc3733cfa1348755897e11f1921, 267602668 bytes SHA256eee82eca7aff377acf8adc979fedd389c39fbed4af21b4f2cdf9e0379f5433e3. Native publication pending. No incomplete APK published, no physical device tests or independent review claimed. No unrelated runner work. Preserved Claude history and updated six shared records.

## 2026-11-21 — Verified Claude update native v0.13.0 publication (#49, Codex)

AI: Codex, #49. Claude authored #48/main2985325 features; Codex built, fixed required locale packaging, added verification tool, signed and published. #50 merged70ebb99; main app equals sourcebe13b5c50b08d47bfb3f081544fd0138b671c37e/tree00f7466ec51ce32c7c54460c160e05adcf4e76e5. Immutable artifact3cac8bab1f2e3cc3733cfa1348755897e11f1921. Publisher44876127929 SUCCESS; latest regular native FlipRSS.apk 267602668 bytes SHA256eee82eca7aff377acf8adc979fedd389c39fbed4af21b4f2cdf9e0379f5433e3. All15 native release digests/three assets checked; latest native APK/build-info/checksum downloaded and matched.110 JVM tests each variant, corrected release build/lint0errors12warnings, instrumentation compilation,9 publisher tests/actionlint,4 verifier fixtures pass; all720 assets and39 Mozilla native libraries/prior signer/alignment/version/SDK/ABI checked. No incomplete APK was published. Phone/private-state/add-on/site/layout/installer tests and independent review NOT RUN. Six records/README synchronized, issue closed, claims clear, Claude append-only history preserved. No unrelated runner fix.

## 2026-11-22 — Implemented pinned reading toolbar and category memory (#52, Codex)

AI: Codex, #52. Implemented fixed compact F-only header/icons, removed text controls/All stories chip and successful read banner, per-source/account category preference with safe defaults/fallback/explicit All; retained Saved/read confirmation/footer. Sourcebe59574b4de834ccd9e2861539d26fd8780c080d/app799c0021b4b56b0ec7f2a207eef346af97b0b2ee.117 JVM tests each variant, release build/lint0errors12warnings, instrumentation compile,9 publisher tests/actionlint pass. Header320dp/sticky-scroll/Android persistence tests compile only; no actual device results or independent review claimed.720 assets/39 libraries/signing/alignment/package/version/SDK/ABI/prior signer verified. Immutable artifacta5093ec3cf0a2cf7a8e9fc14774aad17ac6c666d; signed v0.14.0/code18 267606764 bytes SHA256ca746d20fb78a46c5b74d603726d3e917b596d9fb8a3c64b175ed408e64d52aa. Native publication pending. Preserved Claude/Codex history; no unrelated browser/runner changes.

## 2026-11-22 — Verified pinned-toolbar v0.14.0 native release (#52, Codex)

AI: Codex, #52. PR#53 mergedb912e54 under Rick current explicit main/publish instruction; sourcebe59574b4de834ccd9e2861539d26fd8780c080d/app799c0021b4b56b0ec7f2a207eef346af97b0b2ee matches main. Artifacta5093ec3cf0a2cf7a8e9fc14774aad17ac6c666d. Publisher45005126569 SUCCESS; regular/latest native FlipRSS.apk 267606764 bytes SHA256ca746d20fb78a46c5b74d603726d3e917b596d9fb8a3c64b175ed408e64d52aa. All16 native release digests/three assets verified; latest APK/build-info/checksum downloaded and match.117 JVM tests each variant, release build/lint0errors12warnings, instrumentation compilation,9 publisher tests/actionlint pass.720 assets/39 native libraries/signing/alignment/package/version/SDK/ABI/prior signer checked.320dp header/sticky-scroll/persistence device tests compiled only; no physical tests or independent review claimed. Six records/README synchronized, live board rebuilt, task closed/claims clear; prior AI history preserved. No unrelated runner/browser work.

- 2026-12-01 — **Claude** — Issue #55, authorized by Rick in-session (direct-to-main).
  Added an on-device crash debug log. New Application FlipRssApp installs a global
  uncaught-exception handler (CrashLog.install); com.fliprss.app.data.CrashLog appends
  each crash to filesDir/debug/crash-log.txt (timestamp, app version via PackageManager,
  device + Android/API, thread, full stack trace), bounded to the newest 256 KB, chaining
  the previous handler so the app still crashes normally. Settings → Debug shows whether a
  log exists with View (scrollable), Share (ACTION_SEND via the existing FileProvider; new
  files-path "debug" in update_paths.xml) and Clear. Files: FlipRssApp.kt (new),
  data/CrashLog.kt (new), SettingsDialog.kt, AndroidManifest.xml, res/xml/update_paths.xml,
  test/.../CrashLogTest.kt (new). Tests: Not run (no Android/GeckoView build or device;
  maven.mozilla.org and dl.google.com blocked). Added CrashLogTest (pure JVM: report
  formatting + trim bounds). Pushed directly to main per Rick. Code on main only — not
  built or released (latest published remains v0.14.0). Claude authored this change and
  does not review it; Rick names the reviewer.

- 2026-12-01 — **Claude** — Issue #56, authorized by Rick in-session (direct-to-main).
  Added JSON Feed (jsonfeed.org) support to FlipRSS's local-feed parser, which previously
  accepted only RSS/Atom XML. New LocalFeedParser.parseJson (title, home_page_url, items:
  content_html/content_text, url/external_url, id, image/banner_image/attachments) and a
  parseFeed dispatcher selecting JSON vs XML by Content-Type then by sniffing ('{').
  content_text is HTML-escaped so it renders as text; item IDs stay stable/feed-scoped.
  LocalFeedRepository.fetch now sends application/feed+json, application/json in Accept and
  parses via parseFeed with the response Content-Type. FeedDiscovery recognises a pasted
  JSON feed, adds JSON to its Accept header, and probes /feed.json and /feed/json. XML
  "not a feed" error reworded to mention JSON. Files: data/LocalFeeds.kt, data/FeedDiscovery.kt,
  test/.../LocalFeedsTest.kt. Tests: Not run (no Android/GeckoView build or device;
  maven.mozilla.org and dl.google.com blocked). Added JSON cases to LocalFeedsTest. Pushed
  directly to main per Rick. Code on main only — not built or released (latest published
  remains v0.14.0). Claude authored this change and does not review it; Rick names the reviewer.

## 2026-12-01 — Built crash log and JSON Feed candidate; signing blocked (#57, Codex)

AI: Codex, #57. Read AGENTS/all collaboration records/live history/issues/PRs/latest release. Claude #55/#56 features remain credited to Claude. Fresh workspace had no old build tools/key; installed official SDK and checksum-verified JDK17 (preinstalledJava21 lacked compiler), built v0.15.0/code19. Initial123 tests each variant passed, lint failed on literal BOM; fixed equivalent Unicode escape with BOM-sniff regression assertion. Corrected build/tests123 each variant/lint0errors17warnings, instrumentation compilation,9 publisher tests passed.720 assets/39 libraries/package/SDK/ABI/alignment/application/source revision verified; candidate explicitly UNSIGNED. Source767587a0738f11294eb322bbe20773fcc2b3e12e/app15aade495a7fd64ed95bc721782281f317397e5b; unsigned artifactbd1774007907071664637ebf56315a8861c0b763; 267529265 bytes SHA256101cad2c95135fa71300d84593a32f99f2ab4630d79a08b5dc1ed76c25d00d13. No replacement key/release/tag/install asset created. Original signing keystore unavailable; Rick backup location requested. #57 remains status:blocked, existing v0.14.0 remains latest published. Prepared durable unsigned candidate, README/metadata/six shared records; source/signing/publication state must not be called complete. Actual device tests/independent review not run; no unrelated runner fix.

## 2026-12-01 — Owner approved new release identity; signed v0.15.0 (#57, Codex)

AI: Codex, #57. Rick explicitly instructed new key after reinstall/local-data-loss warning. Generated dedicated RSA3072 PKCS12 release key and matching private recovery archive for owner download, never Git/public release. New certificateSHA256b1cd30bb2f4bc2aee4a5124a61178dd07bd6eceb29c4042e7b20f38bf9b67821. Verified signaturev2/v3/alignment/package/SDK/ABI,720 assets and all original APK payload entries unchanged from validated123-tests-per-variant unsigned source. No tests rebuilt solely for signing. Source767587a0738f11294eb322bbe20773fcc2b3e12e/app15aade495a7fd64ed95bc721782281f317397e5b; signed APK267614956 bytes SHA256fe00d8a6304c0ffc6ac21c2e4e79f8ad69ad3fd205a607ffbaffa17e381b5c8f; artifact0aceca45f0c3f0617736f52dc9e11e44cfa6272d. Updated signed manifest/migration notes/six records, kept unsigned precursor non-publishable. Claude #55/#56 feature attribution/history retained. Native publication pending; no physical tests/independent review claim.

## 2026-12-01 — Published owner-approved new-key v0.15.0 (#57, Codex)

AI: Codex, #57. Rick explicitly approved new key after reinstall/local-data-loss warning. Dedicated RSA3072 identity certificateSHA256b1cd30bb2f4bc2aee4a5124a61178dd07bd6eceb29c4042e7b20f38bf9b67821; private owner backup supplied in chat, not Git/public release. #59 integrated main b388a89 through normal Git merge after API timeout/merge-already-in-progress; GitHub confirms merged. Cancelled own publisher46663816638 from old main; successful publisher46664320021 used verified release branch4571025. Regular/latest native FlipRSS.apk 267614956 bytes SHA256fe00d8a6304c0ffc6ac21c2e4e79f8ad69ad3fd205a607ffbaffa17e381b5c8f. All17 release native assets/digests verified; downloaded v0.15 APK/build-info/checksum/new certificate match signed build. Source767587a/app15aade4 unchanged;123 JVM tests each variant/build/lint0errors17warnings/instrumentation compilation/9 publisher tests remain valid, payload entry hashes unchanged aside signing metadata.720 assets/39 native libraries/signature/alignment/package/SDK/ABI checked. Claude #55/#56 feature authorship/history preserved. Source and binary branches synchronized; signed artifact0aceca4 never merged. Reinstall warning leads release notes; owner must retain private backup for future compatible updates. Device/install/crash/share/JSON subscription tests and independent review NOT RUN. Task closed, claims clear, records synchronized.

- 2026-12-18 — **Claude** — Issue #61, authorized by Rick in-session (direct-to-main).
  Added a published date under each article. New Article.publishedMillis, populated from
  FreshRSS GReader (new Item.published epoch seconds → millis in ArticleMapper), RSS/Atom
  XML (pubDate/dc:date/published/updated/date, RFC-1123 + ISO-8601, via new
  LocalFeedParser.parseDate) and JSON Feed (date_published). Rendered a date badge in the
  tile card, list row and reader header (relative for today, "d MMM" this year, "d MMM yyyy"
  otherwise); no badge when a feed has no date. Files: DemoLibrary.kt, data/GReaderApi.kt,
  data/ArticleMapper.kt, data/LocalFeeds.kt, MainActivity.kt, test/.../LocalFeedsTest.kt.
  Tests: Not run (no Android/GeckoView build or device; maven.mozilla.org and dl.google.com
  blocked). Added LocalFeedsTest date cases. Pushed directly to main per Rick. Code on main
  only — not built or released (latest published remains v0.15.0). Claude authored this
  change and does not review it; Rick names the reviewer.

- 2026-12-18 — **Claude** — Issue #62, authorized by Rick in-session (direct-to-main).
  Moved Android CI off the offline self-hosted runner. .github/workflows/android.yml: build
  job [SelfHosted, Windows] → ubuntu-latest (PowerShell steps converted to bash; .\gradlew.bat
  → ./gradlew); reading-flow emulator job SelfHosted → ubuntu-latest with an Enable-KVM step
  (its X64/Linux if-guard now passes, so connected tests run instead of being skipped);
  reader-dom unchanged. No job depends on the self-hosted runner now; GeckoView + Android SDK
  resolve on GitHub-hosted runners. Fixes pushes queuing indefinitely (25ca755 queued since
  Dec 17). Release publishing (publish-previews.yml) already ubuntu-latest and unchanged — this
  does not build/sign a release. YAML validated; real verification is the triggered GitHub
  Actions run. Pushed directly to main per Rick. Claude authored; Rick names the reviewer.

- 2026-12-19 — **Claude** — Follow-up to #62 (direct-to-main). First GitHub-hosted run
  failed at android-actions/setup-android@v3 ("Failed to find package 'tools'" — the action's
  default `tools platform-tools` includes the removed legacy `tools` package). Pinned
  `packages: platform-tools` on both setup-android steps (build + reading-flow). New run
  (4e5b651): build job GREEN — ./gradlew testDebugUnitTest lintDebug assembleDebug passed, so
  all accumulated Kotlin (crash log #55, JSON Feed #56, published date #61, browser compaction,
  uBlock) compiles and unit tests pass on CI for the first time; debug APK artifact uploaded.
  reader-dom GREEN. reading-flow (emulator connected tests) now actually runs on ubuntu-latest
  (was skipped on the Windows host). CI is unblocked and building on GitHub-hosted runners.

- 2026-12-22 — **Codex** — #63, Rick-assigned API-token login. Implemented masked mode selector, FreshRSS GoogleLogin Auth token parsing and read-only user-info identity validation before encrypted storage; reused controller cancellation/session guards. Fixed `/api/` endpoint normalization preserving ingress prefixes. Added JVM security/controller and Compose form coverage; documented Home Assistant session limitation. Source f29a67c, branch codex/63-api-token-login. git diff --check passed; hosted Android validation pending. No release or independent review claimed.

- 2026-12-22 — **Codex** — #63 validation complete, PR #64. Source fb974406d626320a9de7baf42e8481aa543f2a7e; hosted run https://github.com/rickevans86/FlipRSS/actions/runs/51053972831: unit tests, lintDebug, assembleDebug, reader-dom PASS. Both direct AccountDialogTest emulator tests PASS, including masked input, switch/forget clearing and token exclusion on state restoration. Full emulator reading-flow FAILS on existing Settings FlowRow NoSuchMethodError, confirmed in pre-task run 50391477645 and current report; opened separate unassigned #65. Shared records updated after origin/main synchronization (9400d15). No merge, independent review, live credentials or release.

- 2026-12-22 — **Codex**, #66, Rick requested GitHub release publication. Prepared version 0.16.0-rc.1/code20 and hosted release candidate workflow (release JVM/lint/build, all-assets verification, unsigned artifact/checksum/provenance). Source61d5b01, branch codex/66-release-candidate stacked on PR #64; CI pending. Existing signing backup absent from workspace/environment bindings; repository secret/runner API inspection denied to integration (HTTP403). No key regenerated, main merge or release performed.

- 2026-12-22 — **Codex**, #66/PR #67: release candidate source30a5fff built successfully in hosted run51089127161; release unit tests/lint/assembly and all720 assets passed. APK267535757 bytes, SHA256 c3a9d626caa789dd8e3503ee2cc378a1141c25e566c62390b3e62a811e521901; unsigned artifact17560068876, not installable/publishable. Debug build/reader DOM also passed; current emulator pending. Supplied Rick-requested verified signing-setup ZIP (README plus four-name .env.example) in shared workspace, no actual private credentials. #66 marked blocked pending original v0.15.0 signing backup and secret-to-workflow integration; existing workflows do not consume proposed ANDROID_* names. No key regenerated, main merge or release.

- 2026-12-22 — **Codex** — Rick assigned #65 Settings crash after phone reproduction. Claimed existing unassigned issue; branch codex/65-settings-crash from main9400d15. Replaced theme/layout/crash-log FlowRow calls with stable wrapping Layout (including RTL placement), no dependency upgrades. Added saved-crash view/clear and large-font theme/layout emulator tests. git diff --check passed; hosted validation pending. #63/PR64 and #66/PR67 remain separate; pre-fix release candidate must be rebuilt after this fix. No main merge/release/independent review.

- 2026-12-22 — **Codex**, #66: integrated #65/PR68 fix branch9f9b01d into release candidate, preserving both source histories and all append-only activity entries. Expanded candidate CI paths to cover app/source/toolchain/asset-check changes (not only version/workflow edits). Removed stale known-crash provenance in favor of linking included fix/validation. Independent fix debug build/unit/lint passed; runtime and integrated release validation pending. No main merge or signed release.

- 2026-12-22 — **Codex**, #65/#66 final integration validation: Settings regressions2/2 and ReadingFlowTest8/8 passed in51100611493; full emulator suite still has2 discovery assertions (#69, unassigned). Release sourcecdff00b includes fix plus token login. Run51101401099 passed release unit/lint/assembly/all720 assets; unsigned APK267537549 bytes, SHA2569b3e7e997848de8b3fc0e8490b59218b98f81ab434da9d3d9320ad4e423b9de0, artifact17563709197. Integrated debug/reader DOM passed; combined emulator pending at record time. Shared records refreshed; original signing backup still absent, no main merge or release.

- 2026-12-22 — **Codex**, #65/#66: integrated candidate emulator51101401196 completed. SettingsDialogTest2/2, ReadingFlowTest8/8, AccountDialogTest2/2 PASS. Only2 DiscoverySettingsTest assertions fail, matching #69. Release variant tests/lint/build/assets remain green; signing/publication still blocked, no main merge.
