# Void Mobile

Play **Void Online** (classic Silkroad Online) on Android — no manual setup,
no fiddling with Wine or bindings. Pick the client folder, press PLAY.

Void Mobile is a single-purpose fork of
[wow-mobile](https://github.com/marcocastignoli/wow-mobile), which is itself a
single-purpose fork of [Winlator](https://github.com/brunodev85/winlator):
it keeps the Wine + Box64 engine and wraps it in a simple two-screen app.

> **Unofficial fan app for Void Online. No game files are distributed with
> this app** — you provide your own Void Online client folder.

## What it does

1. **Play** — pick the folder that contains `SilkroadLauncher.exe`
   (or `sro_client.exe`) and press PLAY. On first launch the app automatically:
   - creates a tuned Winlator container (1280x720, Vortek Vulkan graphics
     driver, DXVK) with the game folder mapped as drive `F:`
   - writes a desktop shortcut that launches the game launcher
   - enables the bundled "Void Silkroad" touch-controls profile
     (mouse clicks, camera, skill keys 1–0, Space, Esc, Enter, Tab)

   The server address lives inside the client itself, so there is no
   realmlist or config file for the app to manage.
2. **Container Settings** — the full Winlator container editor for the single
   game container, prefilled with sane defaults. An "Advanced" button opens
   the standard Winlator UI.

## Install

Grab the APK from [Releases](../../releases) and sideload it.

> **Note:** Void Mobile uses its own application id (`com.voidonline.mobile`),
> so it installs alongside the original Winlator without touching it. All
> asset archives (rootfs, drivers, box64) are re-patched at build time to
> match.

## Building

```
./gradlew assembleRelease
```

Requires JDK 17, Android SDK (platform 34), NDK 24.0.8215888 and CMake 3.22.1.
Release signing reads the file named by the `VOID_KEYSTORE_PROPS` env var
(or `~/.void-signing/keystore.properties`) with
`storeFile`/`storePassword`/`keyAlias`/`keyPassword`; without it the release
build is unsigned. CI builds are signed from GitHub secrets.

## Credits & license

- [Winlator](https://github.com/brunodev85/winlator) by brunodev85 — the entire
  Windows-on-Android engine this app is built on. LGPL-2.1, same as this fork.
- [wow-mobile](https://github.com/marcocastignoli/wow-mobile) by
  marcocastignoli — the single-purpose fork this project is based on.
- Silkroad Online is a trademark of Joymax. This project is not affiliated
  with or endorsed by Joymax or the Void Online server. Bring your own
  client files.
