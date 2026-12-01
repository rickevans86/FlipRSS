# Validated UNSIGNED v0.15.0 build — signing blocked

AI: Codex, task #57; features Claude #55/#56. Never merge this artifact branch.
This is not an installable APK or a published release. Do not add it to the native
release manifest. Source/signature/test provenance is in unsigned-build-info.json.

To reconstruct with Python3, read parts.json in order, verify each SHA256, append
all parts to FlipRSS-unsigned.apk, then verify SHA256SUMS-unsigned.txt. Obtain the
original signing keystore privately and compare its certificate to the published
v0.14.0 APK before signing. A new debug key with the same alias/password does not
preserve signing identity. After signing, verify signature/alignment/package and
compute a NEW signed APK hash/build-info; only then prepare publication metadata.
No private keys or credentials are included here.
