package com.arrta.imageswaper.ui.i18n

import androidx.compose.runtime.staticCompositionLocalOf
import com.arrta.imageswaper.domain.model.AlbumCategory

abstract class AppStrings {
    abstract val language: AppLanguage
    // Common
    abstract val appName: String
    abstract val cancel: String
    abstract val back: String
    abstract val continueAction: String
    abstract val close: String
    abstract val refresh: String
    abstract val searchAlbums: String
    abstract val unknownDate: String
    abstract val photoUnit: (Int) -> String

    // Language Onboarding & Menu
    abstract val welcomeTitle: String
    abstract val welcomeSubtitle: String
    abstract val chooseLanguageTitle: String
    abstract val rtlLabel: String
    abstract val ltrLabel: String
    abstract val moreOptions: String
    abstract val menuLanguage: String
    abstract val menuAbout: String

    // About Screen
    abstract val aboutTitle: String
    abstract val aboutTagline: String
    abstract val aboutDescription: String
    abstract val versionLabel: String
    abstract val developerLabel: String
    abstract val licenseLabel: String
    abstract val licenseValue: String
    abstract val sourceCodeTitle: String
    abstract val sourceCodeSubtitle: String
    abstract val releasesTitle: String
    abstract val releasesSubtitle: String
    abstract val privacyFeatureTitle: String
    abstract val privacyFeatureSubtitle: String
    abstract val safeQueueFeatureTitle: String
    abstract val safeQueueFeatureSubtitle: String
    abstract val openSourceFeatureTitle: String
    abstract val openSourceFeatureSubtitle: String

    // Home Screen
    abstract val homeTaglineNoAccess: String
    abstract val searchAlbumsHint: String
    abstract val clearSearch: String
    abstract val partialAccessTitle: String
    abstract val partialAccessSubtitle: String
    abstract val manage: String
    abstract val unfinishedSessions: String
    abstract val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String
    abstract val keptAndQueued: (kept: Int, queued: Int) -> String
    abstract val resume: String
    abstract val dismissUnfinished: String
    abstract val fullGalleryBadge: String
    abstract val unreviewedBadge: (Int) -> String
    abstract val allPhotos: String
    abstract val cleanNow: String
    abstract val start: String
    abstract val albumsAndFolders: String
    abstract val unreviewedFirst: String
    abstract val includeKept: String
    abstract val allFolders: String
    abstract val categoryName: (AlbumCategory) -> String
    abstract val noCategoryFolderFound: (String) -> String
    abstract val noMatchingAlbums: String
    abstract val tryAllFoldersHint: String
    abstract val newPhotosBadge: (Int) -> String
    abstract val photosInQueueTitle: (Int) -> String
    abstract val readyToReviewBytes: (String) -> String
    abstract val review: String
    abstract val resumeDialogTitle: (String) -> String
    abstract val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String
    abstract val resumeSession: String
    abstract val startFresh: String
    abstract val noPhotosFoundInAlbum: (String) -> String
    abstract val noPhotosAvailableToReview: (String) -> String
    abstract val sessionHasNoRemaining: String

    // Permission Onboarding
    abstract val onboardingTitle: String
    abstract val onboardingSubtitle: String
    abstract val bulletKeepTitle: String
    abstract val bulletKeepSub: String
    abstract val bulletDeleteTitle: String
    abstract val bulletDeleteSub: String
    abstract val bulletPrivateTitle: String
    abstract val bulletPrivateSub: String
    abstract val allowPhotoAccess: String
    abstract val openSystemSettings: String

    // Swipe Screen
    abstract val reviewingFallback: String
    abstract val allReviewedZeroLeft: (Int) -> String
    abstract val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String
    abstract val endSession: String
    abstract val sessionSavedTitle: String
    abstract val sessionSavedProgress: (reviewed: Int, total: Int) -> String
    abstract val sessionSavedFallback: String
    abstract val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String
    abstract val reviewDeletionListCount: (Int) -> String
    abstract val deleteLater: String
    abstract val sessionCompleteTitle: String
    abstract val sessionCompleteBody: (total: Int, albumName: String) -> String
    abstract val keptSafe: String
    abstract val untouched: String
    abstract val markedToDelete: String
    abstract val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String
    abstract val deleteLaterBack: String
    abstract val backToAlbums: String
    abstract val undoLastDecision: String
    abstract val keepStamp: String
    abstract val keepStampSub: String
    abstract val deleteStamp: String
    abstract val deleteStampSub: String
    abstract val undo: String
    abstract val delete: String
    abstract val keep: String
    abstract val togglePhotoInfo: String

    // Review Deletion Screen
    abstract val reviewDeletionTitle: String
    abstract val selectedTitle: (Int) -> String
    abstract val selectedOfTotal: (formattedBytes: String, total: Int) -> String
    abstract val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String
    abstract val selectAll: String
    abstract val clear: String
    abstract val safetyBanner: String
    abstract val restoreSelected: (Int) -> String
    abstract val restoreAll: String
    abstract val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String
    abstract val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String
    abstract val confirmDeleteTitle: (Int) -> String
    abstract val confirmDeleteBody: (count: Int, formattedBytes: String) -> String
    abstract val deletePermanently: String
    abstract val restoreAllTitle: (Int) -> String
    abstract val restoreAllBody: String
    abstract val keepInQueue: String
    abstract val restorePhoto: String
    abstract val storageReclaimedTitle: String
    abstract val storageReclaimedBody: (count: Int, formattedBytes: String) -> String
    abstract val emptyQueueTitle: String
    abstract val emptyQueueBody: String
    abstract val restoredSingleMsg: (String) -> String
    abstract val restoredMultipleMsg: (Int) -> String
    abstract val restoredAllMsg: (Int) -> String
    abstract val deletionCancelledMsg: String
    abstract val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String
    abstract val cleanedMissingMsg: (Int) -> String
    abstract val deleteFailedMsg: (Int) -> String
    abstract val systemDialogErrorMsg: String
}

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
