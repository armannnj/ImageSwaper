# Image Swaper

A modern, privacy-first Android photo gallery cleaner built with **Kotlin**, **Jetpack Compose**, **Material 3**, **Room**, and **Coil**. Clean thousands of photos effortlessly with smooth swipe gestures—nothing is ever deleted until your explicit final confirmation.

---

## Download

Download the latest signed APK from the [GitHub Releases](https://github.com/armannnj/ImageSwaper/releases/latest) page.

> **Note:** Because this is a self-signed open-source APK distributed outside the Google Play Store, Android's Play Protect may display an "Unrecognized app" prompt on first install—tap **More details → Install anyway** to proceed.

---

## Features

- **Full-Screen Swipe Review**: Smooth physics-driven card deck with directional **KEEP** (swipe right) and **DELETE** queue (swipe left) visual stamps, haptic feedback, and zero-flicker image preloading.
- **Safe Deletion Queue**: Swiping left queues photos rather than deleting them immediately. Review all marked photos, inspect full-screen with pinch-to-zoom, restore individual or multiple photos, or batch delete.
- **Android System Deletion Flow**: Permanently removes photos only after an explicit in-app confirmation dialog followed by Android's native system deletion prompt (`MediaStore.createDeleteRequest` on Android 11+, `RecoverableSecurityException` on Android 10, and scoped `ContentResolver` deletion on Android 8–9).
- **Albums & Smart Categories**: Clean **All Photos** or filter by **Camera**, **Screenshots**, **Downloads**, **WhatsApp**, and every other album/folder on your device.
- **Unfinished Sessions & End Session**: Pause and exit any session at any time—every swipe decision is persisted in Room so you can resume right where you left off or delete queued photos later.
- **Undo Support**: Instantly undo previous swipe decisions with directional fly-back animation.
- **Modern Dark UI**: Obsidian/graphite dark theme, edge-to-edge layout, tabular counters, and responsive grids.
- **Android 8.0 to 14+ Permissions**: Full support for legacy storage permissions (API 26–32), `READ_MEDIA_IMAGES` (Android 13+), and Selected Photos Access (`READ_MEDIA_VISUAL_USER_SELECTED` on Android 14+).
- **100% Local & Private**: Zero network permissions, zero telemetry—your photos never leave your device.

---

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose, Material 3, Navigation Compose
- **Architecture**: MVVM + Repository Pattern (`StateFlow` / `SharedFlow`)
- **Local Persistence**: Room (`SessionDao`, `DeletionQueueDao`, KSP)
- **Media Access**: Android `MediaStore` + `ContentObserver`
- **Image Loading**: Coil (`coil-compose`) with memory & disk caching
- **Min SDK**: API 26 (Android 8.0)

---

## Project Structure

```text
app/src/main/java/com/arrta/imageswaper/
├── data/
│   ├── local/        # Room database, entities, DAOs, converters
│   ├── media/        # MediaStoreDataSource & AlbumCategorizer
│   └── repository/   # PhotoCleanRepository
├── di/               # AppContainer
├── domain/model/     # PhotoItem, AlbumItem, ReviewSessionSummary, QueuedPhoto
└── ui/
    ├── components/   # SwipeablePhotoDeck, SwipeActionDock, FormatUtils
    ├── home/         # HomeScreen & HomeViewModel
    ├── navigation/   # ImageSwaperNavGraph
    ├── permissions/  # StoragePermissionHelper (API 26–34+)
    ├── review/       # ReviewDeletionScreen & ReviewDeletionViewModel
    ├── swipe/        # SwipeScreen & SwipeViewModel
    └── theme/        # Dark ColorScheme, Typography, Theme
```

---

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/armannnj/ImageSwaper.git
   ```
2. Open the project in **Android Studio** (JDK 17+ / 21).
3. Sync Gradle and run on an Android emulator or physical device (API 26+).

Or build a debug APK from the command line:

```bash
# Windows
.\gradlew.bat assembleDebug testDebugUnitTest

# macOS / Linux
./gradlew assembleDebug testDebugUnitTest
```

---

## License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.
