# HANDOFF

AI responsible: Claude. Issue #56, authorized by Rick in-session (direct-to-main; owner-merge rule overridden). Claude authored this change and does not review it — Rick names the reviewer. No other AI changes/overlapping claims since v0.14.0 / main 7bf54fc; #56 closed.

Completed (JSON Feed support):
- FlipRSS's local-feed parser previously accepted only RSS/Atom XML. Added JSON Feed (jsonfeed.org) support so non-XML feeds can be subscribed.
- LocalFeedParser: new parseJson (JSON Feed v1/v1.1 → title, home_page_url, items: content_html or content_text, url/external_url, id, image/banner_image/attachments) and a parseFeed dispatcher that selects JSON vs XML by Content-Type, then by sniffing the body ('{' = JSON). content_text is HTML-escaped so markup-looking text renders literally. Item IDs remain stable and feed-scoped, matching the XML path.
- LocalFeedRepository.fetch: Accept header now includes application/feed+json, application/json; parsing goes through parseFeed with the response Content-Type.
- FeedDiscovery: direct() recognises a directly-pasted JSON feed; discovery Accept header includes JSON; candidate probes add /feed.json and /feed/json.
- XML "not a feed" error reworded to mention JSON.

Files changed: app/src/main/java/com/fliprss/app/data/LocalFeeds.kt; app/src/main/java/com/fliprss/app/data/FeedDiscovery.kt; app/src/test/java/com/fliprss/app/data/LocalFeedsTest.kt.

Tests: NOT RUN in authoring environment (no Android SDK; maven.mozilla.org / dl.google.com blocked, so Gradle cannot resolve GeckoView/SDK here). Added JSON cases to LocalFeedsTest (content/image/stable IDs; sniff without Content-Type; content_text treated as text; non-JSON-Feed JSON rejected). Needs SelfHosted CI build + a real JSON-feed add on device.

Release status: code is on main only. Latest PUBLISHED release remains v0.14.0 (code 18); this change and #55 (crash log) are NOT built or released. A new signed release is required to ship them. Claude cannot build/sign here.

Blockers: Windows CI queue / SelfHosted runner still not picking up jobs (Android runs queued) — unchanged. Production signing still unconfigured (prototype signer).

Next action: Rick/Codex build the next release including #55 + #56 and verify on device — add a JSON Feed URL (e.g. a jsonfeed.org sample or any site's feed.json) and confirm it subscribes with articles/images; confirm RSS/Atom still works. Shared records updated: Yes. Remote main synchronization: Confirmed. Reviewer: Rick to name (not Claude).
