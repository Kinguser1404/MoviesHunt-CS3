# MoviesHunt-CS3 (Fixed v3)

Fixed CloudStream 3 plugin repository for **MoviesHunt**.

## Install in CloudStream (Mobile / Android TV)

1. Uninstall any older **MoviesHunt** extension first (if installed).
2. Open **CloudStream** → **Settings** → **Extensions** → **Add repository**.
3. Enter:
   - **Name:** `MoviesHunt Fix`
   - **Repository URL:**
     ```text
     https://raw.githubusercontent.com/Kinguser1404/MoviesHunt-CS3/main/repo.json
     ```
4. Tap **Add**, open **MoviesHunt Fix**, and tap **Download** on **MoviesHunt (v3)**.

## Fixes in v3

- **Search fixed:** Uses `/lookup.php?q=<query>&page=1` JSON API instead of client-side JS-rendered `/search.html?q=...`.
- **Series links fixed:** Supports both `<h4>` and `<h5>` headings inside `div.download-links-div` on `abhilinks.site` (movie + single-episode + batch fallback).
- **Domain updated:** Defaults to `https://movieshunt.cam` (checks `urls.json` lazily without blocking `runBlocking` init).
- **Title extraction fixed:** Uses `meta[property=og:title]` / first non-blank `<h1>` instead of the empty first `<h1>`.
- **Extractors:** HubCloud, VCloud, and GDFlix variants (`/cloud/` & `/cflare/` Fast Cloud / Quick DL, FSL/FSLv2, Pixeldrain, Instant DL, Buzz, GoFile).
