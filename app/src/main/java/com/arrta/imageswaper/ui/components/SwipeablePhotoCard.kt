package com.arrta.imageswaper.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.imageLoader
import coil.request.ImageRequest
import com.arrta.imageswaper.domain.model.PhotoDecision
import com.arrta.imageswaper.domain.model.PhotoItem
import com.arrta.imageswaper.ui.i18n.LocalAppStrings
import com.arrta.imageswaper.ui.theme.DeleteCoral
import com.arrta.imageswaper.ui.theme.DeleteCoralContainer
import com.arrta.imageswaper.ui.theme.GraphiteCard
import com.arrta.imageswaper.ui.theme.HairlineBorder
import com.arrta.imageswaper.ui.theme.KeepEmerald
import com.arrta.imageswaper.ui.theme.KeepEmeraldContainer
import com.arrta.imageswaper.ui.theme.ObsidianBackground
import com.arrta.imageswaper.ui.theme.TextPrimary
import com.arrta.imageswaper.ui.theme.TextSecondary
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

private const val CARD_IMAGE_SIZE_PX = 1600

/**
 * Swipe deck. Both visible cards live inside the same keyed loop so a card keeps its
 * composition (and decoded image) when it moves from "next" to "top" -> no flicker.
 *
 * Performance notes:
 *  - drag offset is only read in graphicsLayer / draw lambdas, so dragging never recomposes.
 *  - pointerInput sits *outside* graphicsLayer so pointer coordinates do not move with the card.
 */
@Composable
fun SwipeablePhotoDeck(
    currentPhoto: PhotoItem,
    nextPhoto: PhotoItem?,
    upcomingPhotos: List<PhotoItem>,
    undoEntryDirection: PhotoDecision?,
    programmaticDecision: PhotoDecision?,
    onUndoEntryConsumed: () -> Unit,
    onDragProgressChanged: (Float) -> Unit,
    onDecisionCommitted: (PhotoItem, PhotoDecision) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val density = LocalDensity.current
    var showMetadata by remember { mutableStateOf(true) }
    val topFraction = remember { mutableFloatStateOf(0f) }

    LaunchedEffect(upcomingPhotos) {
        upcomingPhotos.take(3).forEach { upcoming ->
            context.imageLoader.enqueue(
                ImageRequest.Builder(context)
                    .data(upcoming.uri)
                    .size(CARD_IMAGE_SIZE_PX)
                    .build()
            )
        }
    }

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val widthPx = with(density) { maxWidth.toPx() }.coerceAtLeast(1f)
        val thresholdPx = widthPx * 0.28f
        val liftPx = with(density) { 14.dp.toPx() }
        val cards = remember(currentPhoto, nextPhoto) { listOfNotNull(nextPhoto, currentPhoto) }

        cards.forEach { photo ->
            key(photo.id) {
                val isTop = photo.id == currentPhoto.id
                val entryX = if (isTop) {
                    when (undoEntryDirection) {
                        PhotoDecision.KEEP -> widthPx * 1.18f
                        PhotoDecision.DELETE -> -widthPx * 1.18f
                        else -> 0f
                    }
                } else {
                    0f
                }
                DeckCard(
                    photo = photo,
                    isTop = isTop,
                    entryX = entryX,
                    topFraction = topFraction,
                    widthPx = widthPx,
                    thresholdPx = thresholdPx,
                    liftPx = liftPx,
                    showMetadata = showMetadata,
                    onToggleMetadata = { showMetadata = !showMetadata },
                    programmaticDecision = if (isTop) programmaticDecision else null,
                    onEntryConsumed = onUndoEntryConsumed,
                    onDragProgressChanged = onDragProgressChanged,
                    onDecisionCommitted = onDecisionCommitted
                )
            }
        }
    }
}

@Composable
private fun DeckCard(
    photo: PhotoItem,
    isTop: Boolean,
    entryX: Float,
    topFraction: androidx.compose.runtime.MutableFloatState,
    widthPx: Float,
    thresholdPx: Float,
    liftPx: Float,
    showMetadata: Boolean,
    onToggleMetadata: () -> Unit,
    programmaticDecision: PhotoDecision?,
    onEntryConsumed: () -> Unit,
    onDragProgressChanged: (Float) -> Unit,
    onDecisionCommitted: (PhotoItem, PhotoDecision) -> Unit
) {
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current

    val initialEntry = remember { entryX }
    val offsetX = remember { Animatable(initialEntry) }
    val offsetY = remember { Animatable(0f) }
    val locked = remember { mutableStateOf(false) }

    val latestCommit by rememberUpdatedState(onDecisionCommitted)
    val latestProgress by rememberUpdatedState(onDragProgressChanged)
    val latestConsumed by rememberUpdatedState(onEntryConsumed)

    val fraction: () -> Float = remember(thresholdPx) {
        { (offsetX.value / thresholdPx).coerceIn(-1.25f, 1.25f) }
    }

    suspend fun flingAway(decision: PhotoDecision, durationMs: Int) {
        if (locked.value) return
        locked.value = true
        val target = if (decision == PhotoDecision.KEEP) widthPx * 1.35f else -widthPx * 1.35f
        offsetX.animateTo(target, tween(durationMs, easing = FastOutLinearInEasing))
        latestCommit(photo, decision)
    }

    // Publish drag progress (top card only) without causing recomposition per frame.
    LaunchedEffect(isTop) {
        if (!isTop) return@LaunchedEffect
        var lastBucket = Int.MIN_VALUE
        snapshotFlow { fraction() }.collect { f ->
            topFraction.floatValue = f
            val bucket = (f.coerceIn(-1f, 1f) * 10f).roundToInt()
            if (bucket != lastBucket) {
                lastBucket = bucket
                latestProgress(bucket / 10f)
            }
        }
    }

    // Undo: card flies back in from the side it left.
    LaunchedEffect(Unit) {
        if (initialEntry != 0f) {
            latestConsumed()
            offsetX.animateTo(
                0f,
                spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow)
            )
        }
    }

    // Bottom Keep / Delete buttons.
    LaunchedEffect(programmaticDecision, isTop) {
        if (isTop && programmaticDecision != null && programmaticDecision != PhotoDecision.PENDING) {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            flingAway(programmaticDecision, 230)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .then(
                if (isTop) {
                    Modifier.pointerInput(widthPx, thresholdPx) {
                        val tracker = VelocityTracker()
                        var dragX = 0f
                        var dragY = 0f
                        var crossed = false

                        fun springBack() {
                            scope.launch {
                                launch { offsetY.animateTo(0f, spring(stiffness = Spring.StiffnessMedium)) }
                                offsetX.animateTo(
                                    0f,
                                    spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMedium)
                                )
                            }
                        }

                        detectDragGestures(
                            onDragStart = {
                                if (!locked.value) {
                                    tracker.resetTracking()
                                    dragX = offsetX.value
                                    dragY = offsetY.value
                                    crossed = abs(dragX) >= thresholdPx
                                }
                            },
                            onDrag = { change, amount ->
                                if (!locked.value) {
                                    change.consume()
                                    tracker.addPosition(change.uptimeMillis, change.position)
                                    dragX += amount.x
                                    dragY += amount.y * 0.35f
                                    val x = dragX
                                    val y = dragY
                                    scope.launch(start = CoroutineStart.UNDISPATCHED) {
                                        offsetX.snapTo(x)
                                        offsetY.snapTo(y)
                                    }
                                    val over = abs(x) >= thresholdPx
                                    if (over && !crossed) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    }
                                    crossed = over
                                }
                            },
                            onDragEnd = {
                                if (!locked.value) {
                                    val vx = tracker.calculateVelocity().x
                                    val x = offsetX.value
                                    val keep = x >= thresholdPx ||
                                        (vx > 1100f && x > thresholdPx * 0.3f)
                                    val delete = x <= -thresholdPx ||
                                        (vx < -1100f && x < -thresholdPx * 0.3f)
                                    when {
                                        keep -> scope.launch { flingAway(PhotoDecision.KEEP, 190) }
                                        delete -> scope.launch { flingAway(PhotoDecision.DELETE, 190) }
                                        else -> springBack()
                                    }
                                }
                            },
                            onDragCancel = {
                                if (!locked.value) springBack()
                            }
                        )
                    }
                } else {
                    Modifier
                }
            )
            .graphicsLayer {
                if (isTop) {
                    translationX = offsetX.value
                    translationY = offsetY.value
                    rotationZ = (offsetX.value / widthPx) * 12f
                } else {
                    val a = abs(topFraction.floatValue).coerceIn(0f, 1f)
                    val s = 0.94f + 0.06f * a
                    scaleX = s
                    scaleY = s
                    translationY = liftPx * (1f - a)
                }
            }
    ) {
        PhotoCardSurface(
            photo = photo,
            fraction = if (isTop) fraction else ZERO_FRACTION,
            showMetadata = showMetadata,
            onToggleMetadata = onToggleMetadata
        )
    }
}

private val ZERO_FRACTION: () -> Float = { 0f }

@Composable
private fun PhotoCardSurface(
    photo: PhotoItem,
    fraction: () -> Float,
    showMetadata: Boolean,
    onToggleMetadata: () -> Unit
) {
    val context = LocalContext.current
    val strings = LocalAppStrings.current
    val shape = RoundedCornerShape(28.dp)

    val imageRequest = remember(photo.uri) {
        ImageRequest.Builder(context)
            .data(photo.uri)
            .size(CARD_IMAGE_SIZE_PX)
            .crossfade(false)
            .build()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(shape)
            .background(GraphiteCard)
            .drawWithContent {
                drawContent()
                val f = fraction()
                val color = when {
                    f > 0.04f -> lerp(HairlineBorder, KeepEmerald, f.coerceIn(0f, 1f))
                    f < -0.04f -> lerp(HairlineBorder, DeleteCoral, (-f).coerceIn(0f, 1f))
                    else -> HairlineBorder
                }
                drawRoundRect(
                    color = color,
                    cornerRadius = CornerRadius(28.dp.toPx()),
                    style = Stroke(width = 1.5.dp.toPx())
                )
            }
    ) {
        AsyncImage(
            model = imageRequest,
            contentDescription = photo.displayName,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )

        // Directional tint, drawn only (no recomposition).
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    val f = fraction()
                    if (f > 0.03f) {
                        drawRect(
                            Brush.horizontalGradient(
                                listOf(
                                    KeepEmerald.copy(alpha = 0.30f * f.coerceIn(0f, 1f)),
                                    Color.Transparent
                                )
                            )
                        )
                    } else if (f < -0.03f) {
                        drawRect(
                            Brush.horizontalGradient(
                                listOf(
                                    Color.Transparent,
                                    DeleteCoral.copy(alpha = 0.30f * (-f).coerceIn(0f, 1f))
                                )
                            )
                        )
                    }
                }
        )

        IconButton(
            onClick = onToggleMetadata,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = ObsidianBackground.copy(alpha = 0.55f),
                contentColor = TextPrimary
            ),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(14.dp)
                .size(36.dp)
                .graphicsLayer {
                    alpha = (1f - abs(fraction()) * 4f).coerceIn(0f, 1f)
                }
        ) {
            Icon(
                imageVector = Icons.Outlined.Info,
                contentDescription = strings.togglePhotoInfo,
                modifier = Modifier.size(18.dp)
            )
        }

        // Physical Left / Right alignment so stamps stay opposite the outgoing card edge in both LTR and RTL.
        SwipeStampBadge(
            text = strings.keepStamp,
            subtext = strings.keepStampSub,
            icon = Icons.Rounded.CheckCircle,
            accentColor = KeepEmerald,
            containerColor = KeepEmeraldContainer,
            progress = { fraction().coerceIn(0f, 1f) },
            rotationDegrees = -10f,
            modifier = Modifier
                .align(AbsoluteAlignment.TopLeft)
                .padding(start = 22.dp, top = 26.dp)
        )

        SwipeStampBadge(
            text = strings.deleteStamp,
            subtext = strings.deleteStampSub,
            icon = Icons.Rounded.Delete,
            accentColor = DeleteCoral,
            containerColor = DeleteCoralContainer,
            progress = { (-fraction()).coerceIn(0f, 1f) },
            rotationDegrees = 10f,
            modifier = Modifier
                .align(AbsoluteAlignment.TopRight)
                .padding(end = 22.dp, top = 26.dp)
        )

        AnimatedVisibility(
            visible = showMetadata,
            enter = fadeIn(tween(150)),
            exit = fadeOut(tween(150)),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, ObsidianBackground.copy(alpha = 0.88f))
                        )
                    )
                    .padding(horizontal = 18.dp, vertical = 16.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = photo.displayName,
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Surface(
                            shape = CircleShape,
                            color = GraphiteCard.copy(alpha = 0.88f),
                            border = BorderStroke(1.dp, HairlineBorder)
                        ) {
                            Text(
                                text = FormatUtils.formatBytes(photo.sizeBytes),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    val dimensions = FormatUtils.formatDimensions(photo.width, photo.height)
                    val meta = buildList {
                        add(photo.bucketName)
                        add(
                            FormatUtils.formatPhotoDate(
                                epochMillis = photo.dateTakenMillis,
                                locale = strings.language.toLocale(),
                                unknownFallback = strings.unknownDate
                            )
                        )
                        if (dimensions != null) add(dimensions)
                    }
                    Text(
                        text = meta.joinToString("  •  "),
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun SwipeStampBadge(
    text: String,
    subtext: String,
    icon: ImageVector,
    accentColor: Color,
    containerColor: Color,
    progress: () -> Float,
    rotationDegrees: Float,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .rotate(rotationDegrees)
            .graphicsLayer {
                val p = progress()
                alpha = ((p - 0.06f) * 2.2f).coerceIn(0f, 1f)
                val s = 0.82f + 0.18f * p
                scaleX = s
                scaleY = s
            },
        shape = RoundedCornerShape(18.dp),
        color = containerColor.copy(alpha = 0.92f),
        border = BorderStroke(2.dp, accentColor)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = accentColor
                )
                Text(
                    text = subtext,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextPrimary.copy(alpha = 0.85f)
                )
            }
        }
    }
}
