# SIGNAL // BREACH 2.0 — KMP core spike (2026-11-30)

Isolated branch; v1.0.1 in RuStore moderation stays on main. No production signing, ads, store deployment or application package in this spike.

## Scope of first increment
Pure common Kotlin port of src/game/engine.ts: board creation, Fisher-Yates, first tap protection (classic and campaign inset), two mark origins with legacy fallback, flood reveal, chord, loss and victory. Bounds checks and supported board dimensions are explicit. Tests adapted from v1. JVM and iOS simulator targets check common engine, NOT native app UI or Android APK. Versions pinned provisionally: Kotlin 2.4.10 / Gradle 8.14.3 / JDK 21; macOS-26 runner. See https://kotlinlang.org/docs/multiplatform/multiplatform-compatibility-guide.html. CI results determine viability, not assumed successful.

Run locally with Gradle 8.14.3: gradle -p v2 :core:jvmTest. On macOS with Xcode and compatible simulator: gradle -p v2 :core:iosSimulatorArm64Test. No wrapper yet; CI provisions pinned Gradle. Add verified wrapper before sustained development.

## Remaining
- Verify cross-target tests and generate deterministic v1/v2 parity fixtures from identical random streams; port campaign data, scoring/rank, session state and all fairness regressions.
- Add shared Compose UI with Android launcher (debug-only unique application ID so it can coexist with v1) and iOS host; test 9×9 and 16×30 touch, long press, scrolling, sound, Share and lifecycle.
- Android migration: preserve production package/signature in eventual release, never use production ID for spike. Current localStorage keys: signal_breach_progress_v3, signal_breach_active_session_v1, signal_breach_language; audit audio and remaining keys separately. Read same-origin Capacitor storage in a controlled bridge before native UI replaces WebView, validate JSON, atomically persist versioned native data; no deletion of old keys until verified. Progress backup format SIGNAL-BREACH-PROGRESS/1: only campaign (not active session), useful as fallback but not sufficient. Test real upgrade 1.0.1→2.0, retries, corrupted/empty source, no overwrite of newer native saves. No production migration code in spike.
- Ads and stores: separate adapters, no compulsory network; evaluate regional registration/payout and current SDK requirements before selecting vendor. Backend not required.
- See ../docs/V2_MULTIPLATFORM_PLAN.md and issue #18. Do not merge or publish spike as v1.
