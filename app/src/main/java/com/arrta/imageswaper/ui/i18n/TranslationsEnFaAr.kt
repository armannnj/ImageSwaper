package com.arrta.imageswaper.ui.i18n

import com.arrta.imageswaper.domain.model.AlbumCategory

internal object EnglishStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.ENGLISH
    override val appName: String = "Image Swaper"
    override val cancel: String = "Cancel"
    override val back: String = "Back"
    override val continueAction: String = "Continue"
    override val close: String = "Close"
    override val refresh: String = "Refresh gallery"
    override val searchAlbums: String = "Search albums"
    override val unknownDate: String = "Unknown date"
    override val photoUnit: (Int) -> String = { n -> if (n == 1) "photo" else "photos" }

    override val welcomeTitle: String = "Choose Your Language"
    override val welcomeSubtitle: String = "Pick your preferred language. You can change it anytime from the top menu."
    override val chooseLanguageTitle: String = "Language"
    override val rtlLabel: String = "RTL"
    override val ltrLabel: String = "LTR"
    override val moreOptions: String = "More options"
    override val menuLanguage: String = "Language"
    override val menuAbout: String = "About"

    override val aboutTitle: String = "About Image Swaper"
    override val aboutTagline: String = "Fast, private swipe-based photo gallery cleaner"
    override val aboutDescription: String = "Image Swaper helps you declutter thousands of device photos effortlessly with smooth swipe gestures. Swipe right to keep, swipe left to queue for deletion, and review every marked photo before permanent removal."
    override val versionLabel: String = "Version"
    override val developerLabel: String = "Developer"
    override val licenseLabel: String = "License"
    override val licenseValue: String = "MIT Open Source"
    override val sourceCodeTitle: String = "GitHub Repository"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "Check Updates & Releases"
    override val releasesSubtitle: String = "Download the latest signed APK from GitHub"
    override val privacyFeatureTitle: String = "100% Local & Private"
    override val privacyFeatureSubtitle: String = "Zero internet tracking — photos never leave your device"
    override val safeQueueFeatureTitle: String = "Safe Deletion Queue"
    override val safeQueueFeatureSubtitle: String = "Nothing is deleted until Android's final confirmation"
    override val openSourceFeatureTitle: String = "Free & Open Source"
    override val openSourceFeatureSubtitle: String = "Transparent code licensed under MIT"

    override val homeTaglineNoAccess: String = "Swipe rapidly to declutter your gallery"
    override val searchAlbumsHint: String = "Filter albums or folders..."
    override val clearSearch: String = "Clear search"
    override val partialAccessTitle: String = "Selected Photos Access Active"
    override val partialAccessSubtitle: String = "Showing only photos you shared with Image Swaper."
    override val manage: String = "Manage"
    override val unfinishedSessions: String = "Unfinished Sessions"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "$rev/$tot reviewed  •  $rem left" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "Kept $k  •  Queued $q" }
    override val resume: String = "Resume"
    override val dismissUnfinished: String = "Dismiss unfinished session"
    override val fullGalleryBadge: String = "FULL GALLERY"
    override val unreviewedBadge: (Int) -> String = { n -> "$n unreviewed" }
    override val allPhotos: String = "All Photos"
    override val cleanNow: String = "Clean Now"
    override val start: String = "Start"
    override val albumsAndFolders: String = "Albums & Folders"
    override val unreviewedFirst: String = "Unreviewed first"
    override val includeKept: String = "Include kept"
    override val allFolders: String = "All Folders"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "All Photos"
            AlbumCategory.CAMERA -> "Camera"
            AlbumCategory.SCREENSHOTS -> "Screenshots"
            AlbumCategory.DOWNLOADS -> "Downloads"
            AlbumCategory.WHATSAPP -> "WhatsApp"
            AlbumCategory.SOCIAL -> "Social"
            AlbumCategory.OTHER -> "Other"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "No $label folder found on device" }
    override val noMatchingAlbums: String = "No matching albums found"
    override val tryAllFoldersHint: String = "Try selecting All Folders or refreshing your media library."
    override val newPhotosBadge: (Int) -> String = { n -> "$n new" }
    override val photosInQueueTitle: (Int) -> String = { n -> "$n ${if (n == 1) "photo" else "photos"} in deletion queue" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b ready to review & delete" }
    override val review: String = "Review"
    override val resumeDialogTitle: (String) -> String = { name -> "Resume $name?" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "You have an unfinished session with $rev of $tot photos reviewed ($rem remaining). Would you like to continue where you left off or start a new session?"
    }
    override val resumeSession: String = "Resume Session"
    override val startFresh: String = "Start Fresh"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "No photos found in $name." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "No photos available to review in $name." }
    override val sessionHasNoRemaining: String = "That session has no remaining photos to review."

    override val onboardingTitle: String = "Clean your gallery in minutes"
    override val onboardingSubtitle: String = "Swipe right to keep photos, or swipe left to queue unwanted shots. Nothing is ever deleted until your explicit final confirmation."
    override val bulletKeepTitle: String = "Swipe Right = Keep"
    override val bulletKeepSub: String = "Photo stays untouched in its album"
    override val bulletDeleteTitle: String = "Swipe Left = Deletion Queue"
    override val bulletDeleteSub: String = "Review, restore, or batch delete whenever ready"
    override val bulletPrivateTitle: String = "100% Local & Private"
    override val bulletPrivateSub: String = "Photos never leave your device"
    override val allowPhotoAccess: String = "Allow Photo Access"
    override val openSystemSettings: String = "Open System App Settings"

    override val reviewingFallback: String = "Reviewing"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "All $tot reviewed  •  0 remaining" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "Photo $cur of $tot  •  $rem left" }
    override val endSession: String = "End Session"
    override val sessionSavedTitle: String = "Session Saved"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "Your progress ($rev of $tot reviewed) has been saved so you can resume anytime. "
    }
    override val sessionSavedFallback: String = "All current review decisions have been saved. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b ->
        "You currently have $n ${if (n == 1) "photo" else "photos"} ($b) marked in the deletion queue."
    }
    override val reviewDeletionListCount: (Int) -> String = { n -> "Review Deletion List ($n)" }
    override val deleteLater: String = "Delete Later"
    override val sessionCompleteTitle: String = "Session Complete"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "You reviewed all $tot photos in $album." }
    override val keptSafe: String = "Kept Safe"
    override val untouched: String = "Untouched"
    override val markedToDelete: String = "Marked to Delete"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Review Deletion List ($n  •  $b)" }
    override val deleteLaterBack: String = "Delete Later (Back to Albums)"
    override val backToAlbums: String = "Back to Albums"
    override val undoLastDecision: String = "Undo Last Photo Decision"
    override val keepStamp: String = "KEEP"
    override val keepStampSub: String = "Safe in gallery"
    override val deleteStamp: String = "DELETE"
    override val deleteStampSub: String = "Add to queue"
    override val undo: String = "Undo"
    override val delete: String = "Delete"
    override val keep: String = "Keep"
    override val togglePhotoInfo: String = "Toggle photo info"

    override val reviewDeletionTitle: String = "Review Deletion List"
    override val selectedTitle: (Int) -> String = { n -> "$n Selected" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "$b selected of $tot" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n ${if (n == 1) "photo" else "photos"}  •  $b to free" }
    override val selectAll: String = "Select All"
    override val clear: String = "Clear"
    override val safetyBanner: String = "Nothing is deleted yet. Tap a photo to inspect, tap undo on any card to restore, or long-press to multi-select."
    override val restoreSelected: (Int) -> String = { n -> "Restore ($n)" }
    override val restoreAll: String = "Restore All"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Delete ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Delete All ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "Permanently delete $n ${if (n == 1) "photo" else "photos"}?" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "You are about to permanently remove $n ${if (n == 1) "photo" else "photos"} ($b) from your device. Android will confirm final removal. Deleted photos cannot be recovered here."
    }
    override val deletePermanently: String = "Delete Permanently"
    override val restoreAllTitle: (Int) -> String = { n -> "Restore all $n photos?" }
    override val restoreAllBody: String = "All marked photos will be removed from the deletion queue and kept safely in your gallery."
    override val keepInQueue: String = "Keep in Queue"
    override val restorePhoto: String = "Restore Photo"
    override val storageReclaimedTitle: String = "Storage Reclaimed!"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "Permanently deleted $n ${if (n == 1) "photo" else "photos"} and freed $b of space."
    }
    override val emptyQueueTitle: String = "Deletion Queue is Empty"
    override val emptyQueueBody: String = "Swipe left on unwanted photos during a cleaning session to queue them here for final review."
    override val restoredSingleMsg: (String) -> String = { name -> "Restored $name" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "Restored $n ${if (n == 1) "photo" else "photos"}" }
    override val restoredAllMsg: (Int) -> String = { n -> "Restored all $n photos to safe state" }
    override val deletionCancelledMsg: String = "Deletion cancelled — no photos were deleted."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "Permanently deleted $n ${if (n == 1) "photo" else "photos"} ($b freed)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "Cleaned $n already-removed items from queue" }
    override val deleteFailedMsg: (Int) -> String = { n -> "Could not delete selected photos ($n failed)." }
    override val systemDialogErrorMsg: String = "Unable to open system confirmation dialog."
}

internal object PersianStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.PERSIAN
    override val appName: String = "Image Swaper"
    override val cancel: String = "انصراف"
    override val back: String = "بازگشت"
    override val continueAction: String = "ادامه"
    override val close: String = "بستن"
    override val refresh: String = "به‌روزرسانی گالری"
    override val searchAlbums: String = "جستجوی آلبوم‌ها"
    override val unknownDate: String = "تاریخ نامشخص"
    override val photoUnit: (Int) -> String = { "عکس" }

    override val welcomeTitle: String = "زبان برنامه را انتخاب کنید"
    override val welcomeSubtitle: String = "زبان دلخواهتان را انتخاب کنید. هر زمان می‌توانید از منوی سه‌نقطه بالا آن را تغییر دهید."
    override val chooseLanguageTitle: String = "انتخاب زبان"
    override val rtlLabel: String = "راست‌چین"
    override val ltrLabel: String = "چپ‌چین"
    override val moreOptions: String = "گزینه‌های بیشتر"
    override val menuLanguage: String = "زبان برنامه"
    override val menuAbout: String = "درباره برنامه"

    override val aboutTitle: String = "درباره Image Swaper"
    override val aboutTagline: String = "پاکسازی سریع و امن گالری عکس با حرکت سوایپ"
    override val aboutDescription: String = "Image Swaper به شما کمک می‌کند هزاران عکس گالری گوشی خود را به‌سرعت و با سوایپ نرم مرتب و پاکسازی کنید. سوایپ به راست برای نگه‌داشتن، سوایپ به چپ برای افزودن به صف حذف، و بررسی نهایی پیش از حذف دائمی."
    override val versionLabel: String = "نسخه"
    override val developerLabel: String = "توسعه‌دهنده"
    override val licenseLabel: String = "لایسنس"
    override val licenseValue: String = "متن‌باز (MIT)"
    override val sourceCodeTitle: String = "مخزن گیتهاب"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "بررسی نسخه‌ها و آپدیت‌ها"
    override val releasesSubtitle: String = "دانلود آخرین نسخه امضاشده از GitHub Releases"
    override val privacyFeatureTitle: String = "۱۰۰٪ محلی و خصوصی"
    override val privacyFeatureSubtitle: String = "بدون دسترسی اینترنت و ردیابی — عکس‌ها از گوشی خارج نمی‌شوند"
    override val safeQueueFeatureTitle: String = "صف حذف امن"
    override val safeQueueFeatureSubtitle: String = "هیچ عکسی تا تایید نهایی سیستم اندروید حذف نمی‌شود"
    override val openSourceFeatureTitle: String = "رایگان و متن‌باز"
    override val openSourceFeatureSubtitle: String = "کد شفاف منتشرشده تحت لایسنس MIT"

    override val homeTaglineNoAccess: String = "گالری خود را سریع با سوایپ مرتب کنید"
    override val searchAlbumsHint: String = "جستجو در آلبوم‌ها و پوشه‌ها..."
    override val clearSearch: String = "پاک کردن جستجو"
    override val partialAccessTitle: String = "دسترسی انتخابی عکس‌ها فعال است"
    override val partialAccessSubtitle: String = "فقط عکس‌هایی نمایش داده می‌شوند که با برنامه به اشتراک گذاشته‌اید."
    override val manage: String = "مدیریت"
    override val unfinishedSessions: String = "جلسات ناتمام"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "$rev از $tot بررسی شده  •  $rem باقی‌مانده" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "نگه‌داشته: $k  •  صف حذف: $q" }
    override val resume: String = "ادامه"
    override val dismissUnfinished: String = "بستن جلسه ناتمام"
    override val fullGalleryBadge: String = "کل گالری"
    override val unreviewedBadge: (Int) -> String = { n -> "$n بررسی‌نشده" }
    override val allPhotos: String = "همه عکس‌ها"
    override val cleanNow: String = "شروع پاکسازی"
    override val start: String = "شروع"
    override val albumsAndFolders: String = "آلبوم‌ها و پوشه‌ها"
    override val unreviewedFirst: String = "اول بررسی‌نشده‌ها"
    override val includeKept: String = "شامل نگه‌داشته‌شده‌ها"
    override val allFolders: String = "همه پوشه‌ها"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "همه عکس‌ها"
            AlbumCategory.CAMERA -> "دوربین"
            AlbumCategory.SCREENSHOTS -> "اسکرین‌شات‌ها"
            AlbumCategory.DOWNLOADS -> "دانلودها"
            AlbumCategory.WHATSAPP -> "واتساپ"
            AlbumCategory.SOCIAL -> "شبکه‌های اجتماعی"
            AlbumCategory.OTHER -> "سایر"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "پوشه‌ای برای «$label» روی دستگاه پیدا نشد" }
    override val noMatchingAlbums: String = "آلبومی با این مشخصات پیدا نشد"
    override val tryAllFoldersHint: String = "گزینه «همه پوشه‌ها» را انتخاب کنید یا گالری را به‌روزرسانی کنید."
    override val newPhotosBadge: (Int) -> String = { n -> "$n جدید" }
    override val photosInQueueTitle: (Int) -> String = { n -> "$n عکس در صف حذف" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b آماده بررسی و آزادسازی" }
    override val review: String = "بررسی"
    override val resumeDialogTitle: (String) -> String = { name -> "ادامه جلسه «$name»؟" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "یک جلسه ناتمام با $rev عکس بررسی‌شده از $tot ($rem باقی‌مانده) دارید. مایلید از همان‌جا ادامه دهید یا جلسه جدیدی شروع کنید؟"
    }
    override val resumeSession: String = "ادامه جلسه قبلی"
    override val startFresh: String = "شروع از اول"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "عکسی در آلبوم $name پیدا نشد." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "عکسی برای بررسی در $name وجود ندارد." }
    override val sessionHasNoRemaining: String = "عکس باقی‌مانده‌ای در این جلسه وجود ندارد."

    override val onboardingTitle: String = "گالری را در چند دقیقه خلوت کنید"
    override val onboardingSubtitle: String = "به راست سوایپ کنید تا عکس بماند، به چپ سوایپ کنید تا به صف حذف برود. هیچ عکسی بدون تایید نهایی شما حذف نخواهد شد."
    override val bulletKeepTitle: String = "سوایپ به راست = نگه‌داشتن"
    override val bulletKeepSub: String = "عکس بدون تغییر در آلبوم خود باقی می‌ماند"
    override val bulletDeleteTitle: String = "سوایپ به چپ = صف حذف"
    override val bulletDeleteSub: String = "هر زمان خواستید مرور، بازیابی یا به‌صورت گروهی حذف کنید"
    override val bulletPrivateTitle: String = "۱۰۰٪ محلی و خصوصی"
    override val bulletPrivateSub: String = "عکس‌های شما هرگز از دستگاه خارج نمی‌شوند"
    override val allowPhotoAccess: String = "اعطای دسترسی به عکس‌ها"
    override val openSystemSettings: String = "باز کردن تنظیمات برنامه"

    override val reviewingFallback: String = "در حال بررسی"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "همه $tot عکس بررسی شد  •  ۰ باقی‌مانده" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "عکس $cur از $tot  •  $rem باقی‌مانده" }
    override val endSession: String = "پایان جلسه"
    override val sessionSavedTitle: String = "جلسه ذخیره شد"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "پیشرفت شما ($rev از $tot عکس بررسی‌شده) ذخیره شد و هر زمان می‌توانید ادامه دهید. "
    }
    override val sessionSavedFallback: String = "تمامی تصمیم‌های فعلی شما با موفقیت ذخیره شدند. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b ->
        "هم‌اکنون $n عکس ($b) در لیست صف حذف قرار دارد."
    }
    override val reviewDeletionListCount: (Int) -> String = { n -> "بررسی لیست حذف ($n)" }
    override val deleteLater: String = "حذف در زمان دیگر"
    override val sessionCompleteTitle: String = "جلسه به پایان رسید"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "همه $tot عکس موجود در «$album» بررسی شدند." }
    override val keptSafe: String = "نگه‌داشته شد"
    override val untouched: String = "بدون تغییر"
    override val markedToDelete: String = "در صف حذف"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "بررسی لیست حذف ($n  •  $b)" }
    override val deleteLaterBack: String = "حذف بعدی (بازگشت به آلبوم‌ها)"
    override val backToAlbums: String = "بازگشت به آلبوم‌ها"
    override val undoLastDecision: String = "برگرداندن آخرین تصمیم"
    override val keepStamp: String = "نگه‌دار"
    override val keepStampSub: String = "امن در گالری"
    override val deleteStamp: String = "حذف"
    override val deleteStampSub: String = "افزودن به صف"
    override val undo: String = "برگشت"
    override val delete: String = "حذف"
    override val keep: String = "نگه‌دار"
    override val togglePhotoInfo: String = "نمایش/مخفی اطلاعات عکس"

    override val reviewDeletionTitle: String = "بررسی لیست حذف"
    override val selectedTitle: (Int) -> String = { n -> "$n انتخاب‌شده" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "$b انتخاب‌شده از $tot عکس" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n عکس  •  $b قابل آزادسازی" }
    override val selectAll: String = "انتخاب همه"
    override val clear: String = "لغو انتخاب"
    override val safetyBanner: String = "هنوز هیچ عکسی حذف نشده است. برای مشاهده تمام‌صفحه روی عکس بزنید، با دکمه برگشت بازیابی کنید یا با لمس طولانی چند عکس انتخاب کنید."
    override val restoreSelected: (Int) -> String = { n -> "بازیابی ($n)" }
    override val restoreAll: String = "بازیابی همه"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "حذف ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "حذف همه ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "حذف دائمی $n عکس؟" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "شما در آستانه حذف دائمی $n عکس ($b) از حافظه دستگاه هستید. سیستم اندروید تایید نهایی را نمایش می‌دهد. پس از حذف، امکان بازیابی از اینجا وجود ندارد."
    }
    override val deletePermanently: String = "حذف دائمی"
    override val restoreAllTitle: (Int) -> String = { n -> "بازیابی همه $n عکس؟" }
    override val restoreAllBody: String = "تمامی عکس‌های علامت‌گذاری‌شده از صف حذف خارج شده و در گالری شما محفوظ می‌مانند."
    override val keepInQueue: String = "ماندن در صف"
    override val restorePhoto: String = "بازیابی عکس"
    override val storageReclaimedTitle: String = "فضای ذخیره‌سازی آزاد شد!"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b -> "$n عکس به‌طور دائمی حذف شد و $b فضا آزاد گردید." }
    override val emptyQueueTitle: String = "لیست صف حذف خالی است"
    override val emptyQueueBody: String = "در جلسات پاکسازی، عکس‌های ناخواسته را به چپ سوایپ کنید تا پیش از حذف نهایی اینجا جمع شوند."
    override val restoredSingleMsg: (String) -> String = { name -> "«$name» بازیابی شد" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "$n عکس بازیابی شد" }
    override val restoredAllMsg: (Int) -> String = { n -> "همه $n عکس به حالت امن بازیابی شدند" }
    override val deletionCancelledMsg: String = "حذف لغو شد — هیچ عکسی پاک نشد."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "$n عکس به‌طور دائمی حذف شد ($b آزاد شد)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "$n موردِ از قبل پاک‌شده از صف حذف شد" }
    override val deleteFailedMsg: (Int) -> String = { n -> "حذف برخی عکس‌ها ناموفق بود ($n خطا)." }
    override val systemDialogErrorMsg: String = "امکان باز کردن پنجره تایید سیستم اندروید وجود نداشت."
}

internal object ArabicStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.ARABIC
    override val appName: String = "Image Swaper"
    override val cancel: String = "إلغاء"
    override val back: String = "رجوع"
    override val continueAction: String = "متابعة"
    override val close: String = "إغلاق"
    override val refresh: String = "تحديث المعرض"
    override val searchAlbums: String = "البحث في الألبومات"
    override val unknownDate: String = "تاريخ غير معروف"
    override val photoUnit: (Int) -> String = { n -> if (n == 1) "صورة" else "صور" }

    override val welcomeTitle: String = "اختر لغتك المفضلة"
    override val welcomeSubtitle: String = "اختر لغة التطبيق. يمكنك تغييرها لاحقاً في أي وقت من قائمة الخيارات."
    override val chooseLanguageTitle: String = "اللغة"
    override val rtlLabel: String = "يمين لليسار"
    override val ltrLabel: String = "يسار لليمين"
    override val moreOptions: String = "المزيد من الخيارات"
    override val menuLanguage: String = "اللغة"
    override val menuAbout: String = "حول التطبيق"

    override val aboutTitle: String = "حول Image Swaper"
    override val aboutTagline: String = "تنظيف سريع وآمن لمعرض الصور بحركات السحب"
    override val aboutDescription: String = "يساعدك Image Swaper على تنظيف آلاف الصور بسهولة عبر السحب السلس. اسحب لليمين للاحتفاظ بالصورة، ولليسار لإضافتها إلى قائمة الحذف، ثم راجع جميع الصور قبل الحذف النهائي."
    override val versionLabel: String = "الإصدار"
    override val developerLabel: String = "المطور"
    override val licenseLabel: String = "الترخيص"
    override val licenseValue: String = "مفتوح المصدر (MIT)"
    override val sourceCodeTitle: String = "مستودع GitHub"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "التحديثات والإصدارات"
    override val releasesSubtitle: String = "تنزيل أحدث إصدار موقّع من GitHub"
    override val privacyFeatureTitle: String = "محلي وخاص ١٠٠٪"
    override val privacyFeatureSubtitle: String = "بدون تتبع أو رفع — صورك لا تغادر جهازك أبداً"
    override val safeQueueFeatureTitle: String = "قائمة حذف آمنة"
    override val safeQueueFeatureSubtitle: String = "لا يُحذف أي ملف حتى تأكيد نظام أندرويد النهائي"
    override val openSourceFeatureTitle: String = "مجاني ومفتوح المصدر"
    override val openSourceFeatureSubtitle: String = "كود شفاف مرخص بموجب MIT"

    override val homeTaglineNoAccess: String = "اسحب بسرعة لتنظيم معرض صورك"
    override val searchAlbumsHint: String = "تصفية الألبومات والمجلدات..."
    override val clearSearch: String = "مسح البحث"
    override val partialAccessTitle: String = "الوصول المحدد للصور نشط"
    override val partialAccessSubtitle: String = "يتم عرض الصور التي اخترت مشاركتها فقط."
    override val manage: String = "إدارة"
    override val unfinishedSessions: String = "جلسات غير مكتملة"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "تمت مراجعة $rev/$tot  •  المتبقي $rem" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "محفوظة: $k  •  للحذف: $q" }
    override val resume: String = "استئناف"
    override val dismissUnfinished: String = "تجاهل الجلسة غير المكتملة"
    override val fullGalleryBadge: String = "كامل المعرض"
    override val unreviewedBadge: (Int) -> String = { n -> "$n غير مراجعة" }
    override val allPhotos: String = "كل الصور"
    override val cleanNow: String = "ابدأ التنظيف"
    override val start: String = "بدء"
    override val albumsAndFolders: String = "الألبومات والمجلدات"
    override val unreviewedFirst: String = "غير المراجعة أولاً"
    override val includeKept: String = "تضمين المحفوظة"
    override val allFolders: String = "كل المجلدات"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "كل الصور"
            AlbumCategory.CAMERA -> "الكاميرا"
            AlbumCategory.SCREENSHOTS -> "لقطات الشاشة"
            AlbumCategory.DOWNLOADS -> "التنزيلات"
            AlbumCategory.WHATSAPP -> "واتساب"
            AlbumCategory.SOCIAL -> "التواصل"
            AlbumCategory.OTHER -> "أخرى"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "لم يتم العثور على مجلد «$label»" }
    override val noMatchingAlbums: String = "لا توجد ألبومات مطابقة"
    override val tryAllFoldersHint: String = "جرّب اختيار «كل المجلدات» أو تحديث المعرض."
    override val newPhotosBadge: (Int) -> String = { n -> "$n جديدة" }
    override val photosInQueueTitle: (Int) -> String = { n -> "$n صورة في قائمة الحذف" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b جاهزة للمراجعة والحذف" }
    override val review: String = "مراجعة"
    override val resumeDialogTitle: (String) -> String = { name -> "استئناف «$name»؟" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "لديك جلسة غير مكتملة تمت فيها مراجعة $rev من $tot صورة (المتبقي $rem). هل تريد المتابعة من حيث توقفت أم البدء من جديد؟"
    }
    override val resumeSession: String = "استئناف الجلسة"
    override val startFresh: String = "البدء من جديد"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "لا توجد صور في $name." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "لا توجد صور متاحة للمراجعة في $name." }
    override val sessionHasNoRemaining: String = "لا توجد صور متبقية في هذه الجلسة."

    override val onboardingTitle: String = "نظّف معرض صورك في دقائق"
    override val onboardingSubtitle: String = "اسحب لليمين للاحتفاظ بالصور، ولليسار لإضافتها إلى قائمة الحذف. لن يُحذف شيء إلا بعد تأكيدك النهائي."
    override val bulletKeepTitle: String = "سحب لليمين = احتفاظ"
    override val bulletKeepSub: String = "تبقى الصورة بأمان في ألبومها"
    override val bulletDeleteTitle: String = "سحب لليسار = قائمة الحذف"
    override val bulletDeleteSub: String = "راجع الصور أو استعدها أو احذفها دفعة واحدة لاحقاً"
    override val bulletPrivateTitle: String = "محلي وخاص ١٠٠٪"
    override val bulletPrivateSub: String = "صورك لا تغادر جهازك أبداً"
    override val allowPhotoAccess: String = "السماح بالوصول للصور"
    override val openSystemSettings: String = "فتح إعدادات التطبيق"

    override val reviewingFallback: String = "جارٍ المراجعة"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "تمت مراجعة كل $tot صورة  •  ٠ متبقي" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "صورة $cur من $tot  •  المتبقي $rem" }
    override val endSession: String = "إنهاء الجلسة"
    override val sessionSavedTitle: String = "تم حفظ الجلسة"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "تم حفظ تقدمك ($rev من $tot صورة) ويمكنك الاستئناف في أي وقت. "
    }
    override val sessionSavedFallback: String = "تم حفظ جميع قرارات المراجعة الحالية. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b -> "لديك حالياً $n صورة ($b) في قائمة الحذف." }
    override val reviewDeletionListCount: (Int) -> String = { n -> "مراجعة قائمة الحذف ($n)" }
    override val deleteLater: String = "الحذف لاحقاً"
    override val sessionCompleteTitle: String = "اكتملت الجلسة"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "لقد راجعت جميع الصور ($tot) في «$album»." }
    override val keptSafe: String = "محفوظة"
    override val untouched: String = "بأمان"
    override val markedToDelete: String = "محددة للحذف"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "مراجعة قائمة الحذف ($n  •  $b)" }
    override val deleteLaterBack: String = "الحذف لاحقاً (العودة للألبومات)"
    override val backToAlbums: String = "العودة إلى الألبومات"
    override val undoLastDecision: String = "تراجع عن آخر قرار"
    override val keepStamp: String = "احتفاظ"
    override val keepStampSub: String = "آمنة في المعرض"
    override val deleteStamp: String = "حذف"
    override val deleteStampSub: String = "إضافة للقائمة"
    override val undo: String = "تراجع"
    override val delete: String = "حذف"
    override val keep: String = "احتفاظ"
    override val togglePhotoInfo: String = "إظهار/إخفاء معلومات الصورة"

    override val reviewDeletionTitle: String = "مراجعة قائمة الحذف"
    override val selectedTitle: (Int) -> String = { n -> "تم تحديد $n" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "$b محدد من $tot" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n صورة  •  $b للتحرير" }
    override val selectAll: String = "تحديد الكل"
    override val clear: String = "مسح"
    override val safetyBanner: String = "لم يُحذف شيء بعد. اضغط على الصورة للمعاينة، أو زر التراجع للاستعادة، أو الضغط المطول للتحديد المتعدد."
    override val restoreSelected: (Int) -> String = { n -> "استعادة ($n)" }
    override val restoreAll: String = "استعادة الكل"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "حذف ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "حذف الكل ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "حذف $n صورة نهائياً؟" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "أنت على وشك حذف $n صورة ($b) نهائياً من جهازك. سيطلب نظام أندرويد التأكيد النهائي ولا يمكن استرجاع الصور بعد الحذف."
    }
    override val deletePermanently: String = "حذف نهائي"
    override val restoreAllTitle: (Int) -> String = { n -> "استعادة جميع الصور ($n)؟" }
    override val restoreAllBody: String = "ستتم إزالة جميع الصور من قائمة الحذف وإبقائها بأمان في معرضك."
    override val keepInQueue: String = "إبقاء في القائمة"
    override val restorePhoto: String = "استعادة الصورة"
    override val storageReclaimedTitle: String = "تم تحرير المساحة!"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b -> "تم حذف $n صورة نهائياً وتحرير $b من المساحة." }
    override val emptyQueueTitle: String = "قائمة الحذف فارغة"
    override val emptyQueueBody: String = "اسحب الصور غير المرغوب فيها لليسار أثناء المراجعة لإضافتها هنا قبل الحذف النهائي."
    override val restoredSingleMsg: (String) -> String = { name -> "تمت استعادة $name" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "تمت استعادة $n صورة" }
    override val restoredAllMsg: (Int) -> String = { n -> "تمت استعادة جميع الصور ($n) بأمان" }
    override val deletionCancelledMsg: String = "تم إلغاء الحذف — لم يتم حذف أي صورة."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "تم حذف $n صورة نهائياً (تحرير $b)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "تم تنظيف $n عنصر محذوف مسبقاً" }
    override val deleteFailedMsg: (Int) -> String = { n -> "تعذر حذف بعض الصور ($n فشل)." }
    override val systemDialogErrorMsg: String = "تعذر فتح نافذة تأكيد النظام."
}
