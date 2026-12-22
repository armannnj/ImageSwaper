package com.arrta.imageswaper.ui.review

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.arrta.imageswaper.domain.model.QueuedPhoto
import com.arrta.imageswaper.ui.components.FormatUtils
import com.arrta.imageswaper.ui.i18n.LocalAppStrings
import com.arrta.imageswaper.ui.theme.BrandIndigo
import com.arrta.imageswaper.ui.theme.DeleteCoral
import com.arrta.imageswaper.ui.theme.GraphiteCard
import com.arrta.imageswaper.ui.theme.HairlineBorder
import com.arrta.imageswaper.ui.theme.KeepEmerald
import com.arrta.imageswaper.ui.theme.KeepEmeraldContainer
import com.arrta.imageswaper.ui.theme.ObsidianBackground
import com.arrta.imageswaper.ui.theme.TextPrimary
import com.arrta.imageswaper.ui.theme.TextSecondary
import com.arrta.imageswaper.ui.theme.UndoAmber
import com.arrta.imageswaper.ui.theme.UndoAmberContainer

@Composable
fun ReviewDeletionScreen(
    viewModel: ReviewDeletionViewModel,
    onNavigateBack: () -> Unit
) {
    val strings = LocalAppStrings.current
    val latestStrings by rememberUpdatedState(strings)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val systemDeleteLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        viewModel.onSystemDeletePromptResult(granted = result.resultCode == Activity.RESULT_OK)
    }

    BackHandler(enabled = uiState.isMultiSelectActive) {
        viewModel.clearSelection()
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            val s = latestStrings
            when (event) {
                is ReviewDeletionEvent.LaunchSystemDeletePrompt -> {
                    runCatching {
                        val request = IntentSenderRequest.Builder(event.intentSender).build()
                        systemDeleteLauncher.launch(request)
                    }.onFailure {
                        viewModel.onSystemDeletePromptResult(granted = false)
                        snackbarHostState.showSnackbar(s.systemDialogErrorMsg)
                    }
                }

                is ReviewDeletionEvent.ShowFeedback -> {
                    val msg = when (val fb = event.feedback) {
                        is ReviewFeedback.RestoredSingle -> s.restoredSingleMsg(fb.displayName)
                        is ReviewFeedback.RestoredMultiple -> s.restoredMultipleMsg(fb.count)
                        is ReviewFeedback.RestoredAll -> s.restoredAllMsg(fb.count)
                        ReviewFeedback.DeletionCancelled -> s.deletionCancelledMsg
                        is ReviewFeedback.DeletedSuccess -> s.deletedSuccessMsg(
                            fb.count,
                            FormatUtils.formatBytes(fb.freedBytes)
                        )
                        is ReviewFeedback.CleanedMissing -> s.cleanedMissingMsg(fb.count)
                        is ReviewFeedback.DeleteFailed -> s.deleteFailedMsg(fb.failedCount)
                        is ReviewFeedback.RawError -> fb.message
                    }
                    snackbarHostState.showSnackbar(msg)
                }
            }
        }
    }

    val confirmation = uiState.pendingConfirmation
    if (confirmation != null) {
        val count = confirmation.targetIds.size
        AlertDialog(
            onDismissRequest = viewModel::dismissFinalConfirmation,
            containerColor = GraphiteCard,
            icon = {
                Icon(
                    imageVector = Icons.Rounded.WarningAmber,
                    contentDescription = null,
                    tint = DeleteCoral,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = strings.confirmDeleteTitle(count),
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Text(
                    text = strings.confirmDeleteBody(
                        count,
                        FormatUtils.formatBytes(confirmation.totalBytes)
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = viewModel::confirmFinalPermanentDeletion,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeleteCoral,
                        contentColor = Color(0xFF28050E)
                    )
                ) {
                    Text(
                        text = strings.deletePermanently,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissFinalConfirmation) {
                    Text(strings.cancel, color = TextPrimary)
                }
            }
        )
    }

    if (uiState.showRestoreAllConfirm) {
        AlertDialog(
            onDismissRequest = viewModel::dismissRestoreAllConfirm,
            containerColor = GraphiteCard,
            title = {
                Text(
                    text = strings.restoreAllTitle(uiState.queuedPhotos.size),
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
            },
            text = {
                Text(
                    text = strings.restoreAllBody,
                    color = TextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = viewModel::confirmRestoreAll,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = KeepEmerald,
                        contentColor = Color(0xFF032118)
                    )
                ) {
                    Text(strings.restoreAll, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissRestoreAllConfirm) {
                    Text(strings.cancel, color = TextSecondary)
                }
            }
        )
    }

    val previewPhoto = uiState.previewPhoto
    if (previewPhoto != null) {
        PhotoInspectDialog(
            photo = previewPhoto,
            onDismiss = viewModel::closePhotoPreview,
            onRestore = { viewModel.restoreSinglePhoto(previewPhoto) }
        )
    }

    Scaffold(
        containerColor = ObsidianBackground,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            ReviewTopBar(
                totalCount = uiState.queuedPhotos.size,
                totalBytes = uiState.totalQueueBytes,
                selectedCount = uiState.selectedIds.size,
                selectedBytes = uiState.selectedBytes,
                areAllSelected = uiState.areAllSelected,
                onBackClick = {
                    if (uiState.isMultiSelectActive) {
                        viewModel.clearSelection()
                    } else {
                        onNavigateBack()
                    }
                },
                onSelectAllOrClear = viewModel::selectAllOrClear
            )
        },
        bottomBar = {
            AnimatedVisibility(visible = uiState.queuedPhotos.isNotEmpty()) {
                ReviewBottomActionBar(
                    isMultiSelect = uiState.isMultiSelectActive,
                    selectedCount = uiState.selectedIds.size,
                    selectedBytes = uiState.selectedBytes,
                    totalCount = uiState.queuedPhotos.size,
                    totalBytes = uiState.totalQueueBytes,
                    isDeleting = uiState.isDeleting,
                    onRestoreClick = {
                        if (uiState.isMultiSelectActive) {
                            viewModel.restoreSelectedPhotos()
                        } else {
                            viewModel.requestRestoreAll()
                        }
                    },
                    onDeleteClick = viewModel::requestPermanentDeleteSelectedOrAll
                )
            }
        }
    ) { innerPadding ->
        if (uiState.queuedPhotos.isEmpty()) {
            EmptyQueueState(
                freedCount = uiState.freedPhotosCount,
                freedBytes = uiState.freedBytesTotal,
                onBackToAlbums = onNavigateBack,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 114.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    SafetyBannerCard()
                }

                items(
                    items = uiState.queuedPhotos,
                    key = { it.mediaId }
                ) { photo ->
                    val isSelected = photo.mediaId in uiState.selectedIds
                    QueuedPhotoGridTile(
                        photo = photo,
                        isSelected = isSelected,
                        isMultiSelectMode = uiState.isMultiSelectActive,
                        onTileClick = {
                            if (uiState.isMultiSelectActive) {
                                viewModel.togglePhotoSelection(photo.mediaId)
                            } else {
                                viewModel.openPhotoPreview(photo.mediaId)
                            }
                        },
                        onTileLongClick = {
                            viewModel.togglePhotoSelection(photo.mediaId)
                        },
                        onSelectToggle = {
                            viewModel.togglePhotoSelection(photo.mediaId)
                        },
                        onQuickRestore = {
                            viewModel.restoreSinglePhoto(photo)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ReviewTopBar(
    totalCount: Int,
    totalBytes: Long,
    selectedCount: Int,
    selectedBytes: Long,
    areAllSelected: Boolean,
    onBackClick: () -> Unit,
    onSelectAllOrClear: () -> Unit
) {
    val strings = LocalAppStrings.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = if (selectedCount > 0) {
                        Icons.Rounded.Close
                    } else {
                        Icons.AutoMirrored.Rounded.ArrowBack
                    },
                    contentDescription = strings.back,
                    tint = TextPrimary
                )
            }
            Column {
                Text(
                    text = if (selectedCount > 0) {
                        strings.selectedTitle(selectedCount)
                    } else {
                        strings.reviewDeletionTitle
                    },
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
                if (totalCount > 0) {
                    val subtitle = if (selectedCount > 0) {
                        strings.selectedOfTotal(FormatUtils.formatBytes(selectedBytes), totalCount)
                    } else {
                        strings.photosToFreeSubtitle(totalCount, FormatUtils.formatBytes(totalBytes))
                    }
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (selectedCount > 0) BrandIndigo else DeleteCoral
                    )
                }
            }
        }

        if (totalCount > 0) {
            TextButton(onClick = onSelectAllOrClear) {
                Text(
                    text = if (areAllSelected) strings.clear else strings.selectAll,
                    style = MaterialTheme.typography.labelLarge,
                    color = BrandIndigo
                )
            }
        }
    }
}

@Composable
private fun SafetyBannerCard() {
    val strings = LocalAppStrings.current

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = GraphiteCard,
        border = BorderStroke(1.dp, HairlineBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.Shield,
                contentDescription = null,
                tint = KeepEmerald,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = strings.safetyBanner,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun QueuedPhotoGridTile(
    photo: QueuedPhoto,
    isSelected: Boolean,
    isMultiSelectMode: Boolean,
    onTileClick: () -> Unit,
    onTileLongClick: () -> Unit,
    onSelectToggle: () -> Unit,
    onQuickRestore: () -> Unit
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val shape = RoundedCornerShape(18.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.88f)
            .clip(shape)
            .background(GraphiteCard)
            .border(
                width = if (isSelected) 2.5.dp else 1.dp,
                color = if (isSelected) BrandIndigo else HairlineBorder,
                shape = shape
            )
            .combinedClickable(
                onClick = onTileClick,
                onLongClick = onTileLongClick
            )
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(photo.uri)
                .crossfade(true)
                .build(),
            contentDescription = photo.displayName,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    val s = if (isSelected) 0.92f else 1f
                    scaleX = s
                    scaleY = s
                }
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ObsidianBackground.copy(alpha = 0.25f),
                            Color.Transparent,
                            ObsidianBackground.copy(alpha = 0.8f)
                        )
                    )
                )
        )

        Surface(
            onClick = onSelectToggle,
            shape = CircleShape,
            color = if (isSelected) BrandIndigo else ObsidianBackground.copy(alpha = 0.58f),
            border = BorderStroke(
                1.5.dp,
                if (isSelected) BrandIndigo else Color.White.copy(alpha = 0.65f)
            ),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
                .size(26.dp)
        ) {
            if (isSelected) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        tint = ObsidianBackground,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = FormatUtils.formatBytes(photo.sizeBytes),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            if (!isMultiSelectMode) {
                Surface(
                    onClick = onQuickRestore,
                    shape = CircleShape,
                    color = UndoAmberContainer.copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, UndoAmber.copy(alpha = 0.7f)),
                    modifier = Modifier.size(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Undo,
                            contentDescription = strings.restorePhoto,
                            tint = UndoAmber,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewBottomActionBar(
    isMultiSelect: Boolean,
    selectedCount: Int,
    selectedBytes: Long,
    totalCount: Int,
    totalBytes: Long,
    isDeleting: Boolean,
    onRestoreClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    val strings = LocalAppStrings.current

    Surface(
        color = GraphiteCard,
        border = BorderStroke(1.dp, HairlineBorder),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onRestoreClick,
                enabled = !isDeleting,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, KeepEmerald.copy(alpha = 0.55f)),
                contentPadding = PaddingValues(vertical = 14.dp, horizontal = 14.dp),
                modifier = Modifier.weight(0.95f)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Undo,
                    contentDescription = null,
                    tint = KeepEmerald,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isMultiSelect) strings.restoreSelected(selectedCount) else strings.restoreAll,
                    style = MaterialTheme.typography.labelLarge,
                    color = KeepEmerald,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Button(
                onClick = onDeleteClick,
                enabled = !isDeleting,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DeleteCoral,
                    contentColor = Color(0xFF28050E)
                ),
                contentPadding = PaddingValues(vertical = 14.dp, horizontal = 14.dp),
                modifier = Modifier.weight(1.35f)
            ) {
                if (isDeleting) {
                    CircularProgressIndicator(
                        color = Color(0xFF28050E),
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(18.dp)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Rounded.DeleteForever,
                        contentDescription = null,
                        modifier = Modifier.size(19.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    val label = if (isMultiSelect) {
                        strings.deleteSelectedWithBytes(
                            selectedCount,
                            FormatUtils.formatBytes(selectedBytes)
                        )
                    } else {
                        strings.deleteAllWithBytes(
                            totalCount,
                            FormatUtils.formatBytes(totalBytes)
                        )
                    }
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun PhotoInspectDialog(
    photo: QueuedPhoto,
    onDismiss: () -> Unit,
    onRestore: () -> Unit
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    var zoom by remember(photo.mediaId) { mutableFloatStateOf(1f) }
    var pan by remember(photo.mediaId) { mutableStateOf(Offset.Zero) }
    val transformState = rememberTransformableState { zoomChange, offsetChange, _ ->
        val newZoom = (zoom * zoomChange).coerceIn(1f, 4f)
        zoom = newZoom
        pan = if (newZoom > 1.01f) pan + offsetChange else Offset.Zero
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = ObsidianBackground.copy(alpha = 0.97f),
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = photo.displayName,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        val dims = FormatUtils.formatDimensions(photo.width, photo.height)
                        Text(
                            text = listOfNotNull(
                                photo.bucketName,
                                FormatUtils.formatBytes(photo.sizeBytes),
                                dims,
                                FormatUtils.formatPhotoDate(
                                    epochMillis = photo.dateTakenMillis,
                                    locale = strings.language.toLocale(),
                                    unknownFallback = strings.unknownDate
                                )
                            ).joinToString("  •  "),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = strings.close,
                            tint = TextPrimary
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(GraphiteCard)
                        .transformable(state = transformState),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(photo.uri)
                            .crossfade(true)
                            .build(),
                        contentDescription = photo.displayName,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                scaleX = zoom
                                scaleY = zoom
                                translationX = pan.x
                                translationY = pan.y
                            }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, HairlineBorder),
                        contentPadding = PaddingValues(vertical = 14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(strings.keepInQueue, color = TextPrimary)
                    }

                    Button(
                        onClick = onRestore,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = KeepEmerald,
                            contentColor = Color(0xFF032118)
                        ),
                        contentPadding = PaddingValues(vertical = 14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Undo,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.restorePhoto, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyQueueState(
    freedCount: Int,
    freedBytes: Long,
    onBackToAlbums: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current

    Column(
        modifier = modifier.padding(horizontal = 28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = CircleShape,
            color = KeepEmeraldContainer,
            border = BorderStroke(1.5.dp, KeepEmerald.copy(alpha = 0.55f)),
            modifier = Modifier.size(84.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = null,
                    tint = KeepEmerald,
                    modifier = Modifier.size(44.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        if (freedCount > 0) {
            Text(
                text = strings.storageReclaimedTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = strings.storageReclaimedBody(freedCount, FormatUtils.formatBytes(freedBytes)),
                style = MaterialTheme.typography.bodyLarge,
                color = KeepEmerald,
                textAlign = TextAlign.Center
            )
        } else {
            Text(
                text = strings.emptyQueueTitle,
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = strings.emptyQueueBody,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = onBackToAlbums,
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BrandIndigo,
                contentColor = ObsidianBackground
            ),
            contentPadding = PaddingValues(vertical = 15.dp, horizontal = 28.dp)
        ) {
            Text(
                text = strings.backToAlbums,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
