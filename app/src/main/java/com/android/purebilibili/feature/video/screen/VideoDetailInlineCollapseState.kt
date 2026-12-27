package com.android.purebilibili.feature.video.screen

import android.content.Context
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.DisposableEffect
=======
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.mutableLongStateOf
=======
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.media3.common.Player
=======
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
import androidx.media3.exoplayer.ExoPlayer
import com.android.purebilibili.core.store.PortraitPlayerCollapseMode
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.PresetPrimitiveRenderer
import com.android.purebilibili.core.ui.performance.TrackJankStateFlag
import com.android.purebilibili.core.ui.rememberPresetPrimitiveRenderer
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.video.player.PlayerBackgroundPlaybackSessions
=======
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
import com.android.purebilibili.feature.video.policy.VideoDetailScrollUpdate
import com.android.purebilibili.feature.video.policy.reduceVideoDetailPostScroll
import com.android.purebilibili.feature.video.policy.reduceVideoDetailPreScroll
import com.android.purebilibili.feature.video.policy.shouldSkipGesturePlayerCollapseForLayout
import com.android.purebilibili.feature.video.policy.shouldTrackVideoDetailCollapseMotion
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.flow.Flow
=======
import com.android.purebilibili.navigation3.LocalVideoDetailPredictiveBackFrozen
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.navigation3.LocalVideoDetailPredictiveBackFrozen
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.navigation3.LocalVideoDetailPredictiveBackFrozen
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.navigation3.LocalVideoDetailPredictiveBackFrozen
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.navigation3.LocalVideoDetailPredictiveBackFrozen
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.navigation3.LocalVideoDetailPredictiveBackFrozen
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.flow.collectLatest

@Stable
internal class InlinePortraitPlayerCollapseState(
    initialOffsetPx: Float = 0f,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    initialRestoreRequested: Boolean = false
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
    initialRestoreRequested: Boolean = false,
    private var lastRangePx: Float = 0f,
    private var lastWidthPx: Float = 0f,
    private var lastHeightPx: Float = 0f,
    private var lastExpandedHeightPx: Float = 0f,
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
) {
    var offsetPx by mutableFloatStateOf(initialOffsetPx)
        private set

    var restoreRequested by mutableStateOf(initialRestoreRequested)
        private set

    /**
     * 切页可能让手势范围变小（暂停时评论页可把播放器隐藏到 0）。共享位移因此被收回
     * 到新范围内；这属于布局校正而不是跟手拖动，高度需要用动画过渡而不是瞬间跳。
     */
    var layoutReconciled by mutableStateOf(false)
        private set

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
    internal var visibleOffset: (() -> Float)? = null
    internal var gestureGeneration = 0L
    internal var lastLayoutPaused = false

    // 失效正在吸附的手势，不能在下一页打开后再触发折叠自动暂停或展开续播。
    fun holdForRelatedNavigation() {
        gestureGeneration++
        val visible = dragStartOffset()
        if (visible.isFinite()) offsetPx = visible.coerceAtMost(0f)
        restoreRequested = false
        layoutReconciled = false
    }
    internal var autoPaused by mutableStateOf(false)
    internal var timerVersion = 0L
    internal var onSettled: ((collapsed: Boolean) -> Unit)? = null
    private var boundCid = 0L
    private var lastEnabled: Boolean? = null
    private var pendingFraction: Float? = null
    internal var lastMode: PortraitPlayerCollapseMode? = null

    fun bindMedia(cid: Long) {
        if (cid <= 0L) return
        if (boundCid != 0L && boundCid != cid) reset()
        boundCid = cid
    }

    fun dragStartOffset(): Float =
        if (restoreRequested || layoutReconciled) visibleOffset?.invoke() ?: offsetPx else offsetPx

    fun offsetForLayout(collapseRangePx: Float, expandedHeightPx: Float = 0f): Float {
        val effectiveExpandedHeightPx = expandedHeightPx.takeIf { it > 0f } ?: lastExpandedHeightPx
        val restoredLayout = lastEnabled == null && lastRangePx > 0f
        val expandedLayoutChanged = lastExpandedHeightPx > 0f && effectiveExpandedHeightPx > 0f &&
            effectiveExpandedHeightPx != lastExpandedHeightPx
        val resolved = if (restoredLayout || expandedLayoutChanged || pendingFraction != null) {
            val fraction = pendingFraction ?: if (lastRangePx > 0f) {
                (-offsetPx / lastRangePx).coerceIn(0f, 1f)
            } else 0f
            -fraction * collapseRangePx
        } else {
            offsetPx
        }
        return resolved.coerceIn(-collapseRangePx.coerceAtLeast(0f), 0f)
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
    fun updateOffset(value: Float) {
        offsetPx = value
    }

    fun reset() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        gestureGeneration++
        autoPaused = false
        pendingFraction = null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        gestureGeneration++
        autoPaused = false
        pendingFraction = null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        gestureGeneration++
        autoPaused = false
        pendingFraction = null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        gestureGeneration++
        autoPaused = false
        pendingFraction = null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        gestureGeneration++
        autoPaused = false
        pendingFraction = null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        gestureGeneration++
        autoPaused = false
        pendingFraction = null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        offsetPx = 0f
        restoreRequested = false
        layoutReconciled = false
    }

    /**
     * 简介与评论共享同一段折叠位移。切页只在折叠被关闭时请求动画展开；
     * 新范围更小时仅收回超界位移，避免因为另一个页签的折叠终点不同而整段弹回。
     */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun reconcileLayout(collapseEnabled: Boolean, collapseRangePx: Float) {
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
    fun reconcileLayout(
        collapseEnabled: Boolean,
        collapseRangePx: Float,
        widthPx: Float = 0f,
        heightPx: Float = 0f,
        expandedHeightPx: Float = 0f,
    ) {
        val effectiveExpandedHeightPx = expandedHeightPx.takeIf { it > 0f } ?: lastExpandedHeightPx
        if (lastEnabled == collapseEnabled && lastRangePx == collapseRangePx &&
            lastWidthPx == widthPx && lastHeightPx == heightPx &&
            lastExpandedHeightPx == effectiveExpandedHeightPx
        ) return
        // 重进详情时视频比例或暂停工具栏可能先给出不同范围，恢复态按比例保留收起位置。
        val restoredLayout = lastEnabled == null && lastRangePx > 0f
        gestureGeneration++
        lastEnabled = collapseEnabled
        val windowChanged = lastWidthPx > 0f && widthPx > 0f &&
            (widthPx != lastWidthPx || heightPx != lastHeightPx)
        val expandedLayoutChanged = lastExpandedHeightPx > 0f && effectiveExpandedHeightPx > 0f &&
            effectiveExpandedHeightPx != lastExpandedHeightPx
        // 折叠屏切换中间可能出现零行程，保留上一个有效窗口的比例。
        if (!collapseEnabled) {
            pendingFraction = null
        } else if (restoredLayout || windowChanged || expandedLayoutChanged || pendingFraction != null) {
            val fraction = pendingFraction ?: if (lastRangePx > 0f) {
                (-offsetPx / lastRangePx).coerceIn(0f, 1f)
            } else 0f
            pendingFraction = fraction.takeIf { collapseRangePx <= 0f }
            offsetPx = -fraction * collapseRangePx
            layoutReconciled = false
            restoreRequested = false
        }
        lastRangePx = collapseRangePx
        lastWidthPx = widthPx
        lastHeightPx = heightPx
        lastExpandedHeightPx = effectiveExpandedHeightPx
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
        if (offsetPx >= 0f) return
        if (!collapseEnabled) {
            restore()
            return
        }
        val minOffsetPx = -collapseRangePx.coerceAtLeast(0f)
        if (offsetPx < minOffsetPx) {
            offsetPx = minOffsetPx
            layoutReconciled = true
        }
    }

    fun consumeScroll(update: VideoDetailScrollUpdate?): Float {
        if (update == null || update.consumedDeltaPx == 0f) return 0f
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        gestureGeneration++
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        gestureGeneration++
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        gestureGeneration++
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        gestureGeneration++
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        gestureGeneration++
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        gestureGeneration++
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        restoreRequested = false
        layoutReconciled = false
        offsetPx = update.nextOffsetPx
        return update.consumedDeltaPx
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun restore() {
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
    fun restoreFromUser() {
        restore()
        onSettled?.invoke(false)
    }

    fun restore() {
        gestureGeneration++
        pendingFraction = null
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
        offsetPx = 0f
        restoreRequested = true
        layoutReconciled = false
    }

    companion object {
        val Saver = listSaver<InlinePortraitPlayerCollapseState, Any>(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            save = { listOf(it.offsetPx, it.restoreRequested) },
            restore = {
                InlinePortraitPlayerCollapseState(
                    initialOffsetPx = it[0] as Float,
                    initialRestoreRequested = it[1] as Boolean
                )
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
            save = {
                listOf(
                    it.offsetPx, it.restoreRequested, it.lastRangePx, it.lastWidthPx, it.lastHeightPx,
                    it.boundCid, it.pendingFraction ?: -1f, it.lastMode?.value ?: -1,
                    it.lastExpandedHeightPx,
                )
            },
            restore = {
                InlinePortraitPlayerCollapseState(
                    initialOffsetPx = it[0] as Float,
                    initialRestoreRequested = it[1] as Boolean,
                    lastRangePx = it.getOrNull(2) as? Float ?: 0f,
                    lastWidthPx = it.getOrNull(3) as? Float ?: 0f,
                    lastHeightPx = it.getOrNull(4) as? Float ?: 0f,
                    lastExpandedHeightPx = it.getOrNull(8) as? Float ?: 0f,
                ).also { state ->
                    state.boundCid = it.getOrNull(5) as? Long ?: 0L
                    state.pendingFraction = (it.getOrNull(6) as? Float)?.takeIf { fraction -> fraction >= 0f }
                    state.lastMode = (it.getOrNull(7) as? Int)?.takeIf { mode -> mode >= 0 }
                        ?.let(PortraitPlayerCollapseMode::fromValue)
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
            }
        )
    }
}

@Composable
internal fun rememberInlinePortraitPlayerCollapseState(videoBvid: String) =
    rememberSaveable(videoBvid, saver = InlinePortraitPlayerCollapseState.Saver) {
        InlinePortraitPlayerCollapseState()
    }

private const val VIDEO_DETAIL_COLLAPSE_SIGNAL_IDLE_TIMEOUT_MS = 120L

internal class VideoDetailPhonePlayerCollapse(
    val hidePausedPlayerForComments: Boolean,
    val keepCommentRefreshHostDuringScroll: Boolean,
    val inlinePortraitScrollEnabled: Boolean,
    val inlinePlayerCollapseState: InlinePortraitPlayerCollapseState,
    val expandedPortraitInlineSpec: PortraitInlinePlayerLayoutSpec,
    val compactInlinePlayerForCommentTab: Boolean,
    val collapsedPortraitInlineSpec: PortraitInlinePlayerLayoutSpec,
    val expandedViewportHeight: Dp,
    val collapsedViewportHeight: Dp,
    val collapseRangePx: Float,
    val skipGesturePlayerCollapse: Boolean,
    val isPlayerCollapsed: State<Boolean>,
)

@Composable
internal fun rememberVideoDetailPhonePlayerCollapse(
    currentBvid: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    inlinePlayerCollapseState: InlinePortraitPlayerCollapseState,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    inlinePlayerCollapseState: InlinePortraitPlayerCollapseState,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    inlinePlayerCollapseState: InlinePortraitPlayerCollapseState,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    inlinePlayerCollapseState: InlinePortraitPlayerCollapseState,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    inlinePlayerCollapseState: InlinePortraitPlayerCollapseState,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    inlinePlayerCollapseState: InlinePortraitPlayerCollapseState,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    context: Context,
    player: ExoPlayer,
    isPlaybackPaused: Boolean,
    selectedVideoContentTabIndex: Int,
    isPortraitFullscreenState: State<Boolean>,
    subReplyVisible: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isVerticalVideo: Boolean,
=======
    usesTallRule: Boolean,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    usesTallRule: Boolean,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    usesTallRule: Boolean,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    usesTallRule: Boolean,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    usesTallRule: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    usesTallRule: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    effectiveLayoutWidthDp: Float,
    effectiveLayoutHeightDp: Float,
    isFoldableCoverWindow: Boolean,
    useOfficialInlinePortraitDetailExperience: Boolean,
    suppressPhoneDetailBodyForDirectPortrait: Boolean,
    screenHeightDp: Dp,
    videoHeight: Dp,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    restoreCollapseEvents: Flow<Unit>,
=======
    stackedCompactHeight: Dp? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    stackedCompactHeight: Dp? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    stackedCompactHeight: Dp? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    stackedCompactHeight: Dp? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    stackedCompactHeight: Dp? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    stackedCompactHeight: Dp? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): VideoDetailPhonePlayerCollapse {
    val isPortraitFullscreen by isPortraitFullscreenState
    //  读取竖屏播放器滚动缩小模式
    val portraitPlayerCollapseMode by remember(context) {
        SettingsManager.getPortraitPlayerCollapseMode(context)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    }.collectAsStateWithLifecycle(initialValue = PortraitPlayerCollapseMode.OFF)
    var autoPausedByPlayerCollapse by remember(currentBvid) { mutableStateOf(false) }
    var timerVersionAtCollapse by remember(currentBvid) { mutableLongStateOf(0L) }
    DisposableEffect(player, currentBvid) {
        val listener = object : Player.Listener {
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
                // A later manual pause must regain the normal paused layout.
                if (playWhenReady) autoPausedByPlayerCollapse = false
            }
        }
        player.addListener(listener)
        onDispose { player.removeListener(listener) }
    }
    // 自动暂停只改变播放状态，不切换手势范围、评论隐藏终点或紧凑布局。
    val isPlaybackPausedForInlineLayout = resolveIsPlaybackPausedForInlineLayout(
        isPlaybackPaused = isPlaybackPaused,
        wasAutoPausedByCollapse = autoPausedByPlayerCollapse,
    )
    val hidePausedPlayerForComments = !isPortraitFullscreen &&
        shouldHidePausedInlinePlayerForComments(
            collapseMode = portraitPlayerCollapseMode,
            selectedTabIndex = selectedVideoContentTabIndex,
            isPlaybackPaused = isPlaybackPausedForInlineLayout,
            isCommentThreadVisible = subReplyVisible,
            isVerticalVideo = isVerticalVideo,
        )
    // Miuix 在刷新开关切换时会移动列表节点：任何会让刷新宿主卸载的折叠
    // 都必须等滚动结束再切，否则拖动中的指针输入会被取消。
    val keepCommentRefreshHostDuringScroll =
        rememberPresetPrimitiveRenderer() ==
            PresetPrimitiveRenderer.MIUIX_BRIDGED
    val inlinePortraitScrollEnabled = shouldEnableInlinePortraitScrollTransform(
        collapseMode = portraitPlayerCollapseMode,
        selectedTabIndex = selectedVideoContentTabIndex,
        isVerticalVideo = isVerticalVideo,
        isPlaybackPaused = isPlaybackPausedForInlineLayout,
        isCommentThreadVisible = subReplyVisible,
    )
    val inlinePlayerCollapseState = rememberInlinePortraitPlayerCollapseState(currentBvid)
    // 评论区「一键回顶」时恢复被压缩的播放器(共享事件)。
    LaunchedEffect(inlinePlayerCollapseState) {
        restoreCollapseEvents.collect {
            inlinePlayerCollapseState.restore()
        }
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
    }.collectAsStateWithLifecycle(initialValue = null)
    val mode = portraitPlayerCollapseMode ?: inlinePlayerCollapseState.lastMode ?: PortraitPlayerCollapseMode.OFF
    // 自动暂停只改变播放状态，不切换手势范围、评论隐藏终点或紧凑布局。
    val isPlaybackPausedForInlineLayout = resolveIsPlaybackPausedForInlineLayout(
        isPlaybackPaused = isPlaybackPaused,
        wasAutoPausedByCollapse = inlinePlayerCollapseState.autoPaused,
    )
    val hidePausedPlayerForComments = !isPortraitFullscreen &&
        shouldHidePausedInlinePlayerForComments(
            collapseMode = mode,
            selectedTabIndex = selectedVideoContentTabIndex,
            isPlaybackPaused = isPlaybackPausedForInlineLayout,
            isCommentThreadVisible = subReplyVisible,
            isVerticalVideo = usesTallRule,
        )
    // Miuix 在刷新开关切换时会移动列表节点：任何会让刷新宿主卸载的折叠
    // 都必须等滚动结束再切，否则拖动中的指针输入会被取消。
    val keepCommentRefreshHostDuringScroll = stackedCompactHeight == null &&
        selectedVideoContentTabIndex == 1 && !subReplyVisible &&
        rememberPresetPrimitiveRenderer() == PresetPrimitiveRenderer.MIUIX_BRIDGED
    val inlinePortraitScrollEnabled = shouldEnableInlinePortraitScrollTransform(
        collapseMode = mode,
        selectedTabIndex = selectedVideoContentTabIndex,
        isVerticalVideo = usesTallRule,
        isPlaybackPaused = isPlaybackPausedForInlineLayout,
        isCommentThreadVisible = subReplyVisible,
    )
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
    val expandedPortraitInlineSpec = remember(
        effectiveLayoutWidthDp,
        effectiveLayoutHeightDp,
        isFoldableCoverWindow,
    ) {
        resolvePortraitInlinePlayerLayoutSpec(
            screenWidthDp = effectiveLayoutWidthDp,
            screenHeightDp = effectiveLayoutHeightDp,
            isCollapsed = false,
            isFoldableCoverWindow = isFoldableCoverWindow,
        )
    }
    val compactInlinePlayerForCommentTab =
        shouldUseCompactInlinePortraitPlayerForCommentTab(
            useOfficialInlinePortraitDetailExperience = useOfficialInlinePortraitDetailExperience,
            selectedTabIndex = selectedVideoContentTabIndex,
            isPortraitFullscreen = isPortraitFullscreen,
            isCommentThreadVisible = subReplyVisible,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            collapseMode = portraitPlayerCollapseMode,
            isVerticalVideo = isVerticalVideo,
=======
            collapseMode = mode,
            isVerticalVideo = usesTallRule,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            collapseMode = mode,
            isVerticalVideo = usesTallRule,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            collapseMode = mode,
            isVerticalVideo = usesTallRule,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            collapseMode = mode,
            isVerticalVideo = usesTallRule,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            collapseMode = mode,
            isVerticalVideo = usesTallRule,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            collapseMode = mode,
            isVerticalVideo = usesTallRule,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            isPlaybackPaused = isPlaybackPausedForInlineLayout,
        )
    // 📏 [Collapsing Player] 上滑隐藏播放器逻辑
    val collapsedPortraitInlineSpec = remember(
        effectiveLayoutWidthDp,
        effectiveLayoutHeightDp,
        isFoldableCoverWindow,
    ) {
        resolvePortraitInlinePlayerLayoutSpec(
            screenWidthDp = effectiveLayoutWidthDp,
            screenHeightDp = effectiveLayoutHeightDp,
            isCollapsed = true,
            isFoldableCoverWindow = isFoldableCoverWindow,
        )
    }
    val expandedViewportHeight = when {
        suppressPhoneDetailBodyForDirectPortrait -> screenHeightDp
        useOfficialInlinePortraitDetailExperience -> expandedPortraitInlineSpec.heightDp.dp
        else -> videoHeight
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val standardCollapsedViewportHeight = when {
        hidePausedPlayerForComments -> 56.dp
        useOfficialInlinePortraitDetailExperience -> collapsedPortraitInlineSpec.heightDp.dp
        portraitPlayerCollapseMode != PortraitPlayerCollapseMode.OFF -> 56.dp
        else -> 0.dp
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
    val standardCollapsedViewportHeight = resolvePlayingCollapseHeightDp(
        usesTallRule = usesTallRule,
        expandedHeightDp = expandedViewportHeight.value,
        compactHeightDp = stackedCompactHeight?.value ?: collapsedPortraitInlineSpec.heightDp,
    ).dp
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
    val collapsedViewportHeight = resolveInlinePlayerCollapsedViewportHeightDp(
        standardCollapsedHeightDp = standardCollapsedViewportHeight.value,
        hidePausedPlayerForComments = hidePausedPlayerForComments,
        retainPlayToolbar = true,
    ).dp
    // 两种竖屏内联体验共用同一套位移语义：手势范围始终等于
    // “展开高度 - 当前折叠终点”，高度才能只由共享位移推导且保持连续。
    val collapseRangePx = with(LocalDensity.current) {
        (expandedViewportHeight - collapsedViewportHeight)
            .toPx()
            .coerceAtLeast(0f)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // Hiding increases the gesture range, not the auto-pause threshold;
    // otherwise an automatic pause would look like an expansion and resume itself.
    val autoPauseCollapseRangePx = with(LocalDensity.current) {
        (expandedViewportHeight - standardCollapsedViewportHeight)
            .toPx()
            .coerceAtLeast(0f)
    }
    // 简介与评论共享手势高度；横向切页和列表历史位置不得改写折叠位移。
    // 关闭折叠时动画展开；仅因页签的折叠终点变小而超界的位移只做收回，
    // 由高度动画过渡，不再整段还原成展开态。
    LaunchedEffect(inlinePlayerCollapseState, inlinePortraitScrollEnabled, collapseRangePx) {
        inlinePlayerCollapseState.reconcileLayout(
            collapseEnabled = inlinePortraitScrollEnabled,
            collapseRangePx = collapseRangePx,
        )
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
    // 简介与评论共享手势高度；横向切页和列表历史位置不得改写折叠位移。
    // 关闭折叠时动画展开；仅因页签的折叠终点变小而超界的位移只做收回，
    // 由高度动画过渡，不再整段还原成展开态。
    val widthPx = with(LocalDensity.current) { effectiveLayoutWidthDp.dp.toPx() }
    val heightPx = with(LocalDensity.current) { effectiveLayoutHeightDp.dp.toPx() }
    val expandedHeightPx = with(LocalDensity.current) { expandedViewportHeight.toPx() }
    androidx.compose.runtime.SideEffect {
        if (!isPortraitFullscreen && (portraitPlayerCollapseMode != null || inlinePlayerCollapseState.lastMode != null)) {
            inlinePlayerCollapseState.lastMode = mode
            inlinePlayerCollapseState.reconcileLayout(
                widthPx = widthPx,
                heightPx = heightPx,
                expandedHeightPx = expandedHeightPx,
                collapseEnabled = inlinePortraitScrollEnabled,
                collapseRangePx = collapseRangePx,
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
    }
    var collapseMotionSignalActive by remember(currentBvid) {
        mutableStateOf(false)
    }
    LaunchedEffect(currentBvid, inlinePortraitScrollEnabled, inlinePlayerCollapseState) {
        var previousOffsetPx = inlinePlayerCollapseState.offsetPx
        snapshotFlow { inlinePlayerCollapseState.offsetPx }.collectLatest { currentOffsetPx ->
            val moved = shouldTrackVideoDetailCollapseMotion(
                inlinePortraitScrollEnabled = inlinePortraitScrollEnabled,
                previousOffsetPx = previousOffsetPx,
                currentOffsetPx = currentOffsetPx,
            )
            previousOffsetPx = currentOffsetPx
            collapseMotionSignalActive = moved
            if (moved) {
                kotlinx.coroutines.delay(VIDEO_DETAIL_COLLAPSE_SIGNAL_IDLE_TIMEOUT_MS)
                collapseMotionSignalActive = false
            }
        }
    }
    TrackJankStateFlag(
        stateName = "video_detail:player_swipe_collapse",
        isActive = collapseMotionSignalActive,
    )
    // 顶部材质只在手势实际收起画面后切换，暂停本身不等于已经折叠。
    val isPlayerCollapsed = remember(
        inlinePlayerCollapseState,
        inlinePortraitScrollEnabled,
        collapseRangePx,
        hidePausedPlayerForComments,
    ) {
        derivedStateOf {
            resolveIsPlayerCollapsed(
                swipeHidePlayerEnabled = inlinePortraitScrollEnabled,
                playerHeightOffsetPx = inlinePlayerCollapseState.offsetPx,
                videoHeightPx = collapseRangePx
            )
        }
    }

    // 折叠完全由 nestedScroll 接管，切页不再按简介列表阈值强制同步高度。
    val skipGesturePlayerCollapse = shouldSkipGesturePlayerCollapseForLayout(
        compactForIntroScroll = false,
        compactForCommentTab = compactInlinePlayerForCommentTab,
        hidePausedPlayerForComments = hidePausedPlayerForComments,
        restoreRequested = inlinePlayerCollapseState.restoreRequested,
    )

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 缩小浏览相关/评论时自动暂停（设置默认开启）；仅恢复本功能触发的暂停。
    val pauseOnPlayerCollapseEnabled by remember(context) {
        SettingsManager.getPauseOnPlayerCollapseEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    val playerCollapsedForAutoPause by remember(
        inlinePlayerCollapseState,
        inlinePortraitScrollEnabled,
        autoPauseCollapseRangePx,
        compactInlinePlayerForCommentTab,
    ) {
        derivedStateOf {
            // 暂停会改变手势消费规则，但不会解除评论紧凑布局；两者不能共用判定。
            resolvePlayerCollapsedForAutoPause(
                swipeHidePlayerEnabled = inlinePortraitScrollEnabled,
                playerHeightOffsetPx = inlinePlayerCollapseState.offsetPx,
                videoHeightPx = autoPauseCollapseRangePx,
                compactForCommentTab = compactInlinePlayerForCommentTab,
                restoreRequested = inlinePlayerCollapseState.restoreRequested,
            )
        }
    }
    LaunchedEffect(
        playerCollapsedForAutoPause,
        pauseOnPlayerCollapseEnabled,
        isPortraitFullscreen,
        currentBvid,
    ) {
        if (shouldAutoPauseOnPlayerCollapse(
                autoPauseEnabled = pauseOnPlayerCollapseEnabled,
                isPlayerCollapsed = playerCollapsedForAutoPause,
                isPlaying = player.isPlaying,
                isPortraitFullscreen = isPortraitFullscreen,
            )
        ) {
            timerVersionAtCollapse = PlayerBackgroundPlaybackSessions.timerPauseVersion(player)
            autoPausedByPlayerCollapse = true
            player.pause()
            player.playWhenReady = false
            com.android.purebilibili.core.util.Logger.d(
                "VideoDetailScreen",
                "⏸️ 折叠播放器自动暂停 bvid=$currentBvid"
            )
        } else if (
            shouldAutoResumeOnPlayerExpand(
                autoPauseEnabled = pauseOnPlayerCollapseEnabled,
                isPlayerCollapsed = playerCollapsedForAutoPause,
                wasAutoPausedByCollapse = autoPausedByPlayerCollapse &&
                    timerVersionAtCollapse == PlayerBackgroundPlaybackSessions.timerPauseVersion(player),
                isPortraitFullscreen = isPortraitFullscreen,
            )
        ) {
            autoPausedByPlayerCollapse = false
            player.play()
            com.android.purebilibili.core.util.Logger.d(
                "VideoDetailScreen",
                "▶️ 折叠播放器展开后自动继续播放 bvid=$currentBvid"
            )
        } else if (!playerCollapsedForAutoPause) {
            autoPausedByPlayerCollapse = false
        }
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
    // 仅恢复由缩小播放器触发的暂停，保留用户手动暂停的意图。
    val pauseOnPlayerCollapseEnabled by remember(context) {
        SettingsManager.getPauseOnPlayerCollapseEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = null)
    PlayerCollapsePlaybackEffect(
        state = inlinePlayerCollapseState,
        player = player,
        enabled = pauseOnPlayerCollapseEnabled == true && inlinePortraitScrollEnabled && !isPortraitFullscreen,
    )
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
    return VideoDetailPhonePlayerCollapse(
        hidePausedPlayerForComments = hidePausedPlayerForComments,
        keepCommentRefreshHostDuringScroll = keepCommentRefreshHostDuringScroll,
        inlinePortraitScrollEnabled = inlinePortraitScrollEnabled,
        inlinePlayerCollapseState = inlinePlayerCollapseState,
        expandedPortraitInlineSpec = expandedPortraitInlineSpec,
        compactInlinePlayerForCommentTab = compactInlinePlayerForCommentTab,
        collapsedPortraitInlineSpec = collapsedPortraitInlineSpec,
        expandedViewportHeight = expandedViewportHeight,
        collapsedViewportHeight = collapsedViewportHeight,
        collapseRangePx = collapseRangePx,
        skipGesturePlayerCollapse = skipGesturePlayerCollapse,
        isPlayerCollapsed = isPlayerCollapsed,
    )
}

@Composable
internal fun rememberVideoDetailPhoneNestedScrollConnection(
    collapse: VideoDetailPhonePlayerCollapse,
    isPortraitFullscreenState: State<Boolean>,
    commentListState: LazyListState,
    topOverscrollZoomAllowed: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    topOverscrollZoomState: VideoDetailTopOverscrollZoomState,
): NestedScrollConnection {
    val isPortraitFullscreen by isPortraitFullscreenState
    val inlinePortraitScrollEnabled = collapse.inlinePortraitScrollEnabled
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
    topOverscrollZoomState: VideoDetailTopOverscrollZoomState?,
    scrollTab: Int = 0,
    switchingTabs: Boolean = false,
): NestedScrollConnection {
    val isPortraitFullscreen by isPortraitFullscreenState
    val predictiveBackFrozen = LocalVideoDetailPredictiveBackFrozen.current
    val inlinePortraitScrollEnabled =
        collapse.inlinePortraitScrollEnabled && !switchingTabs && !predictiveBackFrozen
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
    val inlinePlayerCollapseState = collapse.inlinePlayerCollapseState
    val skipGesturePlayerCollapse = collapse.skipGesturePlayerCollapse
    val keepCommentRefreshHostDuringScroll = collapse.keepCommentRefreshHostDuringScroll
    val collapseRangePx = collapse.collapseRangePx
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    return remember(
        inlinePortraitScrollEnabled,
=======
    val connection = remember(
        scrollTab, switchingTabs, inlinePortraitScrollEnabled,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val connection = remember(
        scrollTab, switchingTabs, inlinePortraitScrollEnabled,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val connection = remember(
        scrollTab, switchingTabs, inlinePortraitScrollEnabled,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val connection = remember(
        scrollTab, switchingTabs, inlinePortraitScrollEnabled,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val connection = remember(
        scrollTab, switchingTabs, inlinePortraitScrollEnabled,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val connection = remember(
        scrollTab, switchingTabs, inlinePortraitScrollEnabled,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        isPortraitFullscreen,
        inlinePlayerCollapseState,
        skipGesturePlayerCollapse,
        keepCommentRefreshHostDuringScroll,
        commentListState,
        collapseRangePx,
        topOverscrollZoomAllowed,
        topOverscrollZoomState,
    ) {
        object : NestedScrollConnection {
            private fun expandPlayer(deltaY: Float): Float {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val offsetPx = inlinePlayerCollapseState.offsetPx
=======
                val offsetPx = inlinePlayerCollapseState.dragStartOffset()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                val offsetPx = inlinePlayerCollapseState.dragStartOffset()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val offsetPx = inlinePlayerCollapseState.dragStartOffset()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val offsetPx = inlinePlayerCollapseState.dragStartOffset()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val offsetPx = inlinePlayerCollapseState.dragStartOffset()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val offsetPx = inlinePlayerCollapseState.dragStartOffset()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val update = reduceVideoDetailPostScroll(
                    currentOffsetPx = offsetPx,
                    deltaPx = deltaY,
                    minOffsetPx = minOf(-collapseRangePx, offsetPx),
                    inlinePortraitScrollEnabled = inlinePortraitScrollEnabled,
                    isPortraitFullscreen = isPortraitFullscreen,
                    layoutAlreadyCollapsed = skipGesturePlayerCollapse,
                )
                return inlinePlayerCollapseState.consumeScroll(update)
            }

            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val reverseZoomConsumed = if (topOverscrollZoomAllowed) {
=======
                val reverseZoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                val reverseZoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val reverseZoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val reverseZoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val reverseZoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val reverseZoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    topOverscrollZoomState.consumeReverseDrag(available.y, source)
                } else 0f
                val remainingY = available.y - reverseZoomConsumed
                if (keepCommentRefreshHostDuringScroll && source == NestedScrollSource.UserInput &&
                    remainingY > 0f &&
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    !commentListState.canScrollBackward && inlinePlayerCollapseState.offsetPx < 0f
=======
                    !commentListState.canScrollBackward && inlinePlayerCollapseState.dragStartOffset() < 0f
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    !commentListState.canScrollBackward && inlinePlayerCollapseState.dragStartOffset() < 0f
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    !commentListState.canScrollBackward && inlinePlayerCollapseState.dragStartOffset() < 0f
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    !commentListState.canScrollBackward && inlinePlayerCollapseState.dragStartOffset() < 0f
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    !commentListState.canScrollBackward && inlinePlayerCollapseState.dragStartOffset() < 0f
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    !commentListState.canScrollBackward && inlinePlayerCollapseState.dragStartOffset() < 0f
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                ) {
                    // 同一次拖动反向回顶时，先展开播放器，再交给仍挂载的刷新容器。
                    return Offset(0f, expandPlayer(remainingY))
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val scrollUpdate = reduceVideoDetailPreScroll(
                    currentOffsetPx = inlinePlayerCollapseState.offsetPx,
=======
                val dragOffset = inlinePlayerCollapseState.dragStartOffset()
                val scrollUpdate = reduceVideoDetailPreScroll(
                    currentOffsetPx = dragOffset,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                val dragOffset = inlinePlayerCollapseState.dragStartOffset()
                val scrollUpdate = reduceVideoDetailPreScroll(
                    currentOffsetPx = dragOffset,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val dragOffset = inlinePlayerCollapseState.dragStartOffset()
                val scrollUpdate = reduceVideoDetailPreScroll(
                    currentOffsetPx = dragOffset,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val dragOffset = inlinePlayerCollapseState.dragStartOffset()
                val scrollUpdate = reduceVideoDetailPreScroll(
                    currentOffsetPx = dragOffset,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val dragOffset = inlinePlayerCollapseState.dragStartOffset()
                val scrollUpdate = reduceVideoDetailPreScroll(
                    currentOffsetPx = dragOffset,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val dragOffset = inlinePlayerCollapseState.dragStartOffset()
                val scrollUpdate = reduceVideoDetailPreScroll(
                    currentOffsetPx = dragOffset,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    deltaPx = remainingY,
                    // 切页后位移可能暂时超出新范围；先允许它从当前位置
                    // 平滑回到合法范围，避免手势第一帧被硬夹到新终点。
                    minOffsetPx = minOf(
                        -collapseRangePx,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        inlinePlayerCollapseState.offsetPx,
=======
                        dragOffset,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        dragOffset,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        dragOffset,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        dragOffset,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        dragOffset,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        dragOffset,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    ),
                    inlinePortraitScrollEnabled = inlinePortraitScrollEnabled,
                    isPortraitFullscreen = isPortraitFullscreen,
                    layoutAlreadyCollapsed = skipGesturePlayerCollapse,
                )
                val collapseConsumed = inlinePlayerCollapseState.consumeScroll(scrollUpdate)
                return Offset(0f, reverseZoomConsumed + collapseConsumed)
            }

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                val collapseConsumed = expandPlayer(available.y)
                val leftoverY = available.y - collapseConsumed
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val zoomConsumed = if (topOverscrollZoomAllowed &&
                    !skipGesturePlayerCollapse &&
                    inlinePlayerCollapseState.offsetPx >= -0.5f &&
=======
                val zoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null &&
                    !skipGesturePlayerCollapse &&
                    inlinePlayerCollapseState.dragStartOffset() >= -0.5f &&
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                val zoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null &&
                    !skipGesturePlayerCollapse &&
                    inlinePlayerCollapseState.dragStartOffset() >= -0.5f &&
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val zoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null &&
                    !skipGesturePlayerCollapse &&
                    inlinePlayerCollapseState.dragStartOffset() >= -0.5f &&
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val zoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null &&
                    !skipGesturePlayerCollapse &&
                    inlinePlayerCollapseState.dragStartOffset() >= -0.5f &&
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val zoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null &&
                    !skipGesturePlayerCollapse &&
                    inlinePlayerCollapseState.dragStartOffset() >= -0.5f &&
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val zoomConsumed = if (topOverscrollZoomAllowed && topOverscrollZoomState != null &&
                    !skipGesturePlayerCollapse &&
                    inlinePlayerCollapseState.dragStartOffset() >= -0.5f &&
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    leftoverY > 0f
                ) {
                    topOverscrollZoomState.accumulateTopOverscroll(leftoverY, source)
                } else 0f
                return Offset(0f, collapseConsumed + zoomConsumed)
            }

            override suspend fun onPreFling(
                available: androidx.compose.ui.unit.Velocity,
            ): androidx.compose.ui.unit.Velocity {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                if (topOverscrollZoomAllowed) {
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    topOverscrollZoomState.releaseDragIfActive(available.y)
                }
                return androidx.compose.ui.unit.Velocity.Zero
            }

            override suspend fun onPostFling(
                consumed: androidx.compose.ui.unit.Velocity,
                available: androidx.compose.ui.unit.Velocity,
            ): androidx.compose.ui.unit.Velocity {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                if (topOverscrollZoomAllowed) {
                    val playerExpanded = !skipGesturePlayerCollapse &&
                        inlinePlayerCollapseState.offsetPx >= -0.5f
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
                    val playerExpanded = !skipGesturePlayerCollapse &&
                        inlinePlayerCollapseState.dragStartOffset() >= -0.5f
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
                    val playerExpanded = !skipGesturePlayerCollapse &&
                        inlinePlayerCollapseState.dragStartOffset() >= -0.5f
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
                    val playerExpanded = !skipGesturePlayerCollapse &&
                        inlinePlayerCollapseState.dragStartOffset() >= -0.5f
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
                    val playerExpanded = !skipGesturePlayerCollapse &&
                        inlinePlayerCollapseState.dragStartOffset() >= -0.5f
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
                    val playerExpanded = !skipGesturePlayerCollapse &&
                        inlinePlayerCollapseState.dragStartOffset() >= -0.5f
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                if (topOverscrollZoomAllowed && topOverscrollZoomState != null) {
                    val playerExpanded = !skipGesturePlayerCollapse &&
                        inlinePlayerCollapseState.dragStartOffset() >= -0.5f
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    topOverscrollZoomState.onFlingAtTop(
                        remainingVelocityY = available.y,
                        allowFlingImpulse = playerExpanded,
                    )
                }
                return androidx.compose.ui.unit.Velocity.Zero
            }
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
    return rememberPlayerCollapseFlingConnection(
        connection, inlinePlayerCollapseState, collapseRangePx,
        inlinePortraitScrollEnabled && !isPortraitFullscreen && !skipGesturePlayerCollapse,
    )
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
