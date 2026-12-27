package com.android.purebilibili.feature.home.components.cards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.MediaContrastPalette
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppText

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 时长按实际宽度预留空间，窄卡片把统计移到时长上方。 */
=======
/** 先测量统计的真实宽度，再决定是否分行，避免窄卡片里两者重叠。 */
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 先测量统计的真实宽度，再决定是否分行，避免窄卡片里两者重叠。 */
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 先测量统计的真实宽度，再决定是否分行，避免窄卡片里两者重叠。 */
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 先测量统计的真实宽度，再决定是否分行，避免窄卡片里两者重叠。 */
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 先测量统计的真实宽度，再决定是否分行，避免窄卡片里两者重叠。 */
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 先测量统计的真实宽度，再决定是否分行，避免窄卡片里两者重叠。 */
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
internal fun VideoCardCoverMetadataLayout(
    durationAtEnd: Boolean,
    modifier: Modifier = Modifier,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    keepStatsAtBottom: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    keepStatsAtBottom: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    keepStatsAtBottom: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    keepStatsAtBottom: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    keepStatsAtBottom: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    keepStatsAtBottom: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    stats: @Composable () -> Unit,
    duration: @Composable () -> Unit,
) {
    Layout(
        modifier = modifier,
        content = {
            Box { stats() }
            Box { duration() }
        },
    ) { measurables, constraints ->
        val spacing = 6.dp.roundToPx()
        val durationPlaceable = measurables[1].measure(constraints.copy(minWidth = 0, minHeight = 0))
        val hasDuration = durationPlaceable.width > 0
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val statsWidth = if (!hasDuration) constraints.maxWidth else {
            (constraints.maxWidth - spacing - durationPlaceable.width).coerceAtLeast(0)
        }
        val stack = hasDuration &&
            measurables[0].maxIntrinsicWidth(constraints.maxHeight) > statsWidth
        val statsHeight = if (stack && constraints.hasBoundedHeight) {
            constraints.maxHeight - durationPlaceable.height
=======
        val statsMaxHeight = if (constraints.hasBoundedHeight) {
            (constraints.maxHeight - durationPlaceable.height).coerceAtLeast(0)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val statsMaxHeight = if (constraints.hasBoundedHeight) {
            (constraints.maxHeight - durationPlaceable.height).coerceAtLeast(0)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val statsMaxHeight = if (constraints.hasBoundedHeight) {
            (constraints.maxHeight - durationPlaceable.height).coerceAtLeast(0)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val statsMaxHeight = if (constraints.hasBoundedHeight) {
            (constraints.maxHeight - durationPlaceable.height).coerceAtLeast(0)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val statsMaxHeight = if (constraints.hasBoundedHeight) {
            (constraints.maxHeight - durationPlaceable.height).coerceAtLeast(0)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val statsMaxHeight = if (constraints.hasBoundedHeight) {
            (constraints.maxHeight - durationPlaceable.height).coerceAtLeast(0)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        } else {
            constraints.maxHeight
        }
        val statsPlaceable = measurables[0].measure(
            constraints.copy(
                minWidth = 0,
                minHeight = 0,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                maxWidth = if (stack) constraints.maxWidth else statsWidth,
                maxHeight = statsHeight,
            ),
        )
        val height = if (stack) statsPlaceable.height + durationPlaceable.height
            else maxOf(statsPlaceable.height, durationPlaceable.height)
        layout(constraints.maxWidth, constraints.constrainHeight(height)) {
            statsPlaceable.placeRelative(0, if (stack) 0 else (height - statsPlaceable.height) / 2)
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                maxWidth = constraints.maxWidth,
                maxHeight = statsMaxHeight,
            ),
        )
        val statsWidth = if (!hasDuration) constraints.maxWidth else {
            (constraints.maxWidth - spacing - durationPlaceable.width).coerceAtLeast(0)
        }
        val stack = hasDuration && statsPlaceable.width > statsWidth
        val height = if (stack) statsPlaceable.height + durationPlaceable.height
            else maxOf(statsPlaceable.height, durationPlaceable.height)
        layout(constraints.maxWidth, constraints.constrainHeight(height)) {
            val statsY = when {
                !stack -> (height - statsPlaceable.height) / 2
                keepStatsAtBottom -> durationPlaceable.height
                else -> 0
            }
            statsPlaceable.placeRelative(0, statsY)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            durationPlaceable.placeRelative(
                x = when {
                    durationAtEnd -> constraints.maxWidth - durationPlaceable.width
                    stack || statsPlaceable.width == 0 -> 0
                    else -> statsPlaceable.width + spacing
                },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                y = if (stack) statsPlaceable.height else (height - durationPlaceable.height) / 2,
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                y = when {
                    !stack -> (height - durationPlaceable.height) / 2
                    keepStatsAtBottom -> 0
                    else -> statsPlaceable.height
                },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
        }
    }
}

@Composable
@OptIn(ExperimentalLayoutApi::class)
internal fun VideoCardCoverStatsRow(content: @Composable () -> Unit) {
    FlowRow(
        itemVerticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacingTokens.ExtraSmall + AppSpacingTokens.Micro),
        verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Micro),
    ) {
        content()
    }
}

@Composable
internal fun VideoCardCoverStatLabel(
    icon: ImageVector,
    text: String,
    textStyle: TextStyle,
    alpha: Float,
) {
    AppIcon(
        imageVector = icon,
        contentDescription = null,
        modifier = Modifier.size(AppSpacingTokens.Small + AppSpacingTokens.Micro),
        tint = MediaContrastPalette.Foreground.copy(alpha = alpha),
    )
    AppText(
        text = text,
        color = MediaContrastPalette.Foreground.copy(alpha = alpha),
        fontSize = MaterialTheme.typography.labelSmall.fontSize,
        fontWeight = FontWeight.Medium,
        style = textStyle,
        maxLines = 1,
        softWrap = false,
    )
}

@Composable
internal fun PersonalVideoCardCoverMetadata(
    playText: String,
    danmakuText: String,
    textStyle: TextStyle,
    modifier: Modifier = Modifier,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    duration: @Composable () -> Unit,
) {
    VideoCardCoverMetadataLayout(
        durationAtEnd = true,
        modifier = modifier,
        stats = {
            if (playText.isNotEmpty() || danmakuText.isNotEmpty()) {
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    stackStatsAboveDuration: Boolean = false,
    keepStatsAtBottom: Boolean = false,
    duration: @Composable () -> Unit,
) {
    val hasStats = playText.isNotEmpty() || danmakuText.isNotEmpty()
    if (stackStatsAboveDuration && hasStats) {
        Column(
            modifier = modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Micro),
        ) {
            HorizontalVideoStatRow(
                playText = playText,
                danmakuText = danmakuText,
                contentColor = MediaContrastPalette.Foreground,
                textStyle = textStyle,
                modifier = Modifier.fillMaxWidth(),
            )
            Box(modifier = Modifier.align(Alignment.End)) {
                duration()
            }
        }
        return
    }
    VideoCardCoverMetadataLayout(
        durationAtEnd = true,
        keepStatsAtBottom = keepStatsAtBottom,
        modifier = modifier,
        stats = {
            if (hasStats) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                HorizontalVideoStatRow(
                    playText = playText,
                    danmakuText = danmakuText,
                    contentColor = MediaContrastPalette.Foreground,
                    textStyle = textStyle,
                )
            }
        },
        duration = duration,
    )
}
