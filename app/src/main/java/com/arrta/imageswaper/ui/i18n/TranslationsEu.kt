package com.arrta.imageswaper.ui.i18n

import com.arrta.imageswaper.domain.model.AlbumCategory

internal object SpanishStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.SPANISH
    override val appName: String = "Image Swaper"
    override val cancel: String = "Cancelar"
    override val back: String = "Atrás"
    override val continueAction: String = "Continuar"
    override val close: String = "Cerrar"
    override val refresh: String = "Actualizar galería"
    override val searchAlbums: String = "Buscar álbumes"
    override val unknownDate: String = "Fecha desconocida"
    override val photoUnit: (Int) -> String = { n -> if (n == 1) "foto" else "fotos" }

    override val welcomeTitle: String = "Elige tu idioma"
    override val welcomeSubtitle: String = "Selecciona tu idioma preferido. Puedes cambiarlo en cualquier momento desde el menú."
    override val chooseLanguageTitle: String = "Idioma"
    override val rtlLabel: String = "RTL"
    override val ltrLabel: String = "LTR"
    override val moreOptions: String = "Más opciones"
    override val menuLanguage: String = "Idioma"
    override val menuAbout: String = "Acerca de"

    override val aboutTitle: String = "Acerca de Image Swaper"
    override val aboutTagline: String = "Limpiador de galería rápido y privado por gestos"
    override val aboutDescription: String = "Image Swaper te ayuda a limpiar miles de fotos sin esfuerzo mediante gestos suaves. Desliza a la derecha para conservar, a la izquierda para poner en cola y revisa antes de eliminar definitivamente."
    override val versionLabel: String = "Versión"
    override val developerLabel: String = "Desarrollador"
    override val licenseLabel: String = "Licencia"
    override val licenseValue: String = "Código abierto MIT"
    override val sourceCodeTitle: String = "Repositorio en GitHub"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "Actualizaciones y versiones"
    override val releasesSubtitle: String = "Descarga el último APK firmado en GitHub"
    override val privacyFeatureTitle: String = "100% Local y Privado"
    override val privacyFeatureSubtitle: String = "Sin rastreo — tus fotos nunca salen de tu dispositivo"
    override val safeQueueFeatureTitle: String = "Cola de eliminación segura"
    override val safeQueueFeatureSubtitle: String = "Nada se borra hasta la confirmación final de Android"
    override val openSourceFeatureTitle: String = "Libre y Open Source"
    override val openSourceFeatureSubtitle: String = "Código transparente bajo licencia MIT"

    override val homeTaglineNoAccess: String = "Desliza rápido para organizar tu galería"
    override val searchAlbumsHint: String = "Filtrar álbumes o carpetas..."
    override val clearSearch: String = "Borrar búsqueda"
    override val partialAccessTitle: String = "Acceso a fotos seleccionadas activo"
    override val partialAccessSubtitle: String = "Mostrando solo las fotos compartidas con Image Swaper."
    override val manage: String = "Gestionar"
    override val unfinishedSessions: String = "Sesiones sin terminar"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "$rev/$tot revisadas  •  $rem restantes" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "Guardadas $k  •  En cola $q" }
    override val resume: String = "Reanudar"
    override val dismissUnfinished: String = "Descartar sesión"
    override val fullGalleryBadge: String = "TODA LA GALERÍA"
    override val unreviewedBadge: (Int) -> String = { n -> "$n sin revisar" }
    override val allPhotos: String = "Todas las fotos"
    override val cleanNow: String = "Limpiar ahora"
    override val start: String = "Empezar"
    override val albumsAndFolders: String = "Álbumes y carpetas"
    override val unreviewedFirst: String = "Sin revisar primero"
    override val includeKept: String = "Incluir guardadas"
    override val allFolders: String = "Todas"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "Todas las fotos"
            AlbumCategory.CAMERA -> "Cámara"
            AlbumCategory.SCREENSHOTS -> "Capturas"
            AlbumCategory.DOWNLOADS -> "Descargas"
            AlbumCategory.WHATSAPP -> "WhatsApp"
            AlbumCategory.SOCIAL -> "Social"
            AlbumCategory.OTHER -> "Otros"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "No se encontró la carpeta $label" }
    override val noMatchingAlbums: String = "No se encontraron álbumes"
    override val tryAllFoldersHint: String = "Prueba seleccionar Todas o actualizar tu galería."
    override val newPhotosBadge: (Int) -> String = { n -> "$n nuevas" }
    override val photosInQueueTitle: (Int) -> String = { n -> "$n ${if (n == 1) "foto" else "fotos"} en cola de eliminación" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b listos para revisar y borrar" }
    override val review: String = "Revisar"
    override val resumeDialogTitle: (String) -> String = { name -> "¿Reanudar $name?" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "Tienes una sesión sin terminar con $rev de $tot fotos revisadas ($rem restantes). ¿Deseas continuar o empezar de nuevo?"
    }
    override val resumeSession: String = "Reanudar sesión"
    override val startFresh: String = "Empezar de nuevo"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "No hay fotos en $name." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "No hay fotos disponibles para revisar en $name." }
    override val sessionHasNoRemaining: String = "Esa sesión no tiene fotos pendientes."

    override val onboardingTitle: String = "Limpia tu galería en minutos"
    override val onboardingSubtitle: String = "Desliza a la derecha para conservar, a la izquierda para poner en cola. Nada se elimina sin tu confirmación final."
    override val bulletKeepTitle: String = "Derecha = Conservar"
    override val bulletKeepSub: String = "La foto permanece intacta en su álbum"
    override val bulletDeleteTitle: String = "Izquierda = Cola de borrado"
    override val bulletDeleteSub: String = "Revisa, restaura o elimina en lote cuando quieras"
    override val bulletPrivateTitle: String = "100% Local y Privado"
    override val bulletPrivateSub: String = "Tus fotos nunca salen de tu teléfono"
    override val allowPhotoAccess: String = "Permitir acceso a fotos"
    override val openSystemSettings: String = "Abrir ajustes del sistema"

    override val reviewingFallback: String = "Revisando"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "$tot revisadas  •  0 restantes" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "Foto $cur de $tot  •  $rem restantes" }
    override val endSession: String = "Finalizar"
    override val sessionSavedTitle: String = "Sesión guardada"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "Tu progreso ($rev de $tot revisadas) se guardó para reanudarlo cuando quieras. "
    }
    override val sessionSavedFallback: String = "Todas tus decisiones han sido guardadas. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b -> "Tienes $n ${if (n == 1) "foto" else "fotos"} ($b) en la cola de eliminación." }
    override val reviewDeletionListCount: (Int) -> String = { n -> "Revisar lista ($n)" }
    override val deleteLater: String = "Borrar luego"
    override val sessionCompleteTitle: String = "Sesión completada"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "Revisaste todas las $tot fotos de $album." }
    override val keptSafe: String = "Conservadas"
    override val untouched: String = "A salvo"
    override val markedToDelete: String = "En cola"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Revisar lista ($n  •  $b)" }
    override val deleteLaterBack: String = "Borrar luego (Volver)"
    override val backToAlbums: String = "Volver a álbumes"
    override val undoLastDecision: String = "Deshacer última decisión"
    override val keepStamp: String = "GUARDAR"
    override val keepStampSub: String = "A salvo"
    override val deleteStamp: String = "BORRAR"
    override val deleteStampSub: String = "A la cola"
    override val undo: String = "Deshacer"
    override val delete: String = "Borrar"
    override val keep: String = "Guardar"
    override val togglePhotoInfo: String = "Mostrar/ocultar info"

    override val reviewDeletionTitle: String = "Lista de eliminación"
    override val selectedTitle: (Int) -> String = { n -> "$n seleccionadas" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "$b seleccionados de $tot" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n ${if (n == 1) "foto" else "fotos"}  •  $b por liberar" }
    override val selectAll: String = "Todo"
    override val clear: String = "Limpiar"
    override val safetyBanner: String = "Aún no se ha borrado nada. Toca una foto para inspeccionar, pulsa deshacer para restaurar o mantén presionado para selección múltiple."
    override val restoreSelected: (Int) -> String = { n -> "Restaurar ($n)" }
    override val restoreAll: String = "Restaurar todo"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Borrar ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Borrar todo ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "¿Eliminar $n ${if (n == 1) "foto" else "fotos"} permanentemente?" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "Vas a eliminar permanentemente $n ${if (n == 1) "foto" else "fotos"} ($b) de tu dispositivo. Android pedirá la confirmación final."
    }
    override val deletePermanently: String = "Eliminar definitivamente"
    override val restoreAllTitle: (Int) -> String = { n -> "¿Restaurar las $n fotos?" }
    override val restoreAllBody: String = "Todas las fotos marcadas saldrán de la cola y permanecerán a salvo en tu galería."
    override val keepInQueue: String = "Dejar en cola"
    override val restorePhoto: String = "Restaurar foto"
    override val storageReclaimedTitle: String = "¡Espacio liberado!"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b -> "Se eliminaron $n ${if (n == 1) "foto" else "fotos"} y se liberaron $b." }
    override val emptyQueueTitle: String = "Cola de eliminación vacía"
    override val emptyQueueBody: String = "Desliza a la izquierda las fotos no deseadas para revisarlas aquí antes de borrarlas."
    override val restoredSingleMsg: (String) -> String = { name -> "$name restaurada" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "$n fotos restauradas" }
    override val restoredAllMsg: (Int) -> String = { n -> "Se restauraron las $n fotos" }
    override val deletionCancelledMsg: String = "Eliminación cancelada — no se borró ninguna foto."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "Se eliminaron $n fotos ($b liberados)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "Se limpiaron $n elementos ya eliminados" }
    override val deleteFailedMsg: (Int) -> String = { n -> "No se pudieron eliminar algunas fotos ($n errores)." }
    override val systemDialogErrorMsg: String = "No se pudo abrir el diálogo de confirmación del sistema."
}

internal object FrenchStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.FRENCH
    override val appName: String = "Image Swaper"
    override val cancel: String = "Annuler"
    override val back: String = "Retour"
    override val continueAction: String = "Continuer"
    override val close: String = "Fermer"
    override val refresh: String = "Actualiser la galerie"
    override val searchAlbums: String = "Rechercher des albums"
    override val unknownDate: String = "Date inconnue"
    override val photoUnit: (Int) -> String = { n -> if (n == 1) "photo" else "photos" }

    override val welcomeTitle: String = "Choisissez votre langue"
    override val welcomeSubtitle: String = "Sélectionnez votre langue préférée. Vous pourrez la modifier à tout moment dans le menu."
    override val chooseLanguageTitle: String = "Langue"
    override val rtlLabel: String = "RTL"
    override val ltrLabel: String = "LTR"
    override val moreOptions: String = "Plus d'options"
    override val menuLanguage: String = "Langue"
    override val menuAbout: String = "À propos"

    override val aboutTitle: String = "À propos d'Image Swaper"
    override val aboutTagline: String = "Nettoyeur de galerie rapide et privé par glissement"
    override val aboutDescription: String = "Image Swaper vous aide à trier des milliers de photos d'un simple geste. Glissez à droite pour garder, à gauche pour placer dans la file de suppression et vérifiez tout avant l'effacement définitif."
    override val versionLabel: String = "Version"
    override val developerLabel: String = "Développeur"
    override val licenseLabel: String = "Licence"
    override val licenseValue: String = "Open Source MIT"
    override val sourceCodeTitle: String = "Dépôt GitHub"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "Mises à jour et versions"
    override val releasesSubtitle: String = "Télécharger le dernier APK signé sur GitHub"
    override val privacyFeatureTitle: String = "100 % Local et Privé"
    override val privacyFeatureSubtitle: String = "Aucun suivi — vos photos restent sur votre appareil"
    override val safeQueueFeatureTitle: String = "File de suppression sûre"
    override val safeQueueFeatureSubtitle: String = "Rien n'est supprimé sans la confirmation finale d'Android"
    override val openSourceFeatureTitle: String = "Gratuit et Open Source"
    override val openSourceFeatureSubtitle: String = "Code transparent sous licence MIT"

    override val homeTaglineNoAccess: String = "Glissez rapidement pour alléger votre galerie"
    override val searchAlbumsHint: String = "Filtrer les albums ou dossiers..."
    override val clearSearch: String = "Effacer"
    override val partialAccessTitle: String = "Accès aux photos sélectionnées actif"
    override val partialAccessSubtitle: String = "Affichage uniquement des photos partagées avec Image Swaper."
    override val manage: String = "Gérer"
    override val unfinishedSessions: String = "Sessions en cours"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "$rev/$tot vérifiées  •  $rem restantes" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "Gardées $k  •  File $q" }
    override val resume: String = "Reprendre"
    override val dismissUnfinished: String = "Ignorer la session"
    override val fullGalleryBadge: String = "TOUTE LA GALERIE"
    override val unreviewedBadge: (Int) -> String = { n -> "$n à trier" }
    override val allPhotos: String = "Toutes les photos"
    override val cleanNow: String = "Nettoyer"
    override val start: String = "Démarrer"
    override val albumsAndFolders: String = "Albums et dossiers"
    override val unreviewedFirst: String = "Non triées d'abord"
    override val includeKept: String = "Inclure gardées"
    override val allFolders: String = "Tous"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "Toutes les photos"
            AlbumCategory.CAMERA -> "Appareil photo"
            AlbumCategory.SCREENSHOTS -> "Captures"
            AlbumCategory.DOWNLOADS -> "Téléchargements"
            AlbumCategory.WHATSAPP -> "WhatsApp"
            AlbumCategory.SOCIAL -> "Réseaux"
            AlbumCategory.OTHER -> "Autres"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "Aucun dossier $label trouvé" }
    override val noMatchingAlbums: String = "Aucun album correspondant"
    override val tryAllFoldersHint: String = "Essayez de sélectionner Tous ou d'actualiser la galerie."
    override val newPhotosBadge: (Int) -> String = { n -> "$n nouvelles" }
    override val photosInQueueTitle: (Int) -> String = { n -> "$n ${if (n == 1) "photo" else "photos"} en attente de suppression" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b prêts à être vérifiés et supprimés" }
    override val review: String = "Vérifier"
    override val resumeDialogTitle: (String) -> String = { name -> "Reprendre $name ?" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "Vous avez une session inachevée ($rev sur $tot vérifiées, $rem restantes). Voulez-vous la reprendre ou recommencer ?"
    }
    override val resumeSession: String = "Reprendre"
    override val startFresh: String = "Recommencer"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "Aucune photo dans $name." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "Aucune photo disponible à trier dans $name." }
    override val sessionHasNoRemaining: String = "Plus aucune photo restante dans cette session."

    override val onboardingTitle: String = "Nettoyez votre galerie en quelques minutes"
    override val onboardingSubtitle: String = "Glissez à droite pour garder, à gauche pour mettre dans la file. Rien n'est supprimé sans confirmation finale."
    override val bulletKeepTitle: String = "Droite = Garder"
    override val bulletKeepSub: String = "La photo reste intacte dans son album"
    override val bulletDeleteTitle: String = "Gauche = File de suppression"
    override val bulletDeleteSub: String = "Vérifiez, restaurez ou supprimez en lot quand vous voulez"
    override val bulletPrivateTitle: String = "100 % Local et Privé"
    override val bulletPrivateSub: String = "Vos photos ne quittent jamais l'appareil"
    override val allowPhotoAccess: String = "Autoriser l'accès aux photos"
    override val openSystemSettings: String = "Ouvrir les paramètres"

    override val reviewingFallback: String = "Tri en cours"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "$tot vérifiées  •  0 restante" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "Photo $cur sur $tot  •  $rem restantes" }
    override val endSession: String = "Terminer"
    override val sessionSavedTitle: String = "Session enregistrée"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "Votre progression ($rev sur $tot vérifiées) est sauvegardée. "
    }
    override val sessionSavedFallback: String = "Toutes vos décisions ont été enregistrées. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b -> "Vous avez $n ${if (n == 1) "photo" else "photos"} ($b) dans la file de suppression." }
    override val reviewDeletionListCount: (Int) -> String = { n -> "Vérifier la liste ($n)" }
    override val deleteLater: String = "Supprimer plus tard"
    override val sessionCompleteTitle: String = "Session terminée"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "Vous avez vérifié les $tot photos de $album." }
    override val keptSafe: String = "Gardées"
    override val untouched: String = "En sécurité"
    override val markedToDelete: String = "À supprimer"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Vérifier la liste ($n  •  $b)" }
    override val deleteLaterBack: String = "Plus tard (Retour)"
    override val backToAlbums: String = "Retour aux albums"
    override val undoLastDecision: String = "Annuler la dernière action"
    override val keepStamp: String = "GARDER"
    override val keepStampSub: String = "En sécurité"
    override val deleteStamp: String = "SUPPRIMER"
    override val deleteStampSub: String = "Dans la file"
    override val undo: String = "Annuler"
    override val delete: String = "Supprimer"
    override val keep: String = "Garder"
    override val togglePhotoInfo: String = "Afficher/masquer les infos"

    override val reviewDeletionTitle: String = "File de suppression"
    override val selectedTitle: (Int) -> String = { n -> "$n sélectionnées" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "$b sélectionnés sur $tot" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n ${if (n == 1) "photo" else "photos"}  •  $b à libérer" }
    override val selectAll: String = "Tout"
    override val clear: String = "Effacer"
    override val safetyBanner: String = "Rien n'est encore supprimé. Touchez une photo pour l'inspecter, restaurez-la d'un geste ou appuyez longuement pour la sélection multiple."
    override val restoreSelected: (Int) -> String = { n -> "Restaurer ($n)" }
    override val restoreAll: String = "Tout restaurer"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Supprimer ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Tout supprimer ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "Supprimer définitivement $n ${if (n == 1) "photo" else "photos"} ?" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "Vous allez supprimer définitivement $n ${if (n == 1) "photo" else "photos"} ($b) de votre appareil. Android demandera la confirmation finale."
    }
    override val deletePermanently: String = "Supprimer définitivement"
    override val restoreAllTitle: (Int) -> String = { n -> "Restaurer les $n photos ?" }
    override val restoreAllBody: String = "Toutes les photos marquées quitteront la file et resteront en sécurité dans votre galerie."
    override val keepInQueue: String = "Laisser dans la file"
    override val restorePhoto: String = "Restaurer"
    override val storageReclaimedTitle: String = "Espace libéré !"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b -> "$n ${if (n == 1) "photo supprimée" else "photos supprimées"} et $b libérés." }
    override val emptyQueueTitle: String = "File de suppression vide"
    override val emptyQueueBody: String = "Glissez les photos indésirables vers la gauche pendant le tri pour les vérifier ici."
    override val restoredSingleMsg: (String) -> String = { name -> "$name restaurée" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "$n photos restaurées" }
    override val restoredAllMsg: (Int) -> String = { n -> "Les $n photos ont été restaurées" }
    override val deletionCancelledMsg: String = "Suppression annulée — aucune photo effacée."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "$n photos supprimées ($b libérés)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "$n éléments déjà absents retirés" }
    override val deleteFailedMsg: (Int) -> String = { n -> "Échec de suppression ($n erreurs)." }
    override val systemDialogErrorMsg: String = "Impossible d'ouvrir la confirmation système."
}

internal object GermanStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.GERMAN
    override val appName: String = "Image Swaper"
    override val cancel: String = "Abbrechen"
    override val back: String = "Zurück"
    override val continueAction: String = "Weiter"
    override val close: String = "Schließen"
    override val refresh: String = "Galerie aktualisieren"
    override val searchAlbums: String = "Alben durchsuchen"
    override val unknownDate: String = "Unbekanntes Datum"
    override val photoUnit: (Int) -> String = { n -> if (n == 1) "Foto" else "Fotos" }

    override val welcomeTitle: String = "Sprache auswählen"
    override val welcomeSubtitle: String = "Wähle deine bevorzugte Sprache. Du kannst sie jederzeit im Menü ändern."
    override val chooseLanguageTitle: String = "Sprache"
    override val rtlLabel: String = "RTL"
    override val ltrLabel: String = "LTR"
    override val moreOptions: String = "Mehr Optionen"
    override val menuLanguage: String = "Sprache"
    override val menuAbout: String = "Über"

    override val aboutTitle: String = "Über Image Swaper"
    override val aboutTagline: String = "Schneller, privater Fotogalerie-Reiniger per Wischgeste"
    override val aboutDescription: String = "Mit Image Swaper sortierst du tausende Fotos mühelos per Wischgeste. Rechts wischen zum Behalten, links wischen für die Löschliste — endgültiges Löschen erst nach deiner Bestätigung."
    override val versionLabel: String = "Version"
    override val developerLabel: String = "Entwickler"
    override val licenseLabel: String = "Lizenz"
    override val licenseValue: String = "MIT Open Source"
    override val sourceCodeTitle: String = "GitHub-Repository"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "Updates & Releases"
    override val releasesSubtitle: String = "Neueste signierte APK auf GitHub laden"
    override val privacyFeatureTitle: String = "100 % Lokal & Privat"
    override val privacyFeatureSubtitle: String = "Kein Tracking — deine Fotos verlassen nie das Gerät"
    override val safeQueueFeatureTitle: String = "Sichere Löschliste"
    override val safeQueueFeatureSubtitle: String = "Nichts wird ohne Android-Systembestätigung gelöscht"
    override val openSourceFeatureTitle: String = "Kostenlos & Open Source"
    override val openSourceFeatureSubtitle: String = "Transparenter Code unter MIT-Lizenz"

    override val homeTaglineNoAccess: String = "Wische schnell zum Aufräumen deiner Galerie"
    override val searchAlbumsHint: String = "Alben oder Ordner filtern..."
    override val clearSearch: String = "Suche löschen"
    override val partialAccessTitle: String = "Ausgewählter Fotozugriff aktiv"
    override val partialAccessSubtitle: String = "Es werden nur freigegebene Fotos angezeigt."
    override val manage: String = "Verwalten"
    override val unfinishedSessions: String = "Offene Sitzungen"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "$rev/$tot geprüft  •  $rem übrig" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "Behalten $k  •  Liste $q" }
    override val resume: String = "Fortsetzen"
    override val dismissUnfinished: String = "Sitzung verwerfen"
    override val fullGalleryBadge: String = "GESAMTE GALERIE"
    override val unreviewedBadge: (Int) -> String = { n -> "$n ungeprüft" }
    override val allPhotos: String = "Alle Fotos"
    override val cleanNow: String = "Aufräumen"
    override val start: String = "Start"
    override val albumsAndFolders: String = "Alben & Ordner"
    override val unreviewedFirst: String = "Ungeprüfte zuerst"
    override val includeKept: String = "Behaltene einschließen"
    override val allFolders: String = "Alle Ordner"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "Alle Fotos"
            AlbumCategory.CAMERA -> "Kamera"
            AlbumCategory.SCREENSHOTS -> "Screenshots"
            AlbumCategory.DOWNLOADS -> "Downloads"
            AlbumCategory.WHATSAPP -> "WhatsApp"
            AlbumCategory.SOCIAL -> "Social"
            AlbumCategory.OTHER -> "Sonstige"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "Kein Ordner für $label gefunden" }
    override val noMatchingAlbums: String = "Keine passenden Alben gefunden"
    override val tryAllFoldersHint: String = "Wähle Alle Ordner oder aktualisiere deine Galerie."
    override val newPhotosBadge: (Int) -> String = { n -> "$n neu" }
    override val photosInQueueTitle: (Int) -> String = { n -> "$n ${if (n == 1) "Foto" else "Fotos"} in der Löschliste" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b bereit zum Prüfen & Löschen" }
    override val review: String = "Prüfen"
    override val resumeDialogTitle: (String) -> String = { name -> "$name fortsetzen?" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "Du hast eine offene Sitzung mit $rev von $tot geprüften Fotos ($rem übrig). Möchtest du fortsetzen oder neu starten?"
    }
    override val resumeSession: String = "Fortsetzen"
    override val startFresh: String = "Neu starten"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "Keine Fotos in $name." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "Keine Fotos zum Prüfen in $name." }
    override val sessionHasNoRemaining: String = "Diese Sitzung hat keine offenen Fotos mehr."

    override val onboardingTitle: String = "Räume deine Galerie in Minuten auf"
    override val onboardingSubtitle: String = "Rechts wischen zum Behalten, links wischen für die Löschliste. Nichts wird ohne Bestätigung gelöscht."
    override val bulletKeepTitle: String = "Rechts = Behalten"
    override val bulletKeepSub: String = "Foto bleibt unverändert im Album"
    override val bulletDeleteTitle: String = "Links = Löschliste"
    override val bulletDeleteSub: String = "Jederzeit prüfen, wiederherstellen oder gesammelt löschen"
    override val bulletPrivateTitle: String = "100 % Lokal & Privat"
    override val bulletPrivateSub: String = "Fotos verlassen niemals dein Gerät"
    override val allowPhotoAccess: String = "Fotozugriff erlauben"
    override val openSystemSettings: String = "App-Einstellungen öffnen"

    override val reviewingFallback: String = "Prüfen"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "Alle $tot geprüft  •  0 übrig" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "Foto $cur von $tot  •  $rem übrig" }
    override val endSession: String = "Beenden"
    override val sessionSavedTitle: String = "Sitzung gespeichert"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "Dein Fortschritt ($rev von $tot geprüft) wurde gespeichert. "
    }
    override val sessionSavedFallback: String = "Alle aktuellen Entscheidungen wurden gespeichert. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b -> "Es befinden sich $n ${if (n == 1) "Foto" else "Fotos"} ($b) in der Löschliste." }
    override val reviewDeletionListCount: (Int) -> String = { n -> "Löschliste prüfen ($n)" }
    override val deleteLater: String = "Später löschen"
    override val sessionCompleteTitle: String = "Sitzung abgeschlossen"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "Du hast alle $tot Fotos in $album geprüft." }
    override val keptSafe: String = "Behalten"
    override val untouched: String = "Sicher"
    override val markedToDelete: String = "Zum Löschen"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Löschliste prüfen ($n  •  $b)" }
    override val deleteLaterBack: String = "Später löschen (Zurück)"
    override val backToAlbums: String = "Zurück zu Alben"
    override val undoLastDecision: String = "Letzte Aktion rückgängig"
    override val keepStamp: String = "BEHALTEN"
    override val keepStampSub: String = "Sicher"
    override val deleteStamp: String = "LÖSCHEN"
    override val deleteStampSub: String = "Auf Liste"
    override val undo: String = "Zurück"
    override val delete: String = "Löschen"
    override val keep: String = "Behalten"
    override val togglePhotoInfo: String = "Fotoinfos umschalten"

    override val reviewDeletionTitle: String = "Löschliste prüfen"
    override val selectedTitle: (Int) -> String = { n -> "$n ausgewählt" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "$b von $tot ausgewählt" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n ${if (n == 1) "Foto" else "Fotos"}  •  $b frei" }
    override val selectAll: String = "Alle"
    override val clear: String = "Aufheben"
    override val safetyBanner: String = "Noch wurde nichts gelöscht. Tippe zum Vergrößern, stelle Fotos per Rückgängig wieder her oder halte für Mehrfachauswahl gedrückt."
    override val restoreSelected: (Int) -> String = { n -> "Wiederherst. ($n)" }
    override val restoreAll: String = "Alle retten"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Löschen ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Alle löschen ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "$n ${if (n == 1) "Foto" else "Fotos"} endgültig löschen?" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "$n ${if (n == 1) "Foto" else "Fotos"} ($b) werden dauerhaft gelöscht. Android fragt anschließend nach der finalen Bestätigung."
    }
    override val deletePermanently: String = "Endgültig löschen"
    override val restoreAllTitle: (Int) -> String = { n -> "Alle $n Fotos wiederherstellen?" }
    override val restoreAllBody: String = "Alle markierten Fotos werden aus der Löschliste entfernt und bleiben sicher in deiner Galerie."
    override val keepInQueue: String = "In Liste lassen"
    override val restorePhoto: String = "Wiederherstellen"
    override val storageReclaimedTitle: String = "Speicher freigegeben!"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b -> "$n ${if (n == 1) "Foto" else "Fotos"} dauerhaft gelöscht und $b freigegeben." }
    override val emptyQueueTitle: String = "Löschliste ist leer"
    override val emptyQueueBody: String = "Wische unerwünschte Fotos beim Sortieren nach links, um sie hier zu sammeln."
    override val restoredSingleMsg: (String) -> String = { name -> "$name wiederhergestellt" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "$n Fotos wiederhergestellt" }
    override val restoredAllMsg: (Int) -> String = { n -> "Alle $n Fotos wiederhergestellt" }
    override val deletionCancelledMsg: String = "Löschen abgebrochen — nichts wurde entfernt."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "$n Fotos gelöscht ($b freigegeben)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "$n bereits entfernte Einträge bereinigt" }
    override val deleteFailedMsg: (Int) -> String = { n -> "Löschen fehlgeschlagen ($n Fehler)." }
    override val systemDialogErrorMsg: String = "Systembestätigung konnte nicht geöffnet werden."
}

internal object TurkishStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.TURKISH
    override val appName: String = "Image Swaper"
    override val cancel: String = "İptal"
    override val back: String = "Geri"
    override val continueAction: String = "Devam Et"
    override val close: String = "Kapat"
    override val refresh: String = "Galeriyi yenile"
    override val searchAlbums: String = "Albüm ara"
    override val unknownDate: String = "Bilinmeyen tarih"
    override val photoUnit: (Int) -> String = { "fotoğraf" }

    override val welcomeTitle: String = "Dilinizi Seçin"
    override val welcomeSubtitle: String = "Tercih ettiğiniz dili seçin. İstediğiniz zaman üst menüden değiştirebilirsiniz."
    override val chooseLanguageTitle: String = "Dil"
    override val rtlLabel: String = "Sağdan Sola"
    override val ltrLabel: String = "Soldan Sağa"
    override val moreOptions: String = "Diğer seçenekler"
    override val menuLanguage: String = "Dil"
    override val menuAbout: String = "Hakkında"

    override val aboutTitle: String = "Image Swaper Hakkında"
    override val aboutTagline: String = "Kaydırma hareketleriyle hızlı ve gizli galeri temizleyici"
    override val aboutDescription: String = "Image Swaper binlerce fotoğrafı akıcı kaydırma hareketleriyle zahmetsizce temizlemenizi sağlar. Saklamak için sağa, silme kuyruğuna eklemek için sola kaydırın ve kalıcı silmeden önce inceleyin."
    override val versionLabel: String = "Sürüm"
    override val developerLabel: String = "Geliştirici"
    override val licenseLabel: String = "Lisans"
    override val licenseValue: String = "MIT Açık Kaynak"
    override val sourceCodeTitle: String = "GitHub Deposu"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "Güncellemeler ve Sürümler"
    override val releasesSubtitle: String = "En son imzalı APK'yı GitHub'dan indirin"
    override val privacyFeatureTitle: String = "%100 Yerel ve Gizli"
    override val privacyFeatureSubtitle: String = "İzleme yok — fotoğraflarınız cihazdan asla çıkmaz"
    override val safeQueueFeatureTitle: String = "Güvenli Silme Kuyruğu"
    override val safeQueueFeatureSubtitle: String = "Android son onayını vermeden hiçbir şey silinmez"
    override val openSourceFeatureTitle: String = "Ücretsiz ve Açık Kaynak"
    override val openSourceFeatureSubtitle: String = "MIT lisanslı şeffaf kaynak kodu"

    override val homeTaglineNoAccess: String = "Galerinizi hızla kaydırarak temizleyin"
    override val searchAlbumsHint: String = "Albüm veya klasör ara..."
    override val clearSearch: String = "Aramayı temizle"
    override val partialAccessTitle: String = "Seçili Fotoğraf Erişimi Aktif"
    override val partialAccessSubtitle: String = "Yalnızca paylaştığınız fotoğraflar gösteriliyor."
    override val manage: String = "Yönet"
    override val unfinishedSessions: String = "Yarım Kalan Oturumlar"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "$rev/$tot incelendi  •  $rem kaldı" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "Saklanan $k  •  Kuyruk $q" }
    override val resume: String = "Devam"
    override val dismissUnfinished: String = "Oturumu kapat"
    override val fullGalleryBadge: String = "TÜM GALERİ"
    override val unreviewedBadge: (Int) -> String = { n -> "$n incelenmedi" }
    override val allPhotos: String = "Tüm Fotoğraflar"
    override val cleanNow: String = "Temizle"
    override val start: String = "Başlat"
    override val albumsAndFolders: String = "Albümler ve Klasörler"
    override val unreviewedFirst: String = "Önce incelenmeyenler"
    override val includeKept: String = "Saklananları dahil et"
    override val allFolders: String = "Tümü"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "Tüm Fotoğraflar"
            AlbumCategory.CAMERA -> "Kamera"
            AlbumCategory.SCREENSHOTS -> "Ekran Görüntüleri"
            AlbumCategory.DOWNLOADS -> "İndirilenler"
            AlbumCategory.WHATSAPP -> "WhatsApp"
            AlbumCategory.SOCIAL -> "Sosyal"
            AlbumCategory.OTHER -> "Diğer"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "Cihazda $label klasörü bulunamadı" }
    override val noMatchingAlbums: String = "Eşleşen albüm bulunamadı"
    override val tryAllFoldersHint: String = "Tümü seçeneğini seçin veya galeriyi yenileyin."
    override val newPhotosBadge: (Int) -> String = { n -> "$n yeni" }
    override val photosInQueueTitle: (Int) -> String = { n -> "Silme kuyruğunda $n fotoğraf" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b incelemeye ve silmeye hazır" }
    override val review: String = "İncele"
    override val resumeDialogTitle: (String) -> String = { name -> "$name oturumuna devam edilsin mi?" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "$tot fotoğraftan $rev tanesi incelenmiş ($rem kalan) yarım bir oturumunuz var. Kaldığınız yerden devam etmek ister misiniz?"
    }
    override val resumeSession: String = "Devam Et"
    override val startFresh: String = "Baştan Başla"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "$name içinde fotoğraf bulunamadı." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "$name içinde incelenecek fotoğraf yok." }
    override val sessionHasNoRemaining: String = "Bu oturumda kalan fotoğraf yok."

    override val onboardingTitle: String = "Galerinizi dakikalar içinde temizleyin"
    override val onboardingSubtitle: String = "Saklamak için sağa, kuyruğa eklemek için sola kaydırın. Kesin onayınız olmadan hiçbir fotoğraf silinmez."
    override val bulletKeepTitle: String = "Sağa Kaydır = Sakla"
    override val bulletKeepSub: String = "Fotoğraf albümünde güvende kalır"
    override val bulletDeleteTitle: String = "Sola Kaydır = Silme Kuyruğu"
    override val bulletDeleteSub: String = "İstediğinizde inceleyin, geri alın veya topluca silin"
    override val bulletPrivateTitle: String = "%100 Yerel ve Gizli"
    override val bulletPrivateSub: String = "Fotoğraflar cihazınızdan asla çıkmaz"
    override val allowPhotoAccess: String = "Fotoğraf Erişimine İzin Ver"
    override val openSystemSettings: String = "Uygulama Ayarlarını Aç"

    override val reviewingFallback: String = "İnceleniyor"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "Tümü ($tot) incelendi  •  0 kaldı" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "Fotoğraf $cur / $tot  •  $rem kaldı" }
    override val endSession: String = "Oturumu Bitir"
    override val sessionSavedTitle: String = "Oturum Kaydedildi"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "İlerlemeniz ($rev/$tot incelendi) kaydedildi; istediğiniz zaman devam edebilirsiniz. "
    }
    override val sessionSavedFallback: String = "Tüm mevcut kararlarınız kaydedildi. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b -> "Silme kuyruğunda $n fotoğraf ($b) bulunuyor." }
    override val reviewDeletionListCount: (Int) -> String = { n -> "Silme Listesini İncele ($n)" }
    override val deleteLater: String = "Sonra Sil"
    override val sessionCompleteTitle: String = "Oturum Tamamlandı"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "$album içindeki $tot fotoğrafın tamamı incelendi." }
    override val keptSafe: String = "Saklandı"
    override val untouched: String = "Güvende"
    override val markedToDelete: String = "Silinecek"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Listeyi İncele ($n  •  $b)" }
    override val deleteLaterBack: String = "Sonra Sil (Albümlere Dön)"
    override val backToAlbums: String = "Albümlere Dön"
    override val undoLastDecision: String = "Son Kararı Geri Al"
    override val keepStamp: String = "SAKLA"
    override val keepStampSub: String = "Güvende"
    override val deleteStamp: String = "SİL"
    override val deleteStampSub: String = "Kuyruğa ekle"
    override val undo: String = "Geri Al"
    override val delete: String = "Sil"
    override val keep: String = "Sakla"
    override val togglePhotoInfo: String = "Fotoğraf bilgisini aç/kapat"

    override val reviewDeletionTitle: String = "Silme Listesi"
    override val selectedTitle: (Int) -> String = { n -> "$n Seçildi" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "$tot içinden $b seçildi" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n fotoğraf  •  $b açılacak" }
    override val selectAll: String = "Tümünü Seç"
    override val clear: String = "Temizle"
    override val safetyBanner: String = "Henüz hiçbir şey silinmedi. Büyütmek için dokunun, geri almak için geri al butonunu kullanın veya çoklu seçim için basılı tutun."
    override val restoreSelected: (Int) -> String = { n -> "Geri Al ($n)" }
    override val restoreAll: String = "Tümünü Geri Al"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Sil ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Tümünü Sil ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "$n fotoğraf kalıcı olarak silinsin mi?" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "Cihazınızdan $n fotoğraf ($b) kalıcı olarak silinecek. Android son onayı isteyecektir."
    }
    override val deletePermanently: String = "Kalıcı Olarak Sil"
    override val restoreAllTitle: (Int) -> String = { n -> "Tüm $n fotoğraf geri alınsın mı?" }
    override val restoreAllBody: String = "İşaretlenen tüm fotoğraflar silme kuyruğundan çıkarılıp galeride saklanacaktır."
    override val keepInQueue: String = "Kuyrukta Tut"
    override val restorePhoto: String = "Geri Al"
    override val storageReclaimedTitle: String = "Alan Açıldı!"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b -> "$n fotoğraf kalıcı olarak silindi ve $b alan açıldı." }
    override val emptyQueueTitle: String = "Silme Kuyruğu Boş"
    override val emptyQueueBody: String = "Son inceleme için istemediğiniz fotoğrafları sola kaydırın."
    override val restoredSingleMsg: (String) -> String = { name -> "$name geri alındı" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "$n fotoğraf geri alındı" }
    override val restoredAllMsg: (Int) -> String = { n -> "Tüm $n fotoğraf güvenle geri alındı" }
    override val deletionCancelledMsg: String = "Silme iptal edildi — hiçbir fotoğraf silinmedi."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "$n fotoğraf kalıcı olarak silindi ($b açıldı)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "Önceden silinmiş $n öğe temizlendi" }
    override val deleteFailedMsg: (Int) -> String = { n -> "Bazı fotoğraflar silinemedi ($n hata)." }
    override val systemDialogErrorMsg: String = "Sistem onay penceresi açılamadı."
}

internal object RussianStrings : AppStrings() {
    override val language: AppLanguage = AppLanguage.RUSSIAN
    override val appName: String = "Image Swaper"
    override val cancel: String = "Отмена"
    override val back: String = "Назад"
    override val continueAction: String = "Продолжить"
    override val close: String = "Закрыть"
    override val refresh: String = "Обновить галерею"
    override val searchAlbums: String = "Поиск альбомов"
    override val unknownDate: String = "Неизвестная дата"
    override val photoUnit: (Int) -> String = { "фото" }

    override val welcomeTitle: String = "Выберите язык"
    override val welcomeSubtitle: String = "Выберите удобный язык. Его всегда можно сменить в верхнем меню."
    override val chooseLanguageTitle: String = "Язык"
    override val rtlLabel: String = "RTL"
    override val ltrLabel: String = "LTR"
    override val moreOptions: String = "Ещё"
    override val menuLanguage: String = "Язык"
    override val menuAbout: String = "О приложении"

    override val aboutTitle: String = "О приложении Image Swaper"
    override val aboutTagline: String = "Быстрая и приватная очистка галереи свайпами"
    override val aboutDescription: String = "Image Swaper помогает быстро разобрать тысячи фотографий простыми свайпами. Вправо — оставить, влево — в очередь удаления. Окончательное удаление только после вашего подтверждения."
    override val versionLabel: String = "Версия"
    override val developerLabel: String = "Разработчик"
    override val licenseLabel: String = "Лицензия"
    override val licenseValue: String = "MIT Open Source"
    override val sourceCodeTitle: String = "Репозиторий GitHub"
    override val sourceCodeSubtitle: String = "github.com/armannnj/ImageSwaper"
    override val releasesTitle: String = "Обновления и релизы"
    override val releasesSubtitle: String = "Скачать последний подписанный APK с GitHub"
    override val privacyFeatureTitle: String = "100% локально и приватно"
    override val privacyFeatureSubtitle: String = "Без трекинга — фото никогда не покидают устройство"
    override val safeQueueFeatureTitle: String = "Безопасная очередь удаления"
    override val safeQueueFeatureSubtitle: String = "Ничего не удаляется без системного подтверждения Android"
    override val openSourceFeatureTitle: String = "Открытый исходный код"
    override val openSourceFeatureSubtitle: String = "Прозрачный код под лицензией MIT"

    override val homeTaglineNoAccess: String = "Разбирайте галерею быстрыми свайпами"
    override val searchAlbumsHint: String = "Поиск альбомов и папок..."
    override val clearSearch: String = "Очистить"
    override val partialAccessTitle: String = "Доступ к выбранным фото"
    override val partialAccessSubtitle: String = "Показаны только выбранные вами фотографии."
    override val manage: String = "Изменить"
    override val unfinishedSessions: String = "Незавершённые сессии"
    override val reviewedAndLeft: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem -> "Просмотрено $rev/$tot  •  осталось $rem" }
    override val keptAndQueued: (kept: Int, queued: Int) -> String = { k, q -> "Оставлено $k  •  В очереди $q" }
    override val resume: String = "Продолжить"
    override val dismissUnfinished: String = "Скрыть сессию"
    override val fullGalleryBadge: String = "ВСЯ ГАЛЕРЕЯ"
    override val unreviewedBadge: (Int) -> String = { n -> "$n новых" }
    override val allPhotos: String = "Все фото"
    override val cleanNow: String = "Очистить"
    override val start: String = "Начать"
    override val albumsAndFolders: String = "Альбомы и папки"
    override val unreviewedFirst: String = "Сначала новые"
    override val includeKept: String = "Включая сохранённые"
    override val allFolders: String = "Все папки"
    override val categoryName: (AlbumCategory) -> String = { cat ->
        when (cat) {
            AlbumCategory.ALL_PHOTOS -> "Все фото"
            AlbumCategory.CAMERA -> "Камера"
            AlbumCategory.SCREENSHOTS -> "Скриншоты"
            AlbumCategory.DOWNLOADS -> "Загрузки"
            AlbumCategory.WHATSAPP -> "WhatsApp"
            AlbumCategory.SOCIAL -> "Соцсети"
            AlbumCategory.OTHER -> "Другое"
        }
    }
    override val noCategoryFolderFound: (String) -> String = { label -> "Папка «$label» не найдена" }
    override val noMatchingAlbums: String = "Подходящие альбомы не найдены"
    override val tryAllFoldersHint: String = "Выберите «Все папки» или обновите галерею."
    override val newPhotosBadge: (Int) -> String = { n -> "$n новых" }
    override val photosInQueueTitle: (Int) -> String = { n -> "$n фото в очереди на удаление" }
    override val readyToReviewBytes: (String) -> String = { b -> "$b готовы к проверке и удалению" }
    override val review: String = "Проверить"
    override val resumeDialogTitle: (String) -> String = { name -> "Продолжить «$name»?" }
    override val resumeDialogBody: (reviewed: Int, total: Int, remaining: Int) -> String = { rev, tot, rem ->
        "У вас есть незавершённая сессия: просмотрено $rev из $tot ($rem осталось). Продолжить или начать заново?"
    }
    override val resumeSession: String = "Продолжить"
    override val startFresh: String = "Начать заново"
    override val noPhotosFoundInAlbum: (String) -> String = { name -> "В альбоме $name нет фото." }
    override val noPhotosAvailableToReview: (String) -> String = { name -> "В $name нет фото для просмотра." }
    override val sessionHasNoRemaining: String = "В этой сессии больше нет фото."

    override val onboardingTitle: String = "Очистите галерею за минуты"
    override val onboardingSubtitle: String = "Свайп вправо — оставить, влево — добавить в очередь. Ничего не удаляется без окончательного подтверждения."
    override val bulletKeepTitle: String = "Вправо = Оставить"
    override val bulletKeepSub: String = "Фото остаётся в своём альбоме"
    override val bulletDeleteTitle: String = "Влево = Очередь удаления"
    override val bulletDeleteSub: String = "Проверьте, восстановите или удалите пакетом позже"
    override val bulletPrivateTitle: String = "100% локально и приватно"
    override val bulletPrivateSub: String = "Фотографии не покидают ваше устройство"
    override val allowPhotoAccess: String = "Разрешить доступ к фото"
    override val openSystemSettings: String = "Открыть настройки приложения"

    override val reviewingFallback: String = "Просмотр"
    override val allReviewedZeroLeft: (Int) -> String = { tot -> "Все $tot просмотрены  •  0 осталось" }
    override val photoProgressCounter: (current: Int, total: Int, remaining: Int) -> String = { cur, tot, rem -> "Фото $cur из $tot  •  осталось $rem" }
    override val endSession: String = "Завершить"
    override val sessionSavedTitle: String = "Сессия сохранена"
    override val sessionSavedProgress: (reviewed: Int, total: Int) -> String = { rev, tot ->
        "Ваш прогресс ($rev из $tot) сохранён, вы можете продолжить в любой момент. "
    }
    override val sessionSavedFallback: String = "Все текущие решения сохранены. "
    override val sessionSavedQueueInfo: (count: Int, formattedBytes: String) -> String = { n, b -> "В очереди на удаление $n фото ($b)." }
    override val reviewDeletionListCount: (Int) -> String = { n -> "Список удаления ($n)" }
    override val deleteLater: String = "Удалить позже"
    override val sessionCompleteTitle: String = "Сессия завершена"
    override val sessionCompleteBody: (total: Int, albumName: String) -> String = { tot, album -> "Вы просмотрели все $tot фото в «$album»." }
    override val keptSafe: String = "Оставлено"
    override val untouched: String = "В безопасности"
    override val markedToDelete: String = "На удаление"
    override val reviewDeletionListWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Список удаления ($n  •  $b)" }
    override val deleteLaterBack: String = "Удалить позже (К альбомам)"
    override val backToAlbums: String = "К альбомам"
    override val undoLastDecision: String = "Отменить последнее действие"
    override val keepStamp: String = "ОСТАВИТЬ"
    override val keepStampSub: String = "В галерее"
    override val deleteStamp: String = "УДАЛИТЬ"
    override val deleteStampSub: String = "В очередь"
    override val undo: String = "Назад"
    override val delete: String = "Удалить"
    override val keep: String = "Оставить"
    override val togglePhotoInfo: String = "Показать/скрыть инфо"

    override val reviewDeletionTitle: String = "Список удаления"
    override val selectedTitle: (Int) -> String = { n -> "Выбрано: $n" }
    override val selectedOfTotal: (formattedBytes: String, total: Int) -> String = { b, tot -> "Выбрано $b из $tot" }
    override val photosToFreeSubtitle: (count: Int, formattedBytes: String) -> String = { n, b -> "$n фото  •  освободится $b" }
    override val selectAll: String = "Выбрать все"
    override val clear: String = "Сбросить"
    override val safetyBanner: String = "Пока ничего не удалено. Нажмите на фото для просмотра, нажмите «Отмена» на карточке для восстановления или удерживайте для мультивыбора."
    override val restoreSelected: (Int) -> String = { n -> "Вернуть ($n)" }
    override val restoreAll: String = "Вернуть все"
    override val deleteSelectedWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Удалить ($n • $b)" }
    override val deleteAllWithBytes: (count: Int, formattedBytes: String) -> String = { n, b -> "Удалить все ($n • $b)" }
    override val confirmDeleteTitle: (Int) -> String = { n -> "Удалить $n фото навсегда?" }
    override val confirmDeleteBody: (count: Int, formattedBytes: String) -> String = { n, b ->
        "Вы собираетесь навсегда удалить $n фото ($b) с устройства. Android запросит финальное подтверждение."
    }
    override val deletePermanently: String = "Удалить навсегда"
    override val restoreAllTitle: (Int) -> String = { n -> "Восстановить все $n фото?" }
    override val restoreAllBody: String = "Все отмеченные фото будут убраны из очереди и останутся в галерее."
    override val keepInQueue: String = "Оставить в очереди"
    override val restorePhoto: String = "Восстановить"
    override val storageReclaimedTitle: String = "Место освобождено!"
    override val storageReclaimedBody: (count: Int, formattedBytes: String) -> String = { n, b -> "Навсегда удалено $n фото, освобождено $b." }
    override val emptyQueueTitle: String = "Очередь удаления пуста"
    override val emptyQueueBody: String = "Свайпайте ненужные фото влево во время разбора, чтобы проверить их здесь."
    override val restoredSingleMsg: (String) -> String = { name -> "Восстановлено: $name" }
    override val restoredMultipleMsg: (Int) -> String = { n -> "Восстановлено фото: $n" }
    override val restoredAllMsg: (Int) -> String = { n -> "Все $n фото восстановлены" }
    override val deletionCancelledMsg: String = "Удаление отменено — фото не тронуты."
    override val deletedSuccessMsg: (count: Int, formattedBytes: String) -> String = { n, b -> "Удалено $n фото (освобождено $b)" }
    override val cleanedMissingMsg: (Int) -> String = { n -> "Очищено $n уже удалённых элементов" }
    override val deleteFailedMsg: (Int) -> String = { n -> "Не удалось удалить некоторые фото ($n ошибок)." }
    override val systemDialogErrorMsg: String = "Не удалось открыть системное окно подтверждения."
}
