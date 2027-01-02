# Eargasm

A free, open-source music client for Android. Stream, download and enjoy your library with a clean, modern interface — no ads, no tracking.

**Designed & developed by Sudipto** ([SUDIPTO-X1X](https://github.com/SUDIPTO-X1X)).

> **Project status:** the app source in this repository is rebranded to **Eargasm** (package `com.eargasm.music`) and wired to Eargasm's own free-tier backend. A signed release build and the visual redesign are the next milestones. Until then, treat this as source / development status rather than a finished store release.
>
> **Asset status:** the launcher and store icons are neutral teal **E** placeholders until final brand artwork is supplied. Upstream promo banners and store screenshots were removed. Some in-app upstream illustration/preview drawables remain temporarily and should be replaced during the visual redesign.

## Official links

| What | Where |
| --- | --- |
| Source code | https://github.com/SUDIPTO-X1X/Eargasm |
| Releases (APKs, once published) | https://github.com/SUDIPTO-X1X/Eargasm/releases |
| Issues / support | https://github.com/SUDIPTO-X1X/Eargasm/issues (or the in-app Support page) |
| Website / support / privacy | https://eargasmbackend-data-api-ten.vercel.app |
| Listen Together relay | `wss://eargasm-backend.sudiptoday2000.workers.dev` |
| Together discovery file | https://eargasmbackend-data-api-ten.vercel.app/together-endpoint.txt |
| News / announcements | https://eargasmbackend-data-api-ten.vercel.app/news/metadata.json |

The backend source (website, Gatekeeper API, Listen Together relay, news/discovery files) lives in a separate **private** repository. No secrets are shipped in this app repository; backend tokens live only in Vercel/Cloudflare settings. See [`PRIVACY.md`](PRIVACY.md) for data-handling details.

## Repository map

| Path | What it is |
| --- | --- |
| `app/` | Android app (`com.eargasm.music`) — Kotlin, Jetpack Compose, Media3 |
| `canvas/`, `lastfm/`, `modules/`, `shazamkit/`, `spotifycore/` | Local Android library modules |
| `core/`, `lyrics/`, `IconPack/`, `morideobfuscator/`, `lyrics/paxsenix` | Git submodules (from the ArchiveTune project) |
| `DataServer.txt` | Base URL of the Eargasm website / Gatekeeper API |
| `EargasmTogetherServer.txt` | Reference copy of the Together relay URL (the app discovers it via `together-endpoint.txt`) |
| `scripts/apply-brand` | Idempotent rebrand codemod (Eargasm ↔ upstream ArchiveTune) |
| `scripts/verify-brand` | Static verification of package, URL and attribution invariants |
| `MODULES.md` | Provider-module authoring guide (`.arch` packages) |
| `CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `PRIVACY.md` | Project docs |
| `LICENSE` | GPL-3.0 (upstream license, kept verbatim) |

Full upstream docs for the module system remain valid apart from the package and URL renames noted below.

## Building from source

Requirements: JDK 17, Android SDK (compile SDK 37 per `app/build.gradle.kts`), Git, and an initialized submodule tree.

```bash
git clone --recurse-submodules https://github.com/SUDIPTO-X1X/Eargasm.git
cd Eargasm
# or, in an existing clone:
git submodule update --init --recursive

# debug build for phones (gms + mobile + arm64)
./gradlew assembleGmsMobileArm64Debug

# universal debug APK used by CI
./gradlew assembleGmsMobileUniversalDebug
```

Optional build values go in `local.properties` (never commit it) or CI environment variables:

```properties
sdk.dir=/path/to/Android/Sdk
# Soft anti-tamper token for the Vercel Gatekeeper API (extractable from the APK; soft gate only)
API_BEARER_TOKEN=...
# Leave blank to disable Discord RPC/OAuth until an Eargasm Discord application exists
DISCORD_APPLICATION_ID=
# Discord setup for that application:
# - OAuth2 -> Redirects: discord-<DISCORD_APPLICATION_ID>:/authorize/callback
# - OAuth2 -> Public Client: enabled (PKCE, no client secret)
# - Discord Social SDK -> Getting Started: enable the Social SDK for the app
#   (required for the sdk.social_layer_presence scope).
# Optional, when you have your own keys
LASTFM_API_KEY=
LASTFM_SECRET=
TOGETHER_BEARER_TOKEN=
```

Release signing expects `app/keystore/release.keystore` plus `STORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`. Do not commit keystores or tokens.

`DataServer.txt` is compiled into `BuildConfig.DATA_SERVER_URL` (as a fallback when `API_BEARER_TOKEN`-style overrides are absent) and must be an `https://` URL. `TogetherOnlineEndpoint` caches the discovery URL for 6 hours in DataStore; the first non-empty line of `together-endpoint.txt` must be the plain Worker URL.

## Rebrand tooling and intentional compatibility

`python scripts/apply-brand` performs the full Eargasm rename (package trees → `com.eargasm.music`, schema directory, resources/strings, JNI symbols, URLs, credits) and is safe to re-run after merging upstream changes. `python scripts/verify-brand` checks the result.

Some upstream identifiers are **intentionally preserved** for compatibility and documented here so future contributors do not "fix" them:

- **Module wire constants (K1):** `archivetune.module`, the `archivetune` extension runtime alias, `X-ArchiveTune-Attestation` / `ARCHIVETUNE-MODULE-ATTESTATION-V1` / `ARCHIVETUNE-MODULE-REQUEST-V1` / `archivetune.module.attestation.*` headers, the `archivetune://module-session` callback, and its manifest intent filter. Existing `.arch` modules and signed module sessions keep working; user-facing links use `eargasm://together` and `eargasm://login`.
- **Backup format:** the XML root tag `ArchiveTuneBackup` and file name `ArchiveTune.backup` are kept so backups made by ArchiveTune (and older Eargasm builds) still import.
- **Last.fm fallback keys:** the legacy fallback API key/secret literal `archivetune` in `lastfm/.../LastFM.kt` is kept so builds without their own Last.fm credentials still work.
- **GPL-3.0 headers:** every source file keeps its upstream `ArchiveTune (2026)` / `© Rukamori — github.com/rukamori` notice. Do not remove or rewrite these headers.

## Credits and license

Eargasm is licensed under **GNU GPL-3.0** (see [`LICENSE`](LICENSE)).

Based on [ArchiveTune](https://github.com/rukamori/ArchiveTune) by Rukamori (GPL-3.0). Eargasm is an independent modified version and is not affiliated with or endorsed by the original author. Upstream contributors are credited in the in-app About screen; the app's About page also carries the attribution line "Based on ArchiveTune by Rukamori (GPL-3.0). Modified and rebranded as Eargasm." Original copyright and license headers are preserved in all source files.
