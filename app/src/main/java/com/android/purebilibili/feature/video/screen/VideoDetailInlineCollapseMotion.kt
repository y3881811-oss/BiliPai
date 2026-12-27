package com.android.purebilibili.feature.video.screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.motion.AppMotionEasing
import com.android.purebilibili.feature.video.policy.resolveVideoDetailCollapseProgress
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

internal class InlinePlayerCollapseMotion(
    val progress: State<Float>,
    val viewportHeight: State<Dp>,
)

@Composable
internal fun rememberPhoneInlinePlayerHeight(
    collapseMotion: InlinePlayerCollapseMotion,
    topInset: Dp,
    theaterActive: Boolean,
    expandForSharedReturn: Boolean,
    windowHeightDp: Float,
    targetExpandedHeight: Dp,
    displayedExpandedHeight: State<Dp>,
): State<Dp> {
    val theaterStageHeight = if (theaterActive) {
        animateDpAsState(
            targetValue = resolvePhoneTheaterStageHeightDp(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                baseInlineHeightDp = collapseMotion.viewportHeight.value.value,
                screenHeightDp = windowHeightDp.toInt(),
                isTheaterMode = !expandForSharedReturn && collapseMotion.progress.value == 0f,
=======
                baseInlineHeightDp = targetExpandedHeight.value,
                screenHeightDp = windowHeightDp.toInt(),
                isTheaterMode = !expandForSharedReturn,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                baseInlineHeightDp = targetExpandedHeight.value,
                screenHeightDp = windowHeightDp.toInt(),
                isTheaterMode = !expandForSharedReturn,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                baseInlineHeightDp = targetExpandedHeight.value,
                screenHeightDp = windowHeightDp.toInt(),
                isTheaterMode = !expandForSharedReturn,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                baseInlineHeightDp = targetExpandedHeight.value,
                screenHeightDp = windowHeightDp.toInt(),
                isTheaterMode = !expandForSharedReturn,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                baseInlineHeightDp = targetExpandedHeight.value,
                screenHeightDp = windowHeightDp.toInt(),
                isTheaterMode = !expandForSharedReturn,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                baseInlineHeightDp = targetExpandedHeight.value,
                screenHeightDp = windowHeightDp.toInt(),
                isTheaterMode = !expandForSharedReturn,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            ).dp,
            label = "phoneTheaterStageHeight",
        )
    } else null
    return remember(
        collapseMotion, topInset, theaterStageHeight, expandForSharedReturn,
        targetExpandedHeight, displayedExpandedHeight,
    ) {
        derivedStateOf {
            val collapseProgress = collapseMotion.progress.value
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            if (theaterStageHeight != null && !expandForSharedReturn && collapseProgress == 0f) {
                theaterStageHeight.value + topInset
            } else {
                val viewportAdjustment = displayedExpandedHeight.value - targetExpandedHeight
                collapseMotion.viewportHeight.value + viewportAdjustment * (1f - collapseProgress) + topInset
            }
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
            val expanded = if (theaterStageHeight != null && !expandForSharedReturn) {
                theaterStageHeight.value
            } else displayedExpandedHeight.value
            // 剧场额外高度也随手势收起，不能在第一像素拖动时整段消失。
            val viewportAdjustment = expanded - targetExpandedHeight
            collapseMotion.viewportHeight.value + viewportAdjustment * (1f - collapseProgress) + topInset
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
        }
    }
}

private data class InlinePlayerCollapseTarget(
    val progress: Float,
    val heightDp: Float,
    val animate: Boolean,
)

/** 跟手位移直接供布局/绘制读取；只有恢复与布局校正启动动画，不订阅整页重组。 */
@Composable
internal fun rememberInlinePlayerCollapseMotion(
    collapseState: InlinePortraitPlayerCollapseState,
    expandedHeight: Dp,
    collapseRangePx: Float,
    compactForCommentTab: Boolean,
    hidePausedPlayerForComments: Boolean,
    isPortraitFullscreen: Boolean,
    expandForSharedReturn: Boolean,
    durationMillis: Int,
): InlinePlayerCollapseMotion {
    val density = LocalDensity.current
    val commentProgress = animateFloatAsState(
        targetValue = if (compactForCommentTab) 1f else 0f,
        animationSpec = tween(durationMillis, easing = AppMotionEasing.M1Standard),
        label = "inline_portrait_comment_tab_collapse",
    )
    val target = remember(
        collapseState, expandedHeight, collapseRangePx, hidePausedPlayerForComments,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        isPortraitFullscreen, expandForSharedReturn, density, commentProgress,
    ) {
        derivedStateOf {
            val offset = if (isPortraitFullscreen) 0f else collapseState.offsetPx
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
        isPortraitFullscreen, expandForSharedReturn, density, commentProgress, durationMillis,
    ) {
        derivedStateOf {
            val offset = if (isPortraitFullscreen) {
                0f
            } else {
                collapseState.offsetForLayout(
                    collapseRangePx = collapseRangePx,
                    expandedHeightPx = with(density) { expandedHeight.toPx() },
                )
            }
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
            InlinePlayerCollapseTarget(
                progress = resolvePlayerCollapseProgressForLayout(
                    manualOrCompactCollapseProgress = resolveInlinePortraitPlayerCollapseProgress(
                        manualCollapseProgress = resolveVideoDetailCollapseProgress(
                            playerHeightOffsetPx = offset,
                            collapseRangePx = collapseRangePx,
                            isPortraitFullscreen = isPortraitFullscreen,
                        ),
                        compactForCommentTabProgress = commentProgress.value,
                        restoreRequested = collapseState.restoreRequested,
                        hidePausedPlayerForComments = hidePausedPlayerForComments,
                    ),
                    expandForSharedReturn = expandForSharedReturn,
                ),
                heightDp = if (expandForSharedReturn || isPortraitFullscreen) expandedHeight.value
                    else (expandedHeight + with(density) { offset.toDp() })
                        .coerceIn(0.dp, expandedHeight).value,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                animate = !expandForSharedReturn && !isPortraitFullscreen &&
=======
                animate = durationMillis > 0 && !expandForSharedReturn && !isPortraitFullscreen &&
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                animate = durationMillis > 0 && !expandForSharedReturn && !isPortraitFullscreen &&
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                animate = durationMillis > 0 && !expandForSharedReturn && !isPortraitFullscreen &&
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                animate = durationMillis > 0 && !expandForSharedReturn && !isPortraitFullscreen &&
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                animate = durationMillis > 0 && !expandForSharedReturn && !isPortraitFullscreen &&
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                animate = durationMillis > 0 && !expandForSharedReturn && !isPortraitFullscreen &&
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    (collapseState.restoreRequested || collapseState.layoutReconciled),
            )
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val progress = remember(collapseState) {
        Animatable(Snapshot.withoutReadObservation { target.value.progress })
    }
    val height = remember(collapseState) {
        Animatable(Snapshot.withoutReadObservation { target.value.heightDp })
    }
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
    val progress = remember(collapseState, expandedHeight, density) {
        Animatable(Snapshot.withoutReadObservation { target.value.progress })
    }
    val height = remember(collapseState, expandedHeight, density) {
        Animatable(Snapshot.withoutReadObservation { target.value.heightDp })
    }
    DisposableEffect(collapseState, height, expandedHeight, density, durationMillis) {
        if (durationMillis > 0) {
            collapseState.visibleOffset = {
                with(density) { (height.value - expandedHeight.value).dp.toPx().coerceAtMost(0f) }
            }
        }
        onDispose { collapseState.visibleOffset = null }
    }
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
    LaunchedEffect(target, durationMillis) {
        snapshotFlow { target.value }.collectLatest { next ->
            if (next.animate) {
                coroutineScope {
                    launch { progress.animateTo(next.progress, tween(durationMillis, easing = AppMotionEasing.M1Standard)) }
                    launch { height.animateTo(next.heightDp, tween(durationMillis, easing = AppMotionEasing.M1Standard)) }
                }
            } else {
                progress.snapTo(next.progress)
                height.snapTo(next.heightDp)
            }
        }
    }
    return remember(target, progress, height) {
        InlinePlayerCollapseMotion(
            progress = derivedStateOf { if (target.value.animate) progress.value else target.value.progress },
            viewportHeight = derivedStateOf { (if (target.value.animate) height.value else target.value.heightDp).dp },
        )
    }
}
