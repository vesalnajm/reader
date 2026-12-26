# Reader

Minimal Android PDF reader. Clean-room; not a fork of MJ PDF.

This commit is the shell only: Home (Recent, Library, Folders) and an empty Reader page. Nothing renders a PDF yet.

## APK

Every push to `main` builds a debug APK with GitHub Actions. When the run is green, open the Actions tab, the latest run, and download the `reader-debug` artifact. Install that APK on a device.

## Modules

- `app` — Compose shell, navigation, theme
- `viewer` — the page view (blank sheet until the tile renderer exists)
- `pdfium` — engine facade, no native library yet
- `storage` — library model, in memory until Room

License: Apache-2.0
