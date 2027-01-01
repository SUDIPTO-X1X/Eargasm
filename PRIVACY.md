# Eargasm Privacy Notice

Last updated: 2027-01-01

The hosted copy of this notice is at <https://eargasmbackend-data-api-ten.vercel.app/privacy/>.

## Scope

This notice covers the Android Eargasm app in this repository (`com.eargasm.music`). It explains what the app stores on your device, what it can send to external services when you use specific features, and what Android permissions it requests.

It is based on the current source code and build configuration. It does not replace the privacy terms of YouTube or YouTube Music, Last.fm, ListenBrainz, Discord, GitHub, lyrics providers, any provider module you install, or any Together server you choose to use. Eargasm is a modified fork of ArchiveTune (GPL-3.0); attribution and upstream copyright notices are kept in the source and in the About screen.

## Privacy summary

- Most core app data is stored locally on your device.
- Eargasm does not secretly harvest, sell, or broker your personal data.
- Eargasm does not silently send your data to unrelated third-party services.
- Optional network features send only the data needed to provide those features.
- Data leaves your device only when you use an online feature or integration that requires it.
- Android backup and device-transfer features may copy part of the app's local data unless excluded by the app's backup rules.
- The app includes a user-triggered backup export feature.
- The current Android build configuration contains no mobile advertising SDKs, third-party analytics SDKs, or automatic crash-reporting SDKs.
- The current Android manifest does not request location, contacts, camera, calendar, SMS, or call-log permissions.

## Data the app may store on your device

| Category | Examples visible in the codebase | Why it is stored |
| --- | --- | --- |
| Library and playback data | Song, artist, album, playlist, like state, download state, total play time, audio format metadata | Library management, playback, downloads, statistics |
| Search and lyrics data | Search queries, cached lyrics | Search history and lyrics features |
| Listening history data | Playback event records with song ID, timestamp, play time | Listening stats and history |
| App settings | Language, country, UI settings, audio settings, proxy settings, cache settings, history pause toggles, Together settings | Personalization and feature configuration |
| Optional account and session data | YouTube account name, email, channel handle, visitor data, data sync ID, cookie, PO token values | Signed-in YouTube / YouTube Music functionality |
| Optional third-party integration data | Last.fm session and username, ListenBrainz token, Discord OAuth access and refresh tokens plus profile fields, Together display name, client ID, last join link | Integrations you choose to enable |
| Cached files | Streaming cache, download cache, other app-managed files | Faster playback, offline use, feature performance |

## Data the app may send off your device

Eargasm does not silently forward your data to unrelated services. It contacts external services only when you use online features; the exact payload depends on the feature and your configuration.

| Service or feature | Data that may be sent | When it happens |
| --- | --- | --- |
| YouTube / YouTube Music | Search terms, playback requests, library/playlist requests, signed-in session values (visitor data, sync identifiers, cookies, token values) | Browsing, streaming, syncing, signing in |
| Lyrics providers and installed provider modules | Song title, artist, album identifiers, or similar lookup data | When lyrics or provider modules are used |
| Eargasm backend (Gatekeeper / website / news) | Build package name, version code and a soft client bearer token when Gatekeeper is enabled; standard request metadata (IP address, user agent) for website, support, privacy and news pages | On app startup when `GATEKEEPER_ENABLED` is on, or when you open website/support/news pages |
| Listen Together relay (Cloudflare Worker, `eargasm-backend.sudiptoday2000.workers.dev`) | Display name, client ID, session code/keys, playback state, queue metadata, room actions | When you host or join a Together session |
| Last.fm | Now-playing and scrobble metadata, your Last.fm session information | When scrobbling is enabled |
| ListenBrainz | Playback history / scrobble metadata and your ListenBrainz token | When sync is enabled |
| Discord Rich Presence | Current track, artist, album, images, configured URLs/labels, Discord OAuth tokens | When Discord Rich Presence is enabled |
| GitHub releases | Update-check requests and cached release metadata | When the app checks for updates |

The Eargasm backend is a small Vercel/Cloudflare free-tier deployment. Its source is kept private, and backend secrets live only in Vercel/Cloudflare environment settings; no backend tokens are bundled in this repository. The Gatekeeper bearer token compiled into the APK is a soft gate and can be extracted by third parties.

## Android permissions

| Permission | Why the app requests it |
| --- | --- |
| `INTERNET` | Connect to YouTube, lyrics services, update endpoints, Eargasm backend, Together, and other network features |
| `POST_NOTIFICATIONS` | Show playback and download notifications |
| `ACCESS_NETWORK_STATE` | Detect connectivity and adapt network behavior |
| `READ_MEDIA_AUDIO` (and `READ_EXTERNAL_STORAGE` on older Android) | Read local audio files |
| `RECORD_AUDIO` | Music-recognition features and microphone use during calls/voice-related features |
| `MODIFY_AUDIO_SETTINGS` | Audio routing and equalizer/output adjustments |
| `BLUETOOTH_CONNECT` | Integrate with Bluetooth audio devices and playback controls |
| `RECEIVE_BOOT_COMPLETED` | Restore playback-related behavior after restart when supported |
| `WAKE_LOCK` | Keep playback-related work running |
| `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_MEDIA_PLAYBACK`, `FOREGROUND_SERVICE_DATA_SYNC`, `FOREGROUND_SERVICE_MICROPHONE` | Background playback, downloads, and related foreground work (including microphone foreground use for recognition/voice features) |
| `VIBRATE` | Haptic feedback |

If you deny a permission, the related feature may stop working or provide reduced functionality.

## Backups, device transfer, and retention

Eargasm enables Android backup support. Backup and data-transfer rules exclude cache and download paths such as the ExoPlayer cache, the download directory, and `exoplayer_internal.db`. Other data — including local database content and app preferences — may still be included in Android cloud backup or device transfer depending on your Android settings.

The manual backup feature creates a ZIP archive containing app settings and database files, triggered by you. For import compatibility, backup files keep the `ArchiveTuneBackup` XML tag and `ArchiveTune.backup` filename even though the app is now Eargasm.

Unless you remove it, app data can remain on your device until you clear app data, uninstall the app, remove/overwrite it through app actions, or Android backup/device-transfer copies it.

For Together and third-party services, remote retention depends on the service you use. This notice focuses on Android app behavior in this repository.

## User controls and choices

- Many core features work without optional third-party integrations.
- You choose whether to sign in to YouTube / YouTube Music.
- You can enable or disable Last.fm, ListenBrainz, Discord Rich Presence, lyrics providers, provider modules, and Together features.
- You can grant or deny runtime permissions such as media access, notifications, and microphone access.
- You can configure proxy settings and pause search/listening history in the app.
- You can create a local backup export, clear app data, or uninstall the app.
- If you connected external services, revoke access or rotate tokens with those providers.

## Security notes and limitations

- Current app builds disable cleartext HTTP traffic (`network_security_config.xml` sets `cleartextTrafficPermitted="false"`); backend and Together URLs must use HTTPS/WSS.
- The Android manifest enables Android audio playback capture; compatible system features or authorized apps may be able to capture app audio playback.
- This repository does not document encryption at rest for the app database, preferences, or cache files, so this notice does not promise local encryption.
- Third-party services, provider modules, and self-hosted or official servers have their own logging, retention, and security practices.
- If future code changes add integrations, SDKs, or data flows, this notice should be updated.

## Changes to this notice

This file should be reviewed whenever Eargasm changes its permissions, storage model, external integrations, backup behavior, or network architecture.

## Project contact

- Repository: <https://github.com/SUDIPTO-X1X/Eargasm>
- Issues: <https://github.com/SUDIPTO-X1X/Eargasm/issues>
- Hosted notice: <https://eargasmbackend-data-api-ten.vercel.app/privacy/>

## Technical appendix

| Topic | What the code shows | Main files |
| --- | --- | --- |
| Permissions and backup behavior | Manifest declares network, media, microphone, Bluetooth, notification, boot, wake-lock, foreground-service and vibrate permissions; enables backup and audio playback capture; cleartext traffic is disabled. Separate XML files exclude selected caches and playback database files from backup/transfer. | `app/src/main/AndroidManifest.xml`, `app/src/main/res/xml/network_security_config.xml`, `app/src/main/res/xml/data_extraction_rules.xml`, `app/src/main/res/xml/backup_rules.xml` |
| Local database contents | Room schema covers songs, artists, albums, playlists, search history, lyrics, audio format metadata, and playback event records. | `app/schemas/com.eargasm.music.db.InternalDatabase/` |
| Settings and tokens stored locally | DataStore keys include UI, proxy, history toggles, Together, YouTube session, account fields, Last.fm, ListenBrainz, Discord, and update-cache keys. | `app/src/main/kotlin/com/eargasm/music/constants/PreferenceKeys.kt` |
| YouTube signed-in state | Innertube layer exposes visitor data, data sync ID, cookie, PO token values, proxy state, and login-for-browse behavior. | `core/` submodule (Innertube layer) and `app/src/main/kotlin/com/eargasm/music/` auth code |
| Manual backup export | Backup code writes app settings plus database files into a user-chosen ZIP archive, keeping the upstream backup tag/file name for compatibility. | `app/src/main/kotlin/com/eargasm/music/backup/BackupArchiveRepository.kt`, `app/src/main/kotlin/com/eargasm/music/viewmodels/BackupRestoreViewModel.kt` |
| External network integrations | Build configuration wires the Eargasm backend, optional Last.fm/Together keys, GitHub release checks, and provider modules. | `app/build.gradle.kts`, `DataServer.txt`, `app/src/main/kotlin/com/eargasm/music/together/TogetherOnlineEndpoint.kt`, `app/src/main/kotlin/com/eargasm/music/utils/Updater.kt` |
| Gatekeeper / website | Gatekeeper requests build package/version plus a soft bearer token to the Vercel deployment when enabled; support/privacy pages and news are served from the same host. | `app/src/main/kotlin/com/eargasm/music/gatekeeper/GatekeeperRepository.kt`, `app/src/gms/kotlin/com/eargasm/music/ads/data/BrowserSupportPageRepository.kt`, `app/src/main/kotlin/com/eargasm/music/repository/NewsRepository.kt` |
| Public feature claims | README and fastlane metadata describe privacy, YouTube integration, lyrics, recognition, Last.fm, ListenBrainz, Discord Rich Presence, and other network-backed features; keep them aligned with this notice. | `README.md`, `fastlane/metadata/android/en-US/full_description.txt` |
| Current dependency posture | Dependencies are Compose, Room, Hilt, Ktor, Media3, Coil, Timber and related libraries; no Firebase, Crashlytics, Sentry, ad SDKs, or analytics SDKs in app dependency declarations. | `app/build.gradle.kts`, `gradle/libs.versions.toml` |

## Open documentation boundaries

- Remote logging/retention by the Eargasm backend (Vercel/Cloudflare access logs, Gatekeeper request logs) is not documented in detail here beyond standard platform logging.
- Whether all optional third-party endpoints always use HTTPS at runtime depends on the service and any user-entered URLs (for example custom Together servers).
- Whether local app storage is encrypted at rest on all devices/configurations is not guaranteed.
- Canvas, lyrics, and future providers may apply their own retention practices.
