# Contributing to Eargasm

Thanks for helping improve Eargasm! Eargasm is a GPL-3.0 modified fork of ArchiveTune; contributions must keep upstream copyright/license headers intact and keep the intentional compatibility constants documented in the README unchanged.

## Ground rules

- Be respectful and follow the [Code of Conduct](CODE_OF_CONDUCT.md).
- Do not commit secrets: no tokens, API keys, keystores, signing passwords, private certificates, `local.properties`, or machine-specific paths.
- Keep the upstream GPL-3.0 header notice in every source file (`ArchiveTune (2026)` / `© Rukamori — github.com/rukamori` / `GPL-3.0 License | ...`). New files should carry the same notice.
- Do not change the intentional compatibility values listed in the README ("Rebrand tooling and intentional compatibility") unless you are intentionally breaking module/backup compatibility and update the docs and migration plan.
- If you merge upstream ArchiveTune changes, run `python scripts/apply-brand` and then `python scripts/verify-brand` before opening a PR.

## Development setup

Requirements:

- **JDK 17** (the codebase targets Java 17 toolchains)
- **Android SDK** (compile SDK 37, as declared in `app/build.gradle.kts`)
- **Git** and **Python 3.13+** (for the brand scripts)

```bash
git clone --recurse-submodules https://github.com/SUDIPTO-X1X/Eargasm.git
cd Eargasm
git submodule update --init --recursive
```

The Gradle modules `core`, `lyrics/*` (including `lyrics/paxsenix`), `IconPack` and `morideobfuscator` come from the submodules declared in `.gitmodules`. Make sure they are initialized before syncing Gradle.

Optional properties in `local.properties` (untracked) or environment variables:

```properties
sdk.dir=/path/to/Android/Sdk
API_BEARER_TOKEN=
DISCORD_APPLICATION_ID=
LASTFM_API_KEY=
LASTFM_SECRET=
TOGETHER_BEARER_TOKEN=
```

`DISCORD_APPLICATION_ID` is blank by default — Eargasm does not ship Discord credentials. `API_BEARER_TOKEN` is a soft gate for the Eargasm backend; never commit real values.

## Build and test

```bash
# fast phone debug build
./gradlew assembleGmsMobileArm64Debug

# universal debug build + lint (similar to CI)
./gradlew --console=plain assembleGmsMobileUniversalDebug :app:lintGmsMobileUniversalDebug

# unit tests
./gradlew testDebugUnitTest
```

FOSS build flavor (no Google Play services dependencies) is also available, e.g. `assembleFossMobileUniversalDebug`. Release signing expects `app/keystore/release.keystore` and the `STORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD` environment variables.

## Architecture overview

- **UI:** Jetpack Compose + Material 3 Expressive; state is hoisted into ViewModels.
- **Domain:** use cases and repository interfaces.
- **Data:** YouTube Music Innertube/Retrofit clients, Room (`com.eargasm.music.db`), DataStore preferences.
- **Playback:** Media3 `MediaSessionService` in `com.eargasm.music.playback`.
- **Modules:** `.arch` provider packages are loaded by the `modules` library; its wire/runtime constants are intentionally still `archivetune` (see README).

## Brand tooling

- `python scripts/apply-brand` — idempotent full rename from upstream ArchiveTune to Eargasm; safe to re-run.
- `python scripts/verify-brand` — static checks: no legacy package references, package declarations match paths, intentional compatibility constants present, backend URLs wired.

If you change the brand or backend URLs, update the claims in both scripts/README/docs together.

## Pull requests

- Keep changes focused and describe what you tested (device, Android version, build variant).
- Include screenshots for UI changes when possible.
- Do not include AI-generated issue/PR spam; low-quality automated reports may be closed.
- By contributing, you agree your contributions are licensed under GPL-3.0 and that upstream ArchiveTune notices remain in place.
