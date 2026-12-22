<div align="center">

<!-- Language Switcher -->
<p>
  <strong>🌐 Languages:</strong>&nbsp;
  <a href="README.md"><b>🇬🇧 English</b></a> ·
  <a href="docs/README.fa.md">🇮🇷 فارسی</a> ·
  <a href="docs/README.ar.md">🇸🇦 العربية</a> ·
  <a href="docs/README.es.md">🇪🇸 Español</a> ·
  <a href="docs/README.fr.md">🇫🇷 Français</a> ·
  <a href="docs/README.de.md">🇩🇪 Deutsch</a> ·
  <a href="docs/README.tr.md">🇹🇷 Türkçe</a>
</p>

<br />

<h1>✨ Image Swaper</h1>

<p>
  <strong>Swipe through thousands of photos in minutes — fast, private, and 100% offline.</strong>
</p>

<p>
  A modern dark-theme Android photo gallery cleaner built with <strong>Kotlin</strong>, <strong>Jetpack Compose</strong>, <strong>Material 3</strong>, <strong>Room</strong>, and <strong>Coil</strong>.
</p>

<!-- Primary Badges -->
<p>
  <a href="https://github.com/armannnj/ImageSwaper/releases/latest">
    <img src="https://img.shields.io/github/v/release/armannnj/ImageSwaper?style=for-the-badge&color=6366F1&label=Release&logo=github" alt="Latest Release" />
  </a>
  <a href="https://github.com/armannnj/ImageSwaper/releases">
    <img src="https://img.shields.io/github/downloads/armannnj/ImageSwaper/total?style=for-the-badge&color=10B981&label=Downloads&logo=android" alt="Total Downloads" />
  </a>
  <a href="LICENSE">
    <img src="https://img.shields.io/badge/License-MIT-F59E0B?style=for-the-badge&logo=opensourceinitiative&logoColor=white" alt="MIT License" />
  </a>
</p>

<!-- Tech Stack Badges -->
<p>
  <img src="https://img.shields.io/badge/Android-API%2026%2B-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android API 26+" />
  <img src="https://img.shields.io/badge/Kotlin-2.2-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Room-SQLite%20KSP-0EA5E9?style=flat-square&logo=sqlite&logoColor=white" alt="Room" />
  <img src="https://img.shields.io/badge/Coil-Image%20Loader-F43F5E?style=flat-square" alt="Coil" />
  <img src="https://img.shields.io/badge/Languages-8%20%2B%20RTL-8B5CF6?style=flat-square" alt="8 Languages + RTL" />
  <img src="https://img.shields.io/badge/Privacy-100%25%20Offline-10B981?style=flat-square" alt="100% Offline" />
</p>

<br />

<a href="https://github.com/armannnj/ImageSwaper/releases/latest">
  <img src="https://img.shields.io/badge/Download_Latest_Signed_APK-v1.1.1-10B981?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" />
</a>

</div>

---

<div align="center">

<img src="docs/assets/demo.gif" width="280" alt="How it works" />

</div>

## 🎯 How It Works

| Gesture / Action | Color Cue | Behavior |
| :--- | :---: | :--- |
| 👉 **Swipe Right** or tap **Keep** | 🟢 Emerald | Keeps the photo untouched in your gallery |
| 👈 **Swipe Left** or tap **Delete** | 🔴 Coral | Adds the photo to the **Safe Deletion Queue** (never deletes immediately) |
| ↩️ **Tap Undo** | 🟡 Amber | Reverses your last decision with a smooth directional fly-back animation |
| ⏹️ **End Session** | 🟣 Indigo | Pauses anytime, persists all decisions in Room, and lets you resume later |
| 🗑️ **Review Deletion List** | 🛡️ System Prompt | Inspect zoomable photos, restore single/multiple photos, or delete permanently via Android's native confirmation sheet |

> [!TIP]
> **Nothing is ever deleted immediately.** Swiping left only stages unwanted shots in your Deletion Queue. Files are permanently removed only after your explicit confirmation and Android's official system deletion dialog.

---

## ✨ Key Features

- 🃏 **Zero-Flicker Full-Screen Swipe Deck** — Hardware-accelerated `graphicsLayer` physics, directional **KEEP** / **DELETE** stamps, haptic threshold feedback, and Coil preloading for 60/120fps swiping.
- 📂 **Smart Albums & Device Folders** — Clean **All Photos** or jump straight into **Camera**, **Screenshots**, **Downloads**, **WhatsApp**, social apps, or any custom folder with instant search and *"Unreviewed first"* filtering.
- 💾 **Persistent Sessions & Resume Anytime** — Room database snapshots every session and swipe decision transactionally so unfinished sessions can be resumed from the exact photo you left off.
- 🔍 **Review Deletion List** — Responsive photo grid showing total reclaimable space (`MB` / `GB`), full-screen pinch-to-zoom inspection, 1-tap single restore, long-press multi-select restore/delete, and batch system deletion.
- 🌍 **8 Languages + Dynamic RTL/LTR** — First-launch language picker saved persistently and switchable anytime via the top-right `⋮` menu, automatically switching layout direction (`RTL` for Persian & Arabic, `LTR` for others).
- 🔐 **Android 8.0 to 14+ Permissions** — Full support for legacy storage (API 26–32), `READ_MEDIA_IMAGES` (Android 13+), and Selected Photos Access (`READ_MEDIA_VISUAL_USER_SELECTED` on Android 14+).
- 🌙 **Premium Obsidian Dark Theme** — Edge-to-edge minimal dark aesthetic with tabular numeric counters and a dedicated **About** screen.
- 🛡️ **100% Local & Private** — No `INTERNET` permission, no analytics, no cloud uploads. Your photos never leave your device.

---

## 🌍 Supported Languages

| Flag | Language | Native Name | Code | Layout Direction |
| :---: | :--- | :--- | :---: | :---: |
| 🇬🇧 | English | English | `en` | `LTR` |
| 🇮🇷 | Persian | فارسی | `fa` | **`RTL`** |
| 🇸🇦 | Arabic | العربية | `ar` | **`RTL`** |
| 🇪🇸 | Spanish | Español | `es` | `LTR` |
| 🇫🇷 | French | Français | `fr` | `LTR` |
| 🇩🇪 | German | Deutsch | `de` | `LTR` |
| 🇹🇷 | Turkish | Türkçe | `tr` | `LTR` |
| 🇷🇺 | Russian | Русский | `ru` | `LTR` |

---

## 🏗️ Architecture

```mermaid
flowchart LR
    MS["Android MediaStore<br/>+ ContentObserver"] --> Repo["PhotoCleanRepository"]
    Room["Room Database<br/>(Sessions & Queue)"] <--> Repo
    Prefs["LanguagePreferences<br/>(i18n + RTL/LTR)"] --> Activity["MainActivity<br/>CompositionLocalProvider"]
    Repo --> VM["MVVM ViewModels<br/>(StateFlow / SharedFlow)"]
    VM --> UI["Jetpack Compose UI<br/>(Home · Swipe · Review · About)"]
    UI -->|System Delete Flow| Sys["MediaStore.createDeleteRequest<br/>(API 26–37+)"]
```

```text
app/src/main/java/com/arrta/imageswaper/
├── data/
│   ├── local/        # Room AppDatabase, Entities, DAOs, LanguagePreferences
│   ├── media/        # MediaStoreDataSource & AlbumCategorizer
│   └── repository/   # PhotoCleanRepository
├── di/               # AppContainer
├── domain/model/     # PhotoItem, AlbumItem, ReviewSessionSummary, QueuedPhoto
└── ui/
    ├── about/        # AboutScreen
    ├── components/   # SwipeablePhotoDeck, SwipeActionDock, FormatUtils
    ├── home/         # HomeScreen (with ⋮ menu) & HomeViewModel
    ├── i18n/         # AppLanguage, AppStrings, 8-language translations
    ├── language/     # LanguageOnboardingScreen & LanguagePickerDialog
    ├── navigation/   # ImageSwaperNavGraph
    ├── permissions/  # StoragePermissionHelper (API 26–34+)
    ├── review/       # ReviewDeletionScreen & ReviewDeletionViewModel
    ├── swipe/        # SwipeScreen & SwipeViewModel
    └── theme/        # Obsidian Dark ColorScheme, Typography, Theme
```

---

## 📥 Download & Install

> [!IMPORTANT]
> Download the latest signed **Release APK** from [**GitHub Releases**](https://github.com/armannnj/ImageSwaper/releases/latest).
> Because this open-source APK is distributed outside Google Play Store, Play Protect may show an *"Unrecognized app"* prompt on first install — tap **More details → Install anyway** to continue.

---

## 🛠️ Build From Source

```bash
# 1. Clone the repository
git clone https://github.com/armannnj/ImageSwaper.git
cd ImageSwaper

# 2. Build debug APK & run unit tests (Windows)
.\gradlew.bat assembleDebug testDebugUnitTest

# Or on macOS / Linux
./gradlew assembleDebug testDebugUnitTest
```

Open in **Android Studio** (JDK 17+ / 21, Android API 26+) to run directly on an emulator or physical device.

---

## 🤝 Contributing & License

Pull requests, new language translations, and bug reports are always welcome!  
Licensed under the **MIT License** — see [LICENSE](LICENSE) for full details.
