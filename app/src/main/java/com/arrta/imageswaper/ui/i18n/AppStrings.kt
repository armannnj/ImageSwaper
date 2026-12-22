package com.arrta.imageswaper.ui.i18n

import androidx.compose.runtime.staticCompositionLocalOf
import com.arrta.imageswaper.domain.model.AlbumCategory

data class AppStrings(
    val language: AppLanguage,
    // Common
    val appName: String,
    val cancel: String,
    val back: String,
    val continueAction: String,
    val close: String,
    val refresh: String,
    val searchAlbums: String,
    val unknownDate: String,
    val photoUnit: (Int) -> String,

    // Language Onboarding & Menu
    val welcomeTitle: String,
    val welcomeSubtitle: String,
    val chooseLanguageTitle: String,
    val rtlLabel: String,
    val ltrLabel: String,
    val moreOptions: String,
    val menuLanguage: String,
    val menuAbout: String,

    // About Screen
    val aboutTitle: String,
    val aboutTagline: String,
    val aboutDescription: String,
    val versionLabel: String,
    val developerLabel: String,
    val licenseLabel: String,
    val licenseValue: String,
    val sourceCodeTitle: String,
    val sourceCodeSubtitle: String,
    val releasesTitle: String,
    val releasesSubtitle: String,
    val privacyFeatureTitle: String,
    val privacyFeatureSubtitle: String,
    val safeQueueFeatureTitle: String,
    val safeQueueFeatureSubtitle: String,
    val openSourceFeatureTitle: String,
    val openSourceFeatureSubtitle: String,

    // Home Screen
    val homeTaglineNoAccess: String,
    val searchAlbumsHint: String,
    val clearSearch: String,
    val partialAccessTitle: String,
    val partialAccessSubtitle: String,
    val manage: String,
    val unfinishedSessions: String,
    val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String,
    val keptAndQueued: (kept: Int, queued: Int) -> String,
    val resume: String,
    val dismissUnfinished: String,
    val fullGalleryBadge: String,
    val unreviewedBadge: (Int) -> String,
    val allPhotos: String,
    val cleanNow: String,
    val start: String,
    val albumsAndFolders: String,
    val unreviewedFirst: String,
    val includeKept: String,
    val allFolders: String,
    val categoryName: (AlbumCategory) -> String,
    val noCategoryFolderFound: (String) -> String,
    val noMatchingAlbums: String,
    val tryAllFoldersHint: String,
    val newPhotosBadge: (Int) -> String,
    val photosInQueueTitle: (Int) -> String,
    val readyToReviewBytes: (String) -> String,
    val review: String,
    val resumeDialogTitle: (String) -> String,
    val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String,
    val resumeSession: String,
    val startFresh: String,
    val noPhotosFoundInAlbum: (String) -> String,
    val noPhotosAvailableToReview: (String) -> String,
    val sessionHasNoRemaining: String,

    // Permission Onboarding
    val onboardingTitle: String,
    val onboardingSubtitle: String,
    val bulletKeepTitle: String,
    val bulletKeepSub: String,
    val bulletDeleteTitle: String,
    val bulletDeleteSub: String,
    val bulletPrivateTitle: String,
    val bulletPrivateSub: String,
    val allowPhotoAccess: String,
    val openSystemSettings: String,

    // Swipe Screen
    val reviewingFallback: String,
    val allReviewedZeroLeft: (Int) -> String,
    val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String,
    val endSession: String,
    val sessionSavedTitle: String,
    val sessionSavedProgress: (reviewed: Int, total: Int) -> String,
    val sessionSavedFallback: String,
    val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String,
    val reviewDeletionListCount: (Int) -> String,
    val deleteLater: String,
    val sessionCompleteTitle: String,
    val sessionCompleteBody: (total: Int, albumName: String) -> String,
    val keptSafe: String,
    val untouched: String,
    val markedToDelete: String,
    val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String,
    val deleteLaterBack: String,
    val backToAlbums: String,
    val undoLastDecision: String,
    val keepStamp: String,
    val keepStampSub: String,
    val deleteStamp: String,
    val deleteStampSub: String,
    val undo: String,
    val delete: String,
    val keep: String,
    val togglePhotoInfo: String,

    // Review Deletion Screen
    val reviewDeletionTitle: String,
    val selectedTitle: (Int) -> String,
    val selectedOfTotal: (formattedBytes: String, total: Int) -> String,
    val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String,
    val selectAll: String,
    val clear: String,
    val safetyBanner: String,
    val restoreSelected: (Int) -> String,
    val restoreAll: String,
    val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String,
    val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String,
    val confirmDeleteTitle: (Int) -> String,
    val confirmDeleteBody: (count: Int, formattedBytes: String) -> String,
    val deletePermanently: String,
    val restoreAllTitle: (Int) -> String,
    val restoreAllBody: String,
    val keepInQueue: String,
    val restorePhoto: String,
    val storageReclaimedTitle: String,
    val storageReclaimedBody: (count: Int, formattedBytes: String) -> String,
    val emptyQueueTitle: String,
    val emptyQueueBody: String,
    val restoredSingleMsg: (String) -> String,
    val restoredMultipleMsg: (Int) -> String,
    val restoredAllMsg: (Int) -> String,
    val deletionCancelledMsg: String,
    val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String,
    val cleanedMissingMsg: (Int) -> String,
    val deleteFailedMsg: (Int) -> String,
    val systemDialogErrorMsg: String
)

fun stringsFor(language: AppLanguage): AppStrings = when (language) {
    AppLanguage.ENGLISH -> EnglishStrings
    AppLanguage.PERSIAN -> PersianStrings
    AppLanguage.ARABIC -> ArabicStrings
    AppLanguage.SPANISH -> SpanishStrings
    AppLanguage.FRENCH -> FrenchStrings
    AppLanguage.GERMAN -> GermanStrings
    AppLanguage.TURKISH -> TurkishStrings
    AppLanguage.RUSSIAN -> RussianStrings
}

val LocalAppStrings = staticCompositionLocalOf<AppStrings> { EnglishStrings }
