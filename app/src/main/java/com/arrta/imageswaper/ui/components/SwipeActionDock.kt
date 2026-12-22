package com.arrta.imageswaper.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.arrta.imageswaper.ui.i18n.LocalAppStrings
import com.arrta.imageswaper.ui.theme.DeleteCoral
import com.arrta.imageswaper.ui.i18n.LocalAppStrings
import com.arrta.imageswaper.ui.theme.DeleteCoralContainer
import com.arrta.imageswaper.ui.theme.GraphiteCard
import com.arrta.imageswaper.ui.theme.GraphiteElevated
import com.arrta.imageswaper.ui.theme.HairlineBorder
import com.arrta.imageswaper.ui.theme.KeepEmerald
import com.arrta.imageswaper.ui.theme.KeepEmeraldContainer
import com.arrta.imageswaper.ui.theme.TextMuted
import com.arrta.imageswaper.ui.theme.TextSecondary
import com.arrta.imageswaper.ui.theme.UndoAmber
import com.arrta.imageswaper.ui.theme.UndoAmberContainer

@Composable
fun SwipeActionDock(
    canUndo: Boolean,
    enabled: Boolean,
    dragDirectionHint: Float, // -1f (left/delete) .. 0f .. +1f (right/keep)
    onUndoClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onKeepClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    val deleteHighlight = (-dragDirectionHint).coerceIn(0f, 1f)
    val keepHighlight = dragDirectionHint.coerceIn(0f, 1f)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        color = GraphiteCard.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, HairlineBorder),
        tonalElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DockActionButton(
                icon = Icons.AutoMirrored.Rounded.Undo,
                label = strings.undo,
                buttonSize = 52.dp,
                iconSize = 22.dp,
                enabled = enabled && canUndo,
                activeProgress = 0f,
                baseContainer = if (canUndo) UndoAmberContainer.copy(alpha = 0.7f) else GraphiteElevated,
                activeContainer = UndoAmber,
                baseContent = if (canUndo) UndoAmber else TextMuted,
                activeContent = Color(0xFF1F1602),
                borderColor = if (canUndo) UndoAmber.copy(alpha = 0.45f) else HairlineBorder,
                onClick = onUndoClick
            )

            DockActionButton(
                icon = Icons.Rounded.DeleteOutline,
                label = strings.delete,
                buttonSize = 68.dp,
                iconSize = 30.dp,
                enabled = enabled,
                activeProgress = deleteHighlight,
                baseContainer = DeleteCoralContainer.copy(alpha = 0.85f),
                activeContainer = DeleteCoral,
                baseContent = DeleteCoral,
                activeContent = Color(0xFF28050E),
                borderColor = DeleteCoral.copy(alpha = 0.55f + 0.45f * deleteHighlight),
                onClick = onDeleteClick
            )

            DockActionButton(
                icon = Icons.Rounded.Check,
                label = strings.keep,
                buttonSize = 68.dp,
                iconSize = 30.dp,
                enabled = enabled,
                activeProgress = keepHighlight,
                baseContainer = KeepEmeraldContainer.copy(alpha = 0.85f),
                activeContainer = KeepEmerald,
                baseContent = KeepEmerald,
                activeContent = Color(0xFF042219),
                borderColor = KeepEmerald.copy(alpha = 0.55f + 0.45f * keepHighlight),
                onClick = onKeepClick
            )
        }
    }
}

@Composable
private fun DockActionButton(
    icon: ImageVector,
    label: String,
    buttonSize: Dp,
    iconSize: Dp,
    enabled: Boolean,
    activeProgress: Float,
    baseContainer: Color,
    activeContainer: Color,
    baseContent: Color,
    activeContent: Color,
    borderColor: Color,
    onClick: () -> Unit
) {
    val isHighlighted = activeProgress > 0.35f
    val containerColor by animateColorAsState(
        targetValue = if (isHighlighted) activeContainer else baseContainer,
        animationSpec = tween(140),
        label = "dockContainer"
    )
    val contentColor by animateColorAsState(
        targetValue = if (isHighlighted) activeContent else baseContent,
        animationSpec = tween(140),
        label = "dockContent"
    )
    val scale by animateFloatAsState(
        targetValue = 1f + (activeProgress * 0.12f),
        animationSpec = tween(120),
        label = "dockScale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.alpha(if (enabled) 1f else 0.45f)
    ) {
        Surface(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier
                .size(buttonSize)
                .scale(scale),
            shape = CircleShape,
            color = containerColor,
            contentColor = contentColor,
            border = BorderStroke(1.5.dp, borderColor)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (isHighlighted) baseContent else TextSecondary
        )
    }
}
