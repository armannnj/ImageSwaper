package com.arrta.imageswaper

import com.arrta.imageswaper.data.media.AlbumCategorizer
import com.arrta.imageswaper.domain.model.AlbumCategory
import com.arrta.imageswaper.domain.model.ReviewSessionSummary
import com.arrta.imageswaper.domain.model.SessionStatus
import com.arrta.imageswaper.ui.components.FormatUtils
import com.arrta.imageswaper.ui.i18n.AppLanguage
import com.arrta.imageswaper.ui.i18n.stringsFor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ImageSwaperDomainTest {

    @Test
    fun albumCategorizer_detectsCoreAlbumsCorrectly() {
        assertEquals(
            AlbumCategory.CAMERA,
            AlbumCategorizer.categorize("Camera", "DCIM/Camera/")
        )
        assertEquals(
            AlbumCategory.CAMERA,
            AlbumCategorizer.categorize("100ANDRO", "DCIM/100ANDRO/")
        )
        assertEquals(
            AlbumCategory.SCREENSHOTS,
            AlbumCategorizer.categorize("Screenshots", "Pictures/Screenshots/")
        )
        assertEquals(
            AlbumCategory.DOWNLOADS,
            AlbumCategorizer.categorize("Download", "Download/")
        )
        assertEquals(
            AlbumCategory.WHATSAPP,
            AlbumCategorizer.categorize("WhatsApp Images", "Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Images/")
        )
        assertEquals(
            AlbumCategory.SOCIAL,
            AlbumCategorizer.categorize("Telegram", "Pictures/Telegram/")
        )
        assertEquals(
            AlbumCategory.OTHER,
            AlbumCategorizer.categorize("Receipts", "Pictures/Receipts/")
        )
    }

    @Test
    fun albumCategorizer_normalizesDisplayNames() {
        assertEquals(
            "Downloads",
            AlbumCategorizer.normalizeDisplayName("Download", AlbumCategory.DOWNLOADS)
        )
        assertEquals(
            "Camera",
            AlbumCategorizer.normalizeDisplayName("100ANDRO", AlbumCategory.CAMERA)
        )
        assertEquals(
            "WhatsApp Images",
            AlbumCategorizer.normalizeDisplayName("WhatsApp Images", AlbumCategory.WHATSAPP)
        )
    }

    @Test
    fun reviewSessionSummary_calculatesRemainingAndProgressAccurately() {
        val summary = ReviewSessionSummary(
            sessionId = 7L,
            albumId = "ALL_PHOTOS",
            albumName = "All Photos",
            totalCount = 120,
            reviewedCount = 30,
            keptCount = 18,
            queuedDeleteCount = 12,
            currentIndex = 30,
            status = SessionStatus.PAUSED,
            coverUri = null,
            updatedAt = 1000L
        )

        assertEquals(90, summary.remainingCount)
        assertEquals(0.25f, summary.progressFraction, 0.001f)
    }

    @Test
    fun formatUtils_formatsSizesAndDimensions() {
        assertEquals("512 B", FormatUtils.formatBytes(512L))
        assertEquals("240 KB", FormatUtils.formatBytes(240L * 1024L))
        assertEquals("4.5 MB", FormatUtils.formatBytes((4.5 * 1_048_576).toLong()))
        assertEquals("1.50 GB", FormatUtils.formatBytes((1.5 * 1_073_741_824).toLong()))
        assertEquals("4032×3024", FormatUtils.formatDimensions(4032, 3024))
        assertNull(FormatUtils.formatDimensions(0, 1080))
    }

    @Test
    fun appLanguages_verifyRtlFlagsAndNonBlankTranslations() {
        assertTrue(AppLanguage.PERSIAN.isRtl)
        assertTrue(AppLanguage.ARABIC.isRtl)
        assertFalse(AppLanguage.ENGLISH.isRtl)
        assertFalse(AppLanguage.SPANISH.isRtl)
        assertEquals(AppLanguage.PERSIAN, AppLanguage.fromCode("fa"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromCode("unknown"))

        AppLanguage.entries.forEach { lang ->
            val s = stringsFor(lang)
            assertEquals(lang, s.language)
            assertTrue(s.welcomeTitle.isNotBlank())
            assertTrue(s.aboutTitle.isNotBlank())
            assertTrue(s.menuLanguage.isNotBlank())
            assertTrue(s.menuAbout.isNotBlank())
            assertTrue(s.endSession.isNotBlank())
        }
    }
}
