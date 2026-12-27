package com.android.purebilibili.navigation3

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.input.nestedscroll.nestedScroll
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.input.nestedscroll.nestedScroll
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChangeIgnoreConsumed
import androidx.compose.ui.input.pointer.util.VelocityTracker
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import top.yukonga.miuix.kmp.nav.gesture.NavFreeDragDriver
import kotlin.math.abs
import kotlin.math.hypot

/**
 * 视频详情页与静止导航宿主之间共享的自由跟手区域状态。
 *
 * 指针识别器运行在静止外层（位于 `graphicsLayer` 缩放/平移之上），避免坐标逆变换抖动；
 * 详情页内部通过此对象实时上报播放器底边、允许的触发方向与子列表未消费的越界滚动量。
 */
@Stable
internal class VideoFreeDragRegionState {
    var enabled: Boolean = false
    var playerBottomPx: Int = 0
    var allowHorizontalSwipe: Boolean = false
<<<<<<< HEAD
<<<<<<< HEAD
    var allowPullDown: Boolean = false
<<<<<<< HEAD
=======
    var allowBottomSwipeUp: Boolean = false
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    var pointerBelowPlayer: Boolean = false
    var postScrollUnconsumedX: Float = 0f
    var postScrollUnconsumedY: Float = 0f
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var horizontalSwipeMode: FreeDragHorizontalSwipeMode = FreeDragHorizontalSwipeMode.BIDIRECTIONAL
    var allowPullDown: Boolean = false
    var allowBottomSwipeUp: Boolean = false
    var pointerBelowPlayer: Boolean = false
    var postScrollUnconsumedX: Float = 0f
    var postScrollUnconsumedY: Float = 0f
    private var suppressCount: Int = 0

    val isSuppressed: Boolean
        get() = suppressCount > 0

    val isEffectivelyEnabled: Boolean
        get() = enabled && !isSuppressed

    fun acquireSuppression() {
        suppressCount += 1
    }

    fun releaseSuppression() {
        if (suppressCount > 0) suppressCount -= 1
    }

    fun applyPolicy(policy: PageFreeDragPolicy) {
        enabled = policy.enabled
        playerBottomPx = 0
        allowHorizontalSwipe = policy.allowHorizontalSwipe
        horizontalSwipeMode = policy.horizontalSwipeMode
        allowPullDown = policy.allowPullDown
        allowBottomSwipeUp = policy.allowBottomSwipeUp
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    fun resetPostScroll() {
        postScrollUnconsumedX = 0f
        postScrollUnconsumedY = 0f
    }

    fun clear() {
        enabled = false
        playerBottomPx = 0
        allowHorizontalSwipe = false
<<<<<<< HEAD
<<<<<<< HEAD
        allowPullDown = false
<<<<<<< HEAD
=======
        allowBottomSwipeUp = false
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        horizontalSwipeMode = FreeDragHorizontalSwipeMode.BIDIRECTIONAL
        allowPullDown = false
        allowBottomSwipeUp = false
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        horizontalSwipeMode = FreeDragHorizontalSwipeMode.BIDIRECTIONAL
        allowPullDown = false
        allowBottomSwipeUp = false
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        pointerBelowPlayer = false
        resetPostScroll()
    }
}

internal val LocalVideoFreeDragRegionState = staticCompositionLocalOf<VideoFreeDragRegionState?> { null }

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 在页内局部模式（搜索、图片预览、输入态、弹层等）激活期间临时抑制自由跟手返回。 */
@Composable
internal fun SuppressPageFreeDragReturn(suppressed: Boolean) {
    val region = LocalVideoFreeDragRegionState.current ?: return
    DisposableEffect(region, suppressed) {
        if (suppressed) {
            region.acquireSuppression()
            onDispose { region.releaseSuppression() }
        } else {
            onDispose { }
        }
    }
}

/** 为带 HorizontalPager / LazyRow / LazyColumn 的非媒体页挂接边界越界滚动观察器。 */
@Composable
internal fun Modifier.pageFreeDragNestedScroll(): Modifier {
    val region = LocalVideoFreeDragRegionState.current ?: return this
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val observer = remember(region, isRtl) { createVideoFreeDragNestedScrollObserver(region, isRtl) }
    return this.nestedScroll(observer)
}

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal enum class VideoFreeDragArbitrationResult {
    Continue,
    Claim,
    Yield,
}

/**
 * 纯函数仲裁：决定视频详情页内的非播放器区触摸是否应接管为 360° 自由跟手返回。
 *
 * - 播放器区域内（`downY <= playerBottomPx`）直接让出，确保横滑进度、纵滑亮度/音量零冲突；
 * - 向上滑动（浏览简介/评论）直接让出；
 * - 子容器未消费（如标签栏、操作栏）时达到阈值立即接管；
 * - 子容器已消费（`HorizontalPager` / `LazyColumn` / `LazyRow`）时仅在 `NestedScrollConnection.onPostScroll`
 *   上报到达滚动边界后的未消费余量时接管，避免误抢页签切换或剧集横滑。
 */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
internal const val FREE_DRAG_BOTTOM_SWIPE_UP_EDGE_DP = 64f

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal const val FREE_DRAG_BOTTOM_SWIPE_UP_EDGE_DP = 64f

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal const val FREE_DRAG_BOTTOM_SWIPE_UP_EDGE_DP = 64f

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun resolveVideoFreeDragClaim(
    enabled: Boolean,
    downY: Float,
    playerBottomPx: Int,
    totalDx: Float,
    totalDy: Float,
    touchSlop: Float,
    childConsumed: Boolean,
    allowHorizontalSwipe: Boolean,
    allowPullDown: Boolean,
    postScrollUnconsumedX: Float,
    postScrollUnconsumedY: Float,
    density: Float,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    allowBottomSwipeUp: Boolean = false,
    hostHeightPx: Float = 0f,
    downLocalY: Float = downY,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    allowBottomSwipeUp: Boolean = false,
    hostHeightPx: Float = 0f,
    downLocalY: Float = downY,
    horizontalSwipeMode: FreeDragHorizontalSwipeMode = FreeDragHorizontalSwipeMode.BIDIRECTIONAL,
    isRtl: Boolean = false,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): VideoFreeDragArbitrationResult {
    if (!enabled) return VideoFreeDragArbitrationResult.Yield
    if (playerBottomPx > 0 && downY <= playerBottomPx.toFloat()) {
        return VideoFreeDragArbitrationResult.Yield
    }
    if (!totalDx.isFinite() || !totalDy.isFinite()) return VideoFreeDragArbitrationResult.Yield
    val safeSlop = touchSlop.coerceAtLeast(1f)
    val absX = abs(totalDx)
    val absY = abs(totalDy)
    val dist = hypot(totalDx, totalDy)
    if (dist < safeSlop) return VideoFreeDragArbitrationResult.Continue

    val isHorizontal = absX >= absY * 1.1f
    val isDownward = totalDy > 0f && absY >= absX * 1.1f
    val isUpward = totalDy < 0f && absY >= absX * 1.1f
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    if (isUpward) return VideoFreeDragArbitrationResult.Yield
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    if (isUpward) {
        val safeDensity = density.coerceAtLeast(1f)
        val inBottomSwipeZone = allowBottomSwipeUp &&
            hostHeightPx > 0f &&
            downLocalY >= hostHeightPx - FREE_DRAG_BOTTOM_SWIPE_UP_EDGE_DP * safeDensity
        return if (inBottomSwipeZone) {
            VideoFreeDragArbitrationResult.Claim
        } else {
            VideoFreeDragArbitrationResult.Yield
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35

    if (!childConsumed) {
        if (isHorizontal && allowHorizontalSwipe) return VideoFreeDragArbitrationResult.Claim
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    val horizontalDirectionAllowed = allowHorizontalSwipe && when (horizontalSwipeMode) {
        FreeDragHorizontalSwipeMode.NONE -> false
        FreeDragHorizontalSwipeMode.BIDIRECTIONAL -> true
        FreeDragHorizontalSwipeMode.START_TO_END -> if (isRtl) totalDx < 0f else totalDx > 0f
    }

    if (!childConsumed) {
        if (isHorizontal && horizontalDirectionAllowed) return VideoFreeDragArbitrationResult.Claim
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (isDownward && allowPullDown) return VideoFreeDragArbitrationResult.Claim
        return if (dist > safeSlop * 2f) {
            VideoFreeDragArbitrationResult.Yield
        } else {
            VideoFreeDragArbitrationResult.Continue
        }
    }

    val boundarySlop = 6f * density.coerceAtLeast(1f)
<<<<<<< HEAD
<<<<<<< HEAD
    if (isHorizontal && allowHorizontalSwipe &&
=======
    if (isHorizontal && horizontalDirectionAllowed &&
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    if (isHorizontal && horizontalDirectionAllowed &&
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        abs(postScrollUnconsumedX) >= boundarySlop &&
        postScrollUnconsumedX * totalDx > 0f
    ) {
        return VideoFreeDragArbitrationResult.Claim
    }
    if (isDownward && allowPullDown && postScrollUnconsumedY >= boundarySlop) {
        return VideoFreeDragArbitrationResult.Claim
    }
    if (abs(postScrollUnconsumedX) < 0.5f && abs(postScrollUnconsumedY) < 0.5f && dist > safeSlop * 1.6f) {
        return VideoFreeDragArbitrationResult.Yield
    }
    return VideoFreeDragArbitrationResult.Continue
}

/**
<<<<<<< HEAD
<<<<<<< HEAD
 * 挂在视频详情页内容容器上的轻量嵌套滚动观察器：
=======
 * 挂在页面内容容器上的轻量嵌套滚动观察器：
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * 挂在页面内容容器上的轻量嵌套滚动观察器：
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 * 仅在触摸起点位于播放器下方且功能开启时，记录 `HorizontalPager` / `LazyColumn` / `LazyRow`
 * 到达边界后未消费的滚动余量，供外层静止识别器在同帧 `Final` 阶段无冲突接管。
 */
internal fun createVideoFreeDragNestedScrollObserver(
    regionState: VideoFreeDragRegionState,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    isRtl: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isRtl: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): NestedScrollConnection = object : NestedScrollConnection {
    override fun onPostScroll(
        consumed: Offset,
        available: Offset,
        source: NestedScrollSource,
    ): Offset {
<<<<<<< HEAD
<<<<<<< HEAD
        if (source != NestedScrollSource.UserInput || !regionState.enabled || !regionState.pointerBelowPlayer) {
            return Offset.Zero
        }
        val interceptX = if (regionState.allowHorizontalSwipe && abs(available.x) > 0f) {
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (source != NestedScrollSource.UserInput || !regionState.isEffectivelyEnabled || !regionState.pointerBelowPlayer) {
            return Offset.Zero
        }
        val horizontalOverflowAllowed = regionState.allowHorizontalSwipe && when (regionState.horizontalSwipeMode) {
            FreeDragHorizontalSwipeMode.NONE -> false
            FreeDragHorizontalSwipeMode.BIDIRECTIONAL -> abs(available.x) > 0f
            FreeDragHorizontalSwipeMode.START_TO_END -> if (isRtl) available.x < 0f else available.x > 0f
        }
        val interceptX = if (horizontalOverflowAllowed) {
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            regionState.postScrollUnconsumedX += available.x
            available.x
        } else 0f
        val interceptY = if (regionState.allowPullDown && available.y > 0f) {
            regionState.postScrollUnconsumedY += available.y
            available.y
        } else 0f
        return Offset(interceptX, interceptY)
    }
}

/**
 * 挂在静止导航条目宿主（`graphicsLayer` 容器之外）的 360° 自由跟手返回手势识别器。
 */
internal fun Modifier.videoDetailFreeDragReturnHost(
    enabled: Boolean,
    driver: NavFreeDragDriver?,
    regionState: VideoFreeDragRegionState,
    hostOriginYProvider: () -> Float = { 0f },
): Modifier = composed {
    if (!enabled || driver == null) return@composed this
    val stableRegion = remember(regionState) { regionState }
<<<<<<< HEAD
<<<<<<< HEAD
    this.pointerInput(enabled, driver, stableRegion) {
=======
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    this.pointerInput(enabled, driver, stableRegion, isRtl) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    this.pointerInput(enabled, driver, stableRegion, isRtl) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false)
            stableRegion.resetPostScroll()
            val downRootY = down.position.y + hostOriginYProvider()
<<<<<<< HEAD
<<<<<<< HEAD
            val belowPlayer = stableRegion.enabled &&
=======
            val belowPlayer = stableRegion.isEffectivelyEnabled &&
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            val belowPlayer = stableRegion.isEffectivelyEnabled &&
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                (stableRegion.playerBottomPx <= 0 || downRootY > stableRegion.playerBottomPx.toFloat())
            stableRegion.pointerBelowPlayer = belowPlayer
            if (!belowPlayer) return@awaitEachGesture

            val slop = viewConfiguration.touchSlop
            val velocityTracker = VelocityTracker()
            velocityTracker.addPosition(down.uptimeMillis, down.position)
            var totalDx = 0f
            var totalDy = 0f
            var claimPosition = down.position
            var claimed = false

            // 1. 仲裁阶段（PointerEventPass.Final）：先让子组件处理点击、翻页、滚动与播放器手势。
            while (true) {
                val event = awaitPointerEvent(PointerEventPass.Final)
                val change = event.changes.firstOrNull { it.id == down.id } ?: run {
                    stableRegion.pointerBelowPlayer = false
                    return@awaitEachGesture
                }
                if (event.changes.count { it.pressed } > 1 || !change.pressed) {
                    stableRegion.pointerBelowPlayer = false
                    return@awaitEachGesture
                }
                velocityTracker.addPosition(change.uptimeMillis, change.position)
                val delta = change.positionChangeIgnoreConsumed()
                if (delta.x == 0f && delta.y == 0f) continue
                totalDx += delta.x
                totalDy += delta.y
                when (
                    resolveVideoFreeDragClaim(
<<<<<<< HEAD
<<<<<<< HEAD
                        enabled = stableRegion.enabled,
=======
                        enabled = stableRegion.isEffectivelyEnabled,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        enabled = stableRegion.isEffectivelyEnabled,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        downY = downRootY,
                        playerBottomPx = stableRegion.playerBottomPx,
                        totalDx = totalDx,
                        totalDy = totalDy,
                        touchSlop = slop,
                        childConsumed = change.isConsumed,
                        allowHorizontalSwipe = stableRegion.allowHorizontalSwipe,
                        allowPullDown = stableRegion.allowPullDown,
                        postScrollUnconsumedX = stableRegion.postScrollUnconsumedX,
                        postScrollUnconsumedY = stableRegion.postScrollUnconsumedY,
                        density = density,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                        allowBottomSwipeUp = stableRegion.allowBottomSwipeUp,
                        hostHeightPx = size.height.toFloat(),
                        downLocalY = down.position.y,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        allowBottomSwipeUp = stableRegion.allowBottomSwipeUp,
                        hostHeightPx = size.height.toFloat(),
                        downLocalY = down.position.y,
                        horizontalSwipeMode = stableRegion.horizontalSwipeMode,
                        isRtl = isRtl,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    )
                ) {
                    VideoFreeDragArbitrationResult.Continue -> Unit
                    VideoFreeDragArbitrationResult.Yield -> {
                        stableRegion.pointerBelowPlayer = false
                        return@awaitEachGesture
                    }
                    VideoFreeDragArbitrationResult.Claim -> {
                        claimPosition = change.position
                        change.consume()
                        claimed = true
                        break
                    }
                }
            }

            if (!claimed) {
                stableRegion.pointerBelowPlayer = false
                return@awaitEachGesture
            }

            val anchorX = claimPosition.x
            val anchorY = claimPosition.y
            val sessionId = driver.begin(anchorX, anchorY) ?: run {
                stableRegion.pointerBelowPlayer = false
                return@awaitEachGesture
            }
            val hostW = size.width.toFloat().coerceAtLeast(1f)
            val hostH = size.height.toFloat().coerceAtLeast(1f)
            var lastX = anchorX
            var lastY = anchorY
            var forceCancel = false
            var loopFinished = false

            // 2. 独占跟手阶段（PointerEventPass.Initial）：接管双轴，允许跨播放器与状态栏 360° 无死角拖拽。
            try {
                driver.update(
                    sessionId = sessionId,
                    progress = 0.002f,
                    touchX = anchorX,
                    touchY = anchorY,
                    initialTouchX = anchorX,
                    initialTouchY = anchorY,
                    velocityX = 0f,
                    velocityY = 0f,
                )
                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val change = event.changes.firstOrNull { it.id == down.id }
                    if (forceCancel || event.changes.any { it.id != down.id && it.pressed } || change == null) {
                        forceCancel = true
                        event.changes.forEach { it.consume() }
                        if (event.changes.none { it.pressed }) break
                        continue
                    }
                    velocityTracker.addPosition(change.uptimeMillis, change.position)
                    if (!change.pressed) {
                        forceCancel = change.isConsumed
                        event.changes.forEach { it.consume() }
                        break
                    }
                    change.consume()
                    lastX = change.position.x
                    lastY = change.position.y
                    val dx = lastX - anchorX
                    val dy = lastY - anchorY
                    val progress = resolveFreeDragProgress(dx, dy, hostW, hostH).coerceAtLeast(0.002f)
                    driver.update(
                        sessionId = sessionId,
                        progress = progress,
                        touchX = lastX,
                        touchY = lastY,
                        initialTouchX = anchorX,
                        initialTouchY = anchorY,
                        velocityX = 0f,
                        velocityY = 0f,
                    )
                }
                loopFinished = true
            } finally {
                stableRegion.pointerBelowPlayer = false
                stableRegion.resetPostScroll()
                if (!loopFinished) {
                    // 协程中途被取消（例如路由切换或配置变更）时必须释放驱动租约，避免锁死返回手势。
                    driver.cancel(
                        sessionId = sessionId,
                        touchX = lastX,
                        touchY = lastY,
                        initialTouchX = anchorX,
                        initialTouchY = anchorY,
                        velocityX = 0f,
                        velocityY = 0f,
                    )
                }
            }

            // 3. 松手结算：携带实时 2D 速度 (vx, vy) 交由导航弹簧提交落槽或取消回弹。
            val vel = velocityTracker.calculateVelocity()
            val vx = if (forceCancel) 0f else vel.x
            val vy = if (forceCancel) 0f else vel.y
            val dx = lastX - anchorX
            val dy = lastY - anchorY
            val progress = resolveFreeDragProgress(dx, dy, hostW, hostH)
            val shouldCommit = !forceCancel && shouldCommitFreeDragReturn(
                dx = dx,
                dy = dy,
                velocityX = vx,
                velocityY = vy,
                hostWidthPx = hostW,
                hostHeightPx = hostH,
                density = density,
            )
            if (shouldCommit) {
                val extent = resolveFreeDragReferenceExtentPx(hostW, hostH)
                val progressVelocity = freeDragDepthVelocity(dx, dy, vx, vy, extent)
                driver.commit(
                    sessionId = sessionId,
                    progress = progress.coerceAtLeast(0.002f),
                    touchX = lastX,
                    touchY = lastY,
                    initialTouchX = anchorX,
                    initialTouchY = anchorY,
                    progressVelocity = progressVelocity,
                    velocityX = vx,
                    velocityY = vy,
                )
            } else {
                driver.cancel(
                    sessionId = sessionId,
                    touchX = lastX,
                    touchY = lastY,
                    initialTouchX = anchorX,
                    initialTouchY = anchorY,
                    velocityX = vx,
                    velocityY = vy,
                )
            }
        }
    }
}
