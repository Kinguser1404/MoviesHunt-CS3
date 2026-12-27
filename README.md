# MoviesHunt-CS3 (`MoviesHunt Fix` v4)

Standalone fixed CloudStream 3 plugin repository for **MoviesHunt**.

## Install in CloudStream (Mobile / Android TV)

1. Open **CloudStream** → **Settings** → **Extensions** → **Add repository**.
2. Enter:
   - **Name:** `MoviesHunt Fix`
   - **Repository URL:**
     ```text
     https://raw.githubusercontent.com/Kinguser1404/MoviesHunt-CS3/main/repo.json
     ```
3. Tap **Add**, open **MoviesHunt Fix**, and tap **Download** on **`MoviesHunt Fix` (v4)**.
4. Look for **`MoviesHunt Fix`** in your Home source selector (uses `language = "en"` so it appears alongside `MkvBase` without conflicting with `Desi`'s `MoviesHunt`).

## What Changed in v4

- **Unique ID & Package (`com.huntfix.MoviesHuntFixPlugin`, `MoviesHuntFix`):** Eliminates conflict with `Desi` repo's `MoviesHunt`.
- **Visible in Home source selector:** Display name is **`MoviesHunt Fix`**, language set to **`en`**.
- **Wider CloudStream compatibility:** Uses `addQuality`, `ActorData`, standard sequential loops (no `addScore`, `addActorNames`, or `amap`).
- **Upgraded Extractors:** Added `HubCloud Pack` (`/video/packs/...` `packData` JSON), `GDFlix Pack` (`/pack/...`), `gdflix.dev`, `gdflix.vip`, `hubcloud.mov`, `hubcloud.pw`, `vcloud.zip`, and `lncd-gdflix.pages.dev`.
- **All v3 fixes retained:** `/lookup.php` JSON search, `h4, h5` AbhiLinks series headings, `movieshunt.cam` domain, empty `<h1>` fix.
