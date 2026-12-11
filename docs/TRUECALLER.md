# Truecaller

Target: **26.49.9 (2649009), arm64-v8a, Android 10+, 480–640dpi**, original APKMirror 1arch2dpi1feat APKM supplied by the owner. Original package `com.truecaller`, names, icons and SMS components are preserved.

The bundle offers 40 canonical choices, with 35 selected by default. All 69 entries from seven indexed providers (including `binarymend/morphe-patches`) have an explicit deduplication outcome in [the coverage ledger](truecaller-provider-coverage.json). Two older Oyasumi contact/history patches cannot be applied to this version: their original accessor and worker contracts have changed. They are recorded as unavailable, not presented as working patches. Two distinct features nested in Loki's premium patch are exposed separately: private number searches and hiding after-call screens for every call type.

Use the defaults after updating the Rebel6969 source in Morphe Manager **2.11.0 or newer** (Patcher 2.9.0). Enable only this provider for Truecaller to avoid applying duplicated providers together. Original runtime switch defaults are retained; selecting a patch makes its switch available without forcing every preference on.

Five choices remain opt-in: GmsCore support (requires MicroG RE), Hide Messages tab, Disable auto-launch, Disable nags, and Restore classic call log. Messages and permission/default-app onboarding remain available under the defaults. GmsCore support and signature spoofing do not bypass phone-verification attestation or create server entitlements.

## SMS permission

A patch cannot grant itself Android's SMS permissions or bypass restricted-settings approval. This bundle preserves the original permission declarations and SMS components, and selects Use SMS for verification codes; that selects the app's SMS OTP reader, not an Android permission bypass.

On your phone, install through Morphe Manager. If Android shows **App was denied access**, open **Settings → Apps → Truecaller → ⋮ → Allow restricted settings**, authenticate if prompted, then return to **Permissions → SMS** and allow it. Where requested, choose Truecaller under **Default apps → SMS app**. Names and availability vary by Android/OEM policy. If the menu is unavailable, the device's installer, Advanced Protection or administrator policy may still prevent access; changing the APK cannot guarantee that grant.

Android's documentation: [restricted settings](https://support.google.com/android/answer/12623953), [hard-restricted SMS permissions](https://developer.android.com/reference/android/Manifest.permission#READ_SMS).

Truecaller still requires legitimate phone-number verification. Account/SIM/server-dependent features require device testing with your account; a build and emulator permission grant do not prove those flows.
