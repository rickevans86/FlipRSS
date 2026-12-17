# HANDOFF

AI responsible: Claude. Issue #61, authorized by Rick in-session (direct-to-main; owner-merge rule overridden). Claude authored this change and does not review it — Rick names the reviewer. No other AI changes/overlapping claims since v0.15.0 / main ce27df4; #61 closed.

Completed (published date under each article):
- Added `publishedMillis: Long?` to Article.
- Populated from every feed source: FreshRSS GReader (new `Item.published`, epoch seconds → millis in ArticleMapper); RSS/Atom XML (parse pubDate / dc:date / published / updated / date, RFC-1123 + ISO-8601, via new LocalFeedParser.parseDate); JSON Feed (date_published).
- Rendered a date badge in the meta line of the tile card, the list row and the reader header: relative for today (e.g. 2H AGO / 15M AGO / JUST NOW), "d MMM" within this year, "d MMM yyyy" otherwise. Articles with no feed date render no badge (no dangling separator).

Files changed: DemoLibrary.kt (Article.publishedMillis); data/GReaderApi.kt (Item.published); data/ArticleMapper.kt (map published→millis); data/LocalFeeds.kt (parseDate + XML/JSON wiring); MainActivity.kt (publishedBadge + 3 meta lines); test/.../LocalFeedsTest.kt.

Tests: NOT RUN in authoring environment (no Android SDK; maven.mozilla.org / dl.google.com blocked, so Gradle cannot resolve GeckoView/SDK here). Added LocalFeedsTest cases (RSS pubDate + JSON date_published → publishedMillis; parseDate null for junk/empty/null). Needs SelfHosted CI build + on-device check.

Release status: code is on main only. Latest PUBLISHED release remains v0.15.0; #61 is NOT built or released. Claude cannot build/sign here.

Blockers: Windows CI queue / SelfHosted runner behaviour unchanged (not touched). Production signing per the v0.15.0 new-key setup (not changed here).

Next action: Rick/Codex build the next release including #61 and verify on device — confirm FreshRSS, RSS, Atom and JSON feeds show a sensible date in the feed list and reader; confirm feeds without dates show no empty separator. Shared records updated: Yes. Remote main synchronization: Confirmed. Reviewer: Rick to name (not Claude).
