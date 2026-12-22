package com.arrta.imageswaper.ui.home

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.FilterAlt
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SwipeRight
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.arrta.imageswaper.domain.model.AlbumCategory
import com.arrta.imageswaper.domain.model.AlbumItem
import com.arrta.imageswaper.domain.model.ReviewSessionSummary
import com.arrta.imageswaper.domain.model.StorageAccessState
import com.arrta.imageswaper.ui.components.FormatUtils
import com.arrta.imageswaper.ui.i18n.AppLanguage
import com.arrta.imageswaper.ui.i18n.LocalAppStrings
import com.arrta.imageswaper.ui.language.LanguagePickerDialog
import com.arrta.imageswaper.ui.permissions.StoragePermissionHelper
import com.arrta.imageswaper.ui.theme.BrandIndigo
import com.arrta.imageswaper.ui.theme.BrandIndigoContainer
import com.arrta.imageswaper.ui.theme.DeleteCoral
import com.arrta.imageswaper.ui.theme.DeleteCoralContainer
import com.arrta.imageswaper.ui.theme.GraphiteCard
import com.arrta.imageswaper.ui.theme.GraphiteElevated
import com.arrta.imageswaper.ui.theme.GraphiteSurface
import com.arrta.imageswaper.ui.theme.HairlineBorder
import com.arrta.imageswaper.ui.theme.KeepEmerald
import com.arrta.imageswaper.ui.theme.KeepEmeraldContainer
import com.arrta.imageswaper.ui.theme.ObsidianBackground
import com.arrta.imageswaper.ui.theme.TextMuted
import com.arrta.imageswaper.ui.theme.TextPrimary
import com.arrta.imageswaper.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    selectedLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
    onNavigateToSwipe: (Long) -> Unit,
    onNavigateToReviewQueue: () -> Unit,
    onNavigateToAbout: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val strings = LocalAppStrings.current
    val latestStrings by rememberUpdatedState(strings)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var hasRequestedPermissionOnce by rememberSaveable { mutableStateOf(false) }
    var showSearchBar by rememberSaveable { mutableStateOf(false) }
    var showLanguageDialog by rememberSaveable { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        hasRequestedPermissionOnce = true
        viewModel.onAccessStateUpdated(StoragePermissionHelper.getStorageAccessState(context))
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.onAccessStateUpdated(
                    StoragePermissionHelper.getStorageAccessState(context)
                )
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is HomeEvent.NavigateToSwipe -> onNavigateToSwipe(event.sessionId)
                is HomeEvent.ShowFeedback -> {
                    val s = latestStrings
                    val message = when (val fb = event.feedback) {
                        is HomeFeedback.NoPhotosInAlbum -> {
                            val label = if (fb.albumId == AlbumItem.ALL_PHOTOS_ID) s.allPhotos else fb.albumName
                            s.noPhotosFoundInAlbum(label)
                        }
                        is HomeFeedback.NoPhotosToReview -> {
                            val label = if (fb.albumId == AlbumItem.ALL_PHOTOS_ID) s.allPhotos else fb.albumName
                            s.noPhotosAvailableToReview(label)
                        }
                        HomeFeedback.SessionNoRemaining -> s.sessionHasNoRemaining
                    }
                    snackbarHostState.showSnackbar(message)
                }
            }
        }
    }

    if (showLanguageDialog) {
        LanguagePickerDialog(
            selectedLanguage = selectedLanguage,
            onLanguageSelected = onLanguageSelected,
            onDismiss = { showLanguageDialog = false }
        )
    }

    val resumeCandidate = uiState.promptResumeAlbum
    if (resumeCandidate != null && resumeCandidate.unfinishedSessionId != null) {
        val albumLabel = if (resumeCandidate.id == AlbumItem.ALL_PHOTOS_ID) {
            strings.allPhotos
        } else {
            resumeCandidate.name
        }
        AlertDialog(
            onDismissRequest = viewModel::dismissResumePrompt,
            containerColor = GraphiteCard,
            titleContentColor = TextPrimary,
            textContentColor = TextSecondary,
            title = {
                Text(
                    text = strings.resumeDialogTitle(albumLabel),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                val rem = (resumeCandidate.unfinishedTotalCount - resumeCandidate.unfinishedReviewedCount)
                    .coerceAtLeast(0)
                Text(
                    text = strings.resumeDialogBody(
                        resumeCandidate.unfinishedReviewedCount,
                        resumeCandidate.unfinishedTotalCount,
                        rem
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.resumeSession(resumeCandidate.unfinishedSessionId) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandIndigo,
                        contentColor = ObsidianBackground
                    )
                ) {
                    Text(strings.resumeSession)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { viewModel.startFreshSession(resumeCandidate) }
                ) {
                    Text(strings.startFresh, color = TextSecondary)
                }
            }
        )
    }

    Scaffold(
        containerColor = ObsidianBackground,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            HomeTopBar(
                totalPhotos = uiState.allPhotosAlbum?.photoCount ?: 0,
                totalBytes = uiState.allPhotosAlbum?.totalSizeBytes ?: 0L,
                canReadPhotos = uiState.accessState.canReadPhotos,
                queuedCount = uiState.queuedCount,
                showSearch = showSearchBar,
                selectedLanguage = selectedLanguage,
                onToggleSearch = {
                    showSearchBar = !showSearchBar
                    if (!showSearchBar) viewModel.onSearchQueryChanged("")
                },
                onRefresh = { viewModel.refreshGallery(showSpinner = true) },
                onOpenQueue = onNavigateToReviewQueue,
                onOpenLanguagePicker = { showLanguageDialog = true },
                onOpenAbout = onNavigateToAbout
            )
        },
        bottomBar = {
            AnimatedVisibility(visible = uiState.queuedCount > 0) {
                DeletionQueueBottomBanner(
                    count = uiState.queuedCount,
                    totalBytes = uiState.queuedSizeBytes,
                    onClick = onNavigateToReviewQueue
                )
            }
        }
    ) { innerPadding ->
        if (!uiState.accessState.canReadPhotos) {
            PermissionOnboardingContent(
                showSettingsHint = hasRequestedPermissionOnce,
                onRequestPermissions = {
                    permissionLauncher.launch(StoragePermissionHelper.requiredPermissions())
                },
                onOpenSettings = {
                    StoragePermissionHelper.openAppSettings(context)
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else if (uiState.isLoading && uiState.allPhotosAlbum == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = BrandIndigo)
            }
        } else {
            GalleryBrowserContent(
                uiState = uiState,
                showSearchBar = showSearchBar,
                onSearchQueryChanged = viewModel::onSearchQueryChanged,
                onManagePartialAccess = {
                    permissionLauncher.launch(StoragePermissionHelper.requiredPermissions())
                },
                onResumeSession = viewModel::resumeSession,
                onDiscardSession = viewModel::discardUnfinishedSession,
                onAlbumClicked = viewModel::onAlbumClicked,
                onCategorySelected = viewModel::onCategoryFilterSelected,
                onToggleUnreviewedOnly = viewModel::onToggleUnreviewedOnly,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Composable
private fun HomeTopBar(
    totalPhotos: Int,
    totalBytes: Long,
    canReadPhotos: Boolean,
    queuedCount: Int,
    showSearch: Boolean,
    selectedLanguage: AppLanguage,
    onToggleSearch: () -> Unit,
    onRefresh: () -> Unit,
    onOpenQueue: () -> Unit,
    onOpenLanguagePicker: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val strings = LocalAppStrings.current
    var menuExpanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 18.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = strings.appName,
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (canReadPhotos) {
                Text(
                    text = "$totalPhotos ${strings.photoUnit(totalPhotos)}  •  ${FormatUtils.formatBytes(totalBytes)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            } else {
                Text(
                    text = strings.homeTaglineNoAccess,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            if (canReadPhotos) {
                IconButton(onClick = onToggleSearch) {
                    Icon(
                        imageVector = if (showSearch) Icons.Rounded.Close else Icons.Outlined.Search,
                        contentDescription = strings.searchAlbums,
                        tint = TextSecondary
                    )
                }
                IconButton(onClick = onRefresh) {
                    Icon(
                        imageVector = Icons.Outlined.Refresh,
                        contentDescription = strings.refresh,
                        tint = TextSecondary
                    )
                }
            }

            Surface(
                onClick = onOpenQueue,
                shape = CircleShape,
                color = if (queuedCount > 0) DeleteCoralContainer else GraphiteCard,
                border = BorderStroke(
                    1.dp,
                    if (queuedCount > 0) DeleteCoral.copy(alpha = 0.7f) else HairlineBorder
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = strings.reviewDeletionTitle,
                        tint = if (queuedCount > 0) DeleteCoral else TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = queuedCount.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        color = if (queuedCount > 0) DeleteCoral else TextSecondary
                    )
                }
            }

            // Three-dot overflow menu for Language & About
            Box {
                IconButton(onClick = { menuExpanded = true }) {
                    Icon(
                        imageVector = Icons.Rounded.MoreVert,
                        contentDescription = strings.moreOptions,
                        tint = TextPrimary
                    )
                }
                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false },
                    containerColor = GraphiteElevated,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, HairlineBorder)
                ) {
                    DropdownMenuItem(
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Language,
                                contentDescription = null,
                                tint = BrandIndigo,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = strings.menuLanguage,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = TextPrimary
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = BrandIndigoContainer
                                ) {
                                    Text(
                                        text = "${selectedLanguage.flagEmoji} ${selectedLanguage.nativeName}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = BrandIndigo,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        },
                        onClick = {
                            menuExpanded = false
                            onOpenLanguagePicker()
                        }
                    )
                    DropdownMenuItem(
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Info,
                                contentDescription = null,
                                tint = KeepEmerald,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        text = {
                            Text(
                                text = strings.menuAbout,
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextPrimary
                            )
                        },
                        onClick = {
                            menuExpanded = false
                            onOpenAbout()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun DeletionQueueBottomBanner(
    count: Int,
    totalBytes: Long,
    onClick: () -> Unit
) {
    val strings = LocalAppStrings.current

    Surface(
        onClick = onClick,
        color = GraphiteCard,
        border = BorderStroke(1.dp, DeleteCoral.copy(alpha = 0.45f)),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = DeleteCoralContainer,
                    modifier = Modifier.size(42.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.DeleteSweep,
                            contentDescription = null,
                            tint = DeleteCoral,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = strings.photosInQueueTitle(count),
                        style = MaterialTheme.typography.titleSmall,
                        color = TextPrimary
                    )
                    Text(
                        text = strings.readyToReviewBytes(FormatUtils.formatBytes(totalBytes)),
                        style = MaterialTheme.typography.labelMedium,
                        color = DeleteCoral
                    )
                }
            }

            Surface(
                shape = CircleShape,
                color = DeleteCoral
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.review,
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFF25040D)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = Color(0xFF25040D),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GalleryBrowserContent(
    uiState: HomeUiState,
    showSearchBar: Boolean,
    onSearchQueryChanged: (String) -> Unit,
    onManagePartialAccess: () -> Unit,
    onResumeSession: (Long) -> Unit,
    onDiscardSession: (Long) -> Unit,
    onAlbumClicked: (AlbumItem) -> Unit,
    onCategorySelected: (AlbumCategory?) -> Unit,
    onToggleUnreviewedOnly: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    val quickCategories = remember {
        listOf(
            AlbumCategory.CAMERA,
            AlbumCategory.SCREENSHOTS,
            AlbumCategory.DOWNLOADS,
            AlbumCategory.WHATSAPP
        )
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 160.dp),
        modifier = modifier,
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 28.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (uiState.accessState == StorageAccessState.PARTIAL) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                PartialAccessBanner(onManageClick = onManagePartialAccess)
            }
        }

        if (showSearchBar) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchQueryChanged,
                    placeholder = { Text(strings.searchAlbumsHint, color = TextMuted) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = null,
                            tint = TextSecondary
                        )
                    },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChanged("") }) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = strings.clearSearch,
                                    tint = TextSecondary
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = GraphiteCard,
                        unfocusedContainerColor = GraphiteCard,
                        focusedBorderColor = BrandIndigo,
                        unfocusedBorderColor = HairlineBorder,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        if (uiState.unfinishedSessions.isNotEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                UnfinishedSessionsSection(
                    sessions = uiState.unfinishedSessions,
                    onResume = onResumeSession,
                    onDiscard = onDiscardSession
                )
            }
        }

        val allPhotos = uiState.allPhotosAlbum
        if (allPhotos != null) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                AllPhotosHeroCard(
                    album = allPhotos,
                    unreviewedOnlyMode = uiState.unreviewedOnlyMode,
                    onClick = { onAlbumClicked(allPhotos) }
                )
            }
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.albumsAndFolders,
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                    Surface(
                        onClick = onToggleUnreviewedOnly,
                        shape = CircleShape,
                        color = if (uiState.unreviewedOnlyMode) BrandIndigoContainer else GraphiteCard,
                        border = BorderStroke(
                            1.dp,
                            if (uiState.unreviewedOnlyMode) BrandIndigo.copy(alpha = 0.6f) else HairlineBorder
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (uiState.unreviewedOnlyMode) {
                                    Icons.Outlined.CheckCircle
                                } else {
                                    Icons.Outlined.FilterAlt
                                },
                                contentDescription = null,
                                tint = if (uiState.unreviewedOnlyMode) BrandIndigo else TextSecondary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = if (uiState.unreviewedOnlyMode) {
                                    strings.unreviewedFirst
                                } else {
                                    strings.includeKept
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (uiState.unreviewedOnlyMode) BrandIndigo else TextSecondary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = uiState.selectedCategoryFilter == null,
                            onClick = { onCategorySelected(null) },
                            label = { Text(strings.allFolders) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = GraphiteCard,
                                labelColor = TextSecondary,
                                selectedContainerColor = BrandIndigoContainer,
                                selectedLabelColor = BrandIndigo
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = uiState.selectedCategoryFilter == null,
                                borderColor = HairlineBorder,
                                selectedBorderColor = BrandIndigo.copy(alpha = 0.65f)
                            )
                        )
                    }
                    items(quickCategories) { category ->
                        val selected = uiState.selectedCategoryFilter == category
                        val accent = FormatUtils.categoryAccentColor(category)
                        FilterChip(
                            selected = selected,
                            onClick = { onCategorySelected(category) },
                            leadingIcon = {
                                Icon(
                                    imageVector = FormatUtils.categoryIcon(category),
                                    contentDescription = null,
                                    tint = if (selected) accent else TextSecondary,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text(strings.categoryName(category)) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = GraphiteCard,
                                labelColor = TextSecondary,
                                selectedContainerColor = accent.copy(alpha = 0.16f),
                                selectedLabelColor = accent
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = HairlineBorder,
                                selectedBorderColor = accent.copy(alpha = 0.65f)
                            )
                        )
                    }
                }
            }
        }

        val visibleAlbums = uiState.filteredAlbums
        if (visibleAlbums.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = GraphiteCard,
                    border = BorderStroke(1.dp, HairlineBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 36.dp, horizontal = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.PhotoLibrary,
                            contentDescription = null,
                            tint = TextMuted,
                            modifier = Modifier.size(36.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = if (uiState.selectedCategoryFilter != null) {
                                strings.noCategoryFolderFound(
                                    strings.categoryName(uiState.selectedCategoryFilter)
                                )
                            } else {
                                strings.noMatchingAlbums
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.tryAllFoldersHint,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                }
            }
        } else {
            items(
                items = visibleAlbums,
                key = { it.id }
            ) { album ->
                AlbumGridCard(
                    album = album,
                    onClick = { onAlbumClicked(album) }
                )
            }
        }
    }
}

@Composable
private fun PartialAccessBanner(
    onManageClick: () -> Unit
) {
    val strings = LocalAppStrings.current

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = GraphiteCard,
        border = BorderStroke(1.dp, BrandIndigo.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.partialAccessTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary
                )
                Text(
                    text = strings.partialAccessSubtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            TextButton(onClick = onManageClick) {
                Text(strings.manage, color = BrandIndigo, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun UnfinishedSessionsSection(
    sessions: List<ReviewSessionSummary>,
    onResume: (Long) -> Unit,
    onDiscard: (Long) -> Unit
) {
    val strings = LocalAppStrings.current

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = strings.unfinishedSessions,
            style = MaterialTheme.typography.titleMedium,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(10.dp))
        if (sessions.size == 1) {
            val session = sessions.first()
            UnfinishedSessionCard(
                session = session,
                modifier = Modifier.fillMaxWidth(),
                onResume = { onResume(session.sessionId) },
                onDiscard = { onDiscard(session.sessionId) }
            )
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = sessions,
                    key = { it.sessionId }
                ) { session ->
                    UnfinishedSessionCard(
                        session = session,
                        modifier = Modifier.width(300.dp),
                        onResume = { onResume(session.sessionId) },
                        onDiscard = { onDiscard(session.sessionId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun UnfinishedSessionCard(
    session: ReviewSessionSummary,
    modifier: Modifier = Modifier,
    onResume: () -> Unit,
    onDiscard: () -> Unit
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val displayTitle = if (session.albumId == AlbumItem.ALL_PHOTOS_ID) {
        strings.allPhotos
    } else {
        session.albumName
    }

    Surface(
        onClick = onResume,
        shape = RoundedCornerShape(22.dp),
        color = GraphiteCard,
        border = BorderStroke(1.dp, BrandIndigo.copy(alpha = 0.5f)),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(GraphiteElevated)
                ) {
                    if (session.coverUri != null) {
                        AsyncImage(
                            model = ImageRequest.Builder(context)
                                .data(session.coverUri)
                                .crossfade(true)
                                .build(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = displayTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = strings.reviewedAndLeft(
                            session.reviewedCount,
                            session.totalCount,
                            session.remainingCount
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                }
                IconButton(
                    onClick = onDiscard,
                    modifier = Modifier.size(30.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = strings.dismissUnfinished,
                        tint = TextMuted,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { session.progressFraction },
                color = BrandIndigo,
                trackColor = GraphiteElevated,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.keptAndQueued(session.keptCount, session.queuedDeleteCount),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Surface(
                    shape = CircleShape,
                    color = BrandIndigo
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = ObsidianBackground,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = strings.resume,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = ObsidianBackground
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AllPhotosHeroCard(
    album: AlbumItem,
    unreviewedOnlyMode: Boolean,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(26.dp),
        color = GraphiteCard,
        border = BorderStroke(1.dp, StrongCardBorder),
        modifier = Modifier
            .fillMaxWidth()
            .height(168.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (album.coverUri != null) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(album.coverUri)
                        .crossfade(true)
                        .build(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                ObsidianBackground.copy(alpha = 0.90f),
                                ObsidianBackground.copy(alpha = 0.78f),
                                ObsidianBackground.copy(alpha = 0.65f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        shape = CircleShape,
                        color = BrandIndigoContainer.copy(alpha = 0.9f),
                        border = BorderStroke(1.dp, BrandIndigo.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PhotoLibrary,
                                contentDescription = null,
                                tint = BrandIndigo,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = strings.fullGalleryBadge,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = BrandIndigo
                            )
                        }
                    }

                    if (album.unreviewedCount > 0) {
                        Surface(
                            shape = CircleShape,
                            color = KeepEmeraldContainer.copy(alpha = 0.9f),
                            border = BorderStroke(1.dp, KeepEmerald.copy(alpha = 0.45f))
                        ) {
                            Text(
                                text = strings.unreviewedBadge(album.unreviewedCount),
                                style = MaterialTheme.typography.labelSmall,
                                color = KeepEmerald,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.allPhotos,
                            style = MaterialTheme.typography.headlineSmall,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${album.photoCount} ${strings.photoUnit(album.photoCount)}  •  ${FormatUtils.formatBytes(album.totalSizeBytes)}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = TextPrimary
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = when {
                                    album.hasUnfinishedSession -> strings.resume
                                    unreviewedOnlyMode && album.unreviewedCount > 0 -> strings.cleanNow
                                    else -> strings.start
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = ObsidianBackground
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = ObsidianBackground,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

private val StrongCardBorder = Color(0x2EFFFFFF)

@Composable
private fun AlbumGridCard(
    album: AlbumItem,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val accent = FormatUtils.categoryAccentColor(album.category)
    val categoryIcon = FormatUtils.categoryIcon(album.category)

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        color = GraphiteCard,
        border = BorderStroke(
            1.dp,
            if (album.hasUnfinishedSession) BrandIndigo.copy(alpha = 0.6f) else HairlineBorder
        ),
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.95f)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (album.coverUri != null) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(album.coverUri)
                        .crossfade(true)
                        .build(),
                    contentDescription = album.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ObsidianBackground.copy(alpha = 0.25f),
                                ObsidianBackground.copy(alpha = 0.45f),
                                ObsidianBackground.copy(alpha = 0.94f)
                            )
                        )
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = ObsidianBackground.copy(alpha = 0.72f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.55f))
                ) {
                    Icon(
                        imageVector = categoryIcon,
                        contentDescription = strings.categoryName(album.category),
                        tint = accent,
                        modifier = Modifier
                            .padding(7.dp)
                            .size(16.dp)
                    )
                }

                if (album.hasUnfinishedSession) {
                    Surface(
                        shape = CircleShape,
                        color = BrandIndigo
                    ) {
                        Text(
                            text = "${album.unfinishedReviewedCount}/${album.unfinishedTotalCount}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = ObsidianBackground,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                } else if (album.unreviewedCount in 1 until album.photoCount) {
                    Surface(
                        shape = CircleShape,
                        color = ObsidianBackground.copy(alpha = 0.75f),
                        border = BorderStroke(1.dp, HairlineBorder)
                    ) {
                        Text(
                            text = strings.newPhotosBadge(album.unreviewedCount),
                            style = MaterialTheme.typography.labelSmall,
                            color = KeepEmerald,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                Text(
                    text = album.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "${album.photoCount} ${strings.photoUnit(album.photoCount)}  •  ${FormatUtils.formatBytes(album.totalSizeBytes)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun PermissionOnboardingContent(
    showSettingsHint: Boolean,
    onRequestPermissions: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current

    Column(
        modifier = modifier.padding(horizontal = 28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = GraphiteCard,
            border = BorderStroke(1.dp, BrandIndigo.copy(alpha = 0.45f)),
            modifier = Modifier.size(88.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.SwipeRight,
                    contentDescription = null,
                    tint = BrandIndigo,
                    modifier = Modifier.size(44.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = strings.onboardingTitle,
            style = MaterialTheme.typography.headlineSmall,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = strings.onboardingSubtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(26.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = GraphiteSurface,
            border = BorderStroke(1.dp, HairlineBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FeatureBulletRow(
                    accent = KeepEmerald,
                    title = strings.bulletKeepTitle,
                    subtitle = strings.bulletKeepSub
                )
                FeatureBulletRow(
                    accent = DeleteCoral,
                    title = strings.bulletDeleteTitle,
                    subtitle = strings.bulletDeleteSub
                )
                FeatureBulletRow(
                    accent = BrandIndigo,
                    title = strings.bulletPrivateTitle,
                    subtitle = strings.bulletPrivateSub
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = onRequestPermissions,
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BrandIndigo,
                contentColor = ObsidianBackground
            ),
            contentPadding = PaddingValues(vertical = 15.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = strings.allowPhotoAccess,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        if (showSettingsHint) {
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = onOpenSettings,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, HairlineBorder),
                contentPadding = PaddingValues(vertical = 14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.openSystemSettings,
                    style = MaterialTheme.typography.labelLarge,
                    color = TextPrimary
                )
            }
        }
    }
}

@Composable
private fun FeatureBulletRow(
    accent: Color,
    title: String,
    subtitle: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(accent)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary
            )
        }
    }
}
