package com.arrta.imageswaper.ui.swipe

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.StopCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.arrta.imageswaper.domain.model.AlbumItem
import com.arrta.imageswaper.domain.model.PhotoDecision
import com.arrta.imageswaper.domain.model.ReviewSessionSummary
import com.arrta.imageswaper.ui.components.FormatUtils
import com.arrta.imageswaper.ui.components.SwipeActionDock
import com.arrta.imageswaper.ui.components.SwipeablePhotoDeck
import com.arrta.imageswaper.ui.i18n.LocalAppStrings
import com.arrta.imageswaper.ui.theme.BrandIndigo
import com.arrta.imageswaper.ui.theme.DeleteCoral
import com.arrta.imageswaper.ui.theme.DeleteCoralContainer
import com.arrta.imageswaper.ui.theme.GraphiteCard
import com.arrta.imageswaper.ui.theme.GraphiteElevated
import com.arrta.imageswaper.ui.theme.HairlineBorder
import com.arrta.imageswaper.ui.theme.KeepEmerald
import com.arrta.imageswaper.ui.theme.KeepEmeraldContainer
import com.arrta.imageswaper.ui.theme.ObsidianBackground
import com.arrta.imageswaper.ui.theme.TextPrimary
import com.arrta.imageswaper.ui.theme.TextSecondary
import com.arrta.imageswaper.ui.theme.UndoAmber

@Composable
fun SwipeScreen(
    viewModel: SwipeViewModel,
    onNavigateHome: () -> Unit,
    onNavigateToReviewQueue: () -> Unit
) {
    val strings = LocalAppStrings.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var activeDragHint by remember { mutableFloatStateOf(0f) }
    var programmaticSwipe by remember { mutableStateOf<Pair<Long, PhotoDecision>?>(null) }

    BackHandler {
        viewModel.onSaveAndReturnHome()
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                SwipeEvent.NavigateHome -> onNavigateHome()
                SwipeEvent.NavigateToReviewQueue -> onNavigateToReviewQueue()
            }
        }
    }

    if (uiState.showEndSessionDialog) {
        val session = uiState.session
        AlertDialog(
            onDismissRequest = viewModel::dismissEndSessionDialog,
            containerColor = GraphiteCard,
            titleContentColor = TextPrimary,
            textContentColor = TextSecondary,
            title = {
                Text(
                    text = strings.sessionSavedTitle,
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                val progressText = if (session != null && session.remainingCount > 0) {
                    strings.sessionSavedProgress(session.reviewedCount, session.totalCount)
                } else {
                    strings.sessionSavedFallback
                }
                Text(
                    text = progressText + strings.sessionSavedQueueInfo(
                        uiState.globalQueuedCount,
                        FormatUtils.formatBytes(uiState.globalQueuedBytes)
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = viewModel::onSaveAndOpenDeletionList,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeleteCoral,
                        contentColor = Color(0xFF28050E)
                    )
                ) {
                    Text(
                        text = strings.reviewDeletionListCount(uiState.globalQueuedCount),
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::onSaveAndReturnHome) {
                    Text(strings.deleteLater, color = TextPrimary)
                }
            }
        )
    }

    Scaffold(
        containerColor = ObsidianBackground,
        topBar = {
            SwipeTopBar(
                session = uiState.session,
                currentPhotoNumber = uiState.currentPhotoNumber,
                isCompleted = uiState.isSessionCompleted,
                queuedCount = uiState.globalQueuedCount,
                onBackClick = viewModel::onSaveAndReturnHome,
                onOpenQueueClick = viewModel::onSaveAndOpenDeletionList,
                onEndSessionClick = viewModel::onEndSessionClicked
            )
        }
    ) { innerPadding ->
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = BrandIndigo)
                }
            }

            uiState.isSessionCompleted && uiState.session != null -> {
                SessionCompletedView(
                    session = uiState.session!!,
                    sessionQueuedBytes = uiState.sessionQueuedBytes,
                    globalQueuedCount = uiState.globalQueuedCount,
                    globalQueuedBytes = uiState.globalQueuedBytes,
                    canUndo = uiState.canUndo,
                    onUndoLast = viewModel::onUndoClicked,
                    onOpenDeletionList = viewModel::onSaveAndOpenDeletionList,
                    onBackHome = viewModel::onSaveAndReturnHome,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }

            uiState.currentPhoto != null -> {
                val activePhoto = uiState.currentPhoto!!
                val pendingForThisCard = programmaticSwipe
                    ?.takeIf { it.first == activePhoto.id }
                    ?.second

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    SwipeablePhotoDeck(
                        currentPhoto = activePhoto,
                        nextPhoto = uiState.nextPhoto,
                        upcomingPhotos = uiState.upcomingPhotos,
                        undoEntryDirection = uiState.undoEntryDirection,
                        programmaticDecision = pendingForThisCard,
                        onUndoEntryConsumed = viewModel::onUndoEntryConsumed,
                        onDragProgressChanged = { activeDragHint = it },
                        onDecisionCommitted = { photo, decision ->
                            programmaticSwipe = null
                            activeDragHint = 0f
                            viewModel.onDecisionCommitted(photo, decision)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    SwipeActionDock(
                        canUndo = uiState.canUndo && pendingForThisCard == null,
                        enabled = pendingForThisCard == null,
                        dragDirectionHint = activeDragHint,
                        onUndoClick = {
                            if (pendingForThisCard == null) {
                                viewModel.onUndoClicked()
                            }
                        },
                        onDeleteClick = {
                            if (pendingForThisCard == null) {
                                programmaticSwipe = activePhoto.id to PhotoDecision.DELETE
                            }
                        },
                        onKeepClick = {
                            if (pendingForThisCard == null) {
                                programmaticSwipe = activePhoto.id to PhotoDecision.KEEP
                            }
                        }
                    )
                }
            }

            else -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = BrandIndigo)
                }
            }
        }
    }
}

@Composable
private fun SwipeTopBar(
    session: ReviewSessionSummary?,
    currentPhotoNumber: Int,
    isCompleted: Boolean,
    queuedCount: Int,
    onBackClick: () -> Unit,
    onOpenQueueClick: () -> Unit,
    onEndSessionClick: () -> Unit
) {
    val strings = LocalAppStrings.current
    val animatedProgress by animateFloatAsState(
        targetValue = session?.progressFraction ?: 0f,
        animationSpec = tween(250),
        label = "sessionProgress"
    )
    val albumTitle = when {
        session == null -> strings.reviewingFallback
        session.albumId == AlbumItem.ALL_PHOTOS_ID -> strings.allPhotos
        else -> session.albumName
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = strings.back,
                        tint = TextPrimary
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = albumTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (session != null) {
                        val subtitle = if (isCompleted) {
                            strings.allReviewedZeroLeft(session.totalCount)
                        } else {
                            strings.photoProgressCounter(
                                currentPhotoNumber,
                                session.totalCount,
                                session.remainingCount
                            )
                        }
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (queuedCount > 0) {
                    Surface(
                        onClick = onOpenQueueClick,
                        shape = CircleShape,
                        color = DeleteCoralContainer,
                        border = BorderStroke(1.dp, DeleteCoral.copy(alpha = 0.65f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = strings.reviewDeletionTitle,
                                tint = DeleteCoral,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = queuedCount.toString(),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = DeleteCoral
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }

                if (!isCompleted) {
                    Surface(
                        onClick = onEndSessionClick,
                        shape = CircleShape,
                        color = GraphiteCard,
                        border = BorderStroke(1.dp, HairlineBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.StopCircle,
                                contentDescription = null,
                                tint = UndoAmber,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = strings.endSession,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LinearProgressIndicator(
            progress = { animatedProgress },
            color = BrandIndigo,
            trackColor = GraphiteElevated,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .height(5.dp)
                .clip(CircleShape)
        )
    }
}

@Composable
private fun SessionCompletedView(
    session: ReviewSessionSummary,
    sessionQueuedBytes: Long,
    globalQueuedCount: Int,
    globalQueuedBytes: Long,
    canUndo: Boolean,
    onUndoLast: () -> Unit,
    onOpenDeletionList: () -> Unit,
    onBackHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    val albumTitle = if (session.albumId == AlbumItem.ALL_PHOTOS_ID) {
        strings.allPhotos
    } else {
        session.albumName
    }

    Column(
        modifier = modifier
            .navigationBarsPadding()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = CircleShape,
            color = KeepEmeraldContainer,
            border = BorderStroke(1.5.dp, KeepEmerald.copy(alpha = 0.6f)),
            modifier = Modifier.size(84.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = KeepEmerald,
                    modifier = Modifier.size(44.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = strings.sessionCompleteTitle,
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = strings.sessionCompleteBody(session.totalCount, albumTitle),
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatSummaryTile(
                label = strings.keptSafe,
                value = session.keptCount.toString(),
                subValue = strings.untouched,
                accent = KeepEmerald,
                container = KeepEmeraldContainer.copy(alpha = 0.55f),
                modifier = Modifier.weight(1f)
            )
            StatSummaryTile(
                label = strings.markedToDelete,
                value = session.queuedDeleteCount.toString(),
                subValue = FormatUtils.formatBytes(sessionQueuedBytes),
                accent = DeleteCoral,
                container = DeleteCoralContainer.copy(alpha = 0.55f),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        if (globalQueuedCount > 0) {
            Button(
                onClick = onOpenDeletionList,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DeleteCoral,
                    contentColor = Color(0xFF28050E)
                ),
                contentPadding = PaddingValues(vertical = 15.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.reviewDeletionListWithBytes(
                        globalQueuedCount,
                        FormatUtils.formatBytes(globalQueuedBytes)
                    ),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onBackHome,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, HairlineBorder),
                contentPadding = PaddingValues(vertical = 14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.deleteLaterBack,
                    style = MaterialTheme.typography.labelLarge,
                    color = TextPrimary
                )
            }
        } else {
            Button(
                onClick = onBackHome,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrandIndigo,
                    contentColor = ObsidianBackground
                ),
                contentPadding = PaddingValues(vertical = 15.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = strings.backToAlbums,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (canUndo) {
            Spacer(modifier = Modifier.height(14.dp))
            TextButton(onClick = onUndoLast) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Undo,
                    contentDescription = null,
                    tint = UndoAmber,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = strings.undoLastDecision,
                    style = MaterialTheme.typography.labelLarge,
                    color = UndoAmber
                )
            }
        }
    }
}

@Composable
private fun StatSummaryTile(
    label: String,
    value: String,
    subValue: String,
    accent: Color,
    container: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = container,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.displaySmall,
                color = accent
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary
            )
            Text(
                text = subValue,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }
}
