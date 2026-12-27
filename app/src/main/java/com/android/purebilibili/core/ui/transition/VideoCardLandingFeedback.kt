package com.android.purebilibili.core.ui.transition

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.KeyframesSpec
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.structuralEqualityPolicy
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.GraphicsLayer
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.platform.LocalDensity
=======
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.motion.AppMotionEasing
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import com.android.purebilibili.core.ui.adaptive.MotionTier
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

/** A single outward release, overlapping the existing spring's return rather than queued after it. */
internal fun videoCardLandingReleaseSpec(releaseDp: Float): KeyframesSpec<Float> = keyframes {
    durationMillis = 300
    0f at 0
    0f at 100 using AppMotionEasing.M1Standard
    releaseDp at 190 using AppMotionEasing.M1Standard
    0f at 300
}

/**
 * Custom video morph feedback, shared across materials; native MD3/Miuix controls are untouched.
 * Keep the flying entry and the first source frame at 1x. Compress only after handoff, outside
 * native pixel recording, so another click never captures an already scaled card.
 * Cover-overlay recording must not opt in: the entire card already owns this transform.
 */
@Composable
internal fun Modifier.videoCardLandingFeedback(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    layer: GraphicsLayer,
=======
    layer: GraphicsLayer?,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    layer: GraphicsLayer?,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    layer: GraphicsLayer?,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    layer: GraphicsLayer?,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    layer: GraphicsLayer?,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    layer: GraphicsLayer?,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    bvid: String,
    sourceRoute: String?,
    enabled: Boolean,
): Modifier {
    if (!enabled) return this
    val landingFeedback = LocalVideoCardTransitionClock.current?.landingFeedback ?: return this
    val background = rememberUpdatedState(LocalVideoCardTransitionBackgroundState.current)
    val motionEnabled = LocalComponentMotionEnabled.current && !LocalSystemReduceMotion.current
    if (!motionEnabled) return this
    // Ownership is a coarse boundary. Only the matching source allocates animation state,
    // collects the landing event and adds a feedback layer; neighbours observe no frames.
    val ownsSource = remember(bvid, sourceRoute) {
        derivedStateOf(structuralEqualityPolicy()) {
            isRecordedNativeCardSource(bvid, sourceRoute, background.value.sourceKeyProvider())
        }
    }
    if (!ownsSource.value) return this
    val density = LocalDensity.current.density
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // Animate physical edge travel, not a fixed percentage: wide cards must not visibly
    // shrink more than feed tiles. Read animated values only in the graphics layer.
    val edgeCompression = remember(layer, bvid, sourceRoute, density) { Animatable(0f, 0.015f) }
    val edgeRelease = remember(layer, bvid, sourceRoute, density) { Animatable(0f, 0.005f) }
    // 同一事件只启动一次：morph 末段在 Returning 下已提前起弹簧，exposure 转 Idle
    // 的那一帧不得把压缩重置归零，否则峰位被推回落位之后，空档又回来了。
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
    val latestLayer = rememberUpdatedState(layer)
    val measuredSize = remember(bvid, sourceRoute) { arrayOf(IntSize.Zero) }
    // Animate physical edge travel, not a fixed percentage: wide cards must not visibly
    // shrink more than feed tiles. Read animated values only in the graphics layer.
    // Do not key on `layer`: returning to Idle releases the native layer after 2 frames,
    // which must not cancel or reset the 300ms landing rebound.
    val edgeCompression = remember(bvid, sourceRoute, density) { Animatable(0f, 0.015f) }
    val edgeRelease = remember(bvid, sourceRoute, density) { Animatable(0f, 0.005f) }
    // 同一事件只启动一次：morph 末段在 Returning 下已进入释放，exposure 转 Idle
    // 的那一帧不得重置首帧压缩，否则落位后又会追加一次向内挤压。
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
    var handledEvent by remember { mutableStateOf<VideoCardLandingEvent?>(null) }
    // 动画放在收集器外启动：collectLatest 对每条新发射都会取消上一段处理，
    // Returning→Idle 的同事件发射会打断提前起跑的压缩弹簧。
    val feedbackScope = rememberCoroutineScope()
    var feedbackAnimationJob by remember { mutableStateOf<Job?>(null) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    LaunchedEffect(layer, bvid, sourceRoute, density, motionEnabled, landingFeedback) {
=======
    LaunchedEffect(bvid, sourceRoute, density, motionEnabled, landingFeedback) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    LaunchedEffect(bvid, sourceRoute, density, motionEnabled, landingFeedback) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    LaunchedEffect(bvid, sourceRoute, density, motionEnabled, landingFeedback) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    LaunchedEffect(bvid, sourceRoute, density, motionEnabled, landingFeedback) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    LaunchedEffect(bvid, sourceRoute, density, motionEnabled, landingFeedback) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    LaunchedEffect(bvid, sourceRoute, density, motionEnabled, landingFeedback) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        feedbackAnimationJob?.cancel()
        feedbackAnimationJob = null
        edgeCompression.snapTo(0f)
        edgeRelease.snapTo(0f)
        if (!motionEnabled) return@LaunchedEffect
        snapshotFlow {
            val state = background.value
            val sourceMatches = isRecordedNativeCardSource(
                bvid, sourceRoute, state.sourceKeyProvider(),
            )
            if (sourceMatches && state.motionTierProvider() == MotionTier.Normal) {
                // Unrelated cards observe source ownership only, never global phase changes.
                state.exposureProvider() to landingFeedback.event
            } else null
        }.collectLatest { frame ->
            val readyFrame = frame ?: run {
                feedbackAnimationJob?.cancel()
                feedbackAnimationJob = null
                edgeCompression.snapTo(0f)
                edgeRelease.snapTo(0f)
                return@collectLatest
            }
            val event = readyFrame.second
            if (event == null || event === handledEvent) {
                if (event == null) {
                    feedbackAnimationJob?.cancel()
                    feedbackAnimationJob = null
                    edgeCompression.snapTo(0f)
                    edgeRelease.snapTo(0f)
                }
                return@collectLatest
            }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            // Returning 期间事件已在 morph 末段发布：压缩弹簧提前起跑，峰位正好压住
            // 落位尾巴；飞行壳未卸层时列表卡被盖住，图形层仍按 Idle 门控渲染 1x。
=======
            // Returning 期间事件已在 morph 末段发布：列表卡先以压缩状态接手，
            // 飞行壳卸层时直接向外释放；图形层仍按 Idle 门控，避免影响冻结来源像素。
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            // Returning 期间事件已在 morph 末段发布：列表卡先以压缩状态接手，
            // 飞行壳卸层时直接向外释放；图形层仍按 Idle 门控，避免影响冻结来源像素。
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            // Returning 期间事件已在 morph 末段发布：列表卡先以压缩状态接手，
            // 飞行壳卸层时直接向外释放；图形层仍按 Idle 门控，避免影响冻结来源像素。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            // Returning 期间事件已在 morph 末段发布：列表卡先以压缩状态接手，
            // 飞行壳卸层时直接向外释放；图形层仍按 Idle 门控，避免影响冻结来源像素。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            // Returning 期间事件已在 morph 末段发布：列表卡先以压缩状态接手，
            // 飞行壳卸层时直接向外释放；图形层仍按 Idle 门控，避免影响冻结来源像素。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            // Returning 期间事件已在 morph 末段发布：列表卡先以压缩状态接手，
            // 飞行壳卸层时直接向外释放；图形层仍按 Idle 门控，避免影响冻结来源像素。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            if (readyFrame.first != VideoCardTransitionExposure.Idle &&
                readyFrame.first != VideoCardTransitionExposure.Returning
            ) {
                return@collectLatest
            }
            var compressionDp = 0f
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            // A recreated card may receive the event before its native layer's first draw.
            // Wait for geometry without consuming the event or subscribing composition to size.
            for (attempt in 0..2) {
                compressionDp = resolveVideoCardLandingEdgeCompressionDp(
                    widthPx = layer.size.width.toFloat(),
                    heightPx = layer.size.height.toFloat(),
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
            var cardWidthPx = 0f
            var cardHeightPx = 0f
            // A recreated card may receive the event before its native layer's first draw.
            // Wait for geometry without consuming the event or subscribing composition to size.
            for (attempt in 0..2) {
                val size = measuredSize[0].takeIf { it.width > 0 && it.height > 0 }
                    ?: latestLayer.value?.size
                    ?: IntSize.Zero
                cardWidthPx = size.width.toFloat()
                cardHeightPx = size.height.toFloat()
                compressionDp = resolveVideoCardLandingEdgeCompressionDp(
                    widthPx = cardWidthPx,
                    heightPx = cardHeightPx,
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
                    density = density,
                    sourceLayout = event.sourceLayout,
                )
                if (compressionDp > 0f) break
                withFrameNanos { }
            }
            if (compressionDp > 0f && landingFeedback.claim(event, background.value.sourceKeyProvider())) {
                handledEvent = event
                val motion = resolveVideoCardLandingMotion(event.sourceLayout)
                val releaseDp = resolveVideoCardLandingReleaseDp(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    widthPx = layer.size.width.toFloat(),
                    heightPx = layer.size.height.toFloat(),
                    density = density,
                    sourceLayout = event.sourceLayout,
                )
                // Start together on the frame clock. A newer event cancels this job, so the
                // outward response cannot survive its owning return or restart independently.
                feedbackAnimationJob = feedbackScope.launch {
                    edgeCompression.snapTo(0f)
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
                    widthPx = cardWidthPx,
                    heightPx = cardHeightPx,
                    density = density,
                    sourceLayout = event.sourceLayout,
                )
                val handoffTravelDp = resolveVideoCardLandingHandoffTravelDp(
                    edgeCompressionDp = compressionDp,
                    releaseVelocity = event.releaseVelocity,
                )
                // Start together on the frame clock. A newer event cancels this job, so the
                // outward response cannot survive its owning return or restart independently.
                feedbackAnimationJob?.cancel()
                feedbackAnimationJob = feedbackScope.launch {
                    edgeCompression.snapTo(handoffTravelDp)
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
                    edgeRelease.snapTo(0f)
                    coroutineScope {
                        launch {
                            edgeCompression.animateTo(
                                targetValue = 0f,
                                animationSpec = spring(
                                    dampingRatio = motion.dampingRatio,
                                    stiffness = motion.stiffness,
                                    visibilityThreshold = 0.015f,
                                ),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                initialVelocity = resolveVideoCardLandingImpulseVelocity(compressionDp, event.sourceLayout) *
                                    resolveVideoCardLandingImpulseScale(event.releaseVelocity),
=======
                                initialVelocity = 0f,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                initialVelocity = 0f,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                initialVelocity = 0f,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                initialVelocity = 0f,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                initialVelocity = 0f,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                initialVelocity = 0f,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            )
                        }
                        launch {
                            edgeRelease.animateTo(
                                targetValue = 0f,
                                animationSpec = videoCardLandingReleaseSpec(releaseDp),
                            )
                        }
                    }
                }
            }
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    return graphicsLayer {
=======
    return onSizeChanged { measuredSize[0] = it }.graphicsLayer {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    return onSizeChanged { measuredSize[0] = it }.graphicsLayer {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    return onSizeChanged { measuredSize[0] = it }.graphicsLayer {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    return onSizeChanged { measuredSize[0] = it }.graphicsLayer {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    return onSizeChanged { measuredSize[0] = it }.graphicsLayer {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    return onSizeChanged { measuredSize[0] = it }.graphicsLayer {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        // Deferred read: no frame-rate recomposition, layout resizing, or anchor movement.
        val state = background.value
        val value = if (motionEnabled && state.motionTierProvider() == MotionTier.Normal &&
            state.exposureProvider() == VideoCardTransitionExposure.Idle
        ) resolveVideoCardLandingScale(
            widthPx = size.width,
            heightPx = size.height,
            density = density,
            // Ignore the original spring's tiny negative tail; exactly one bounded release
            // is authored by edgeRelease instead of amplifying late oscillations.
            edgeCompressionDp = edgeCompression.value.coerceAtLeast(0f) - edgeRelease.value,
            sourceLayout = landingFeedback.event?.sourceLayout ?: VideoCardSourceLayout.COVER_ONLY,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            maxCompressionScale = VIDEO_CARD_LANDING_HANDOFF_MAX_SCALE,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            maxCompressionScale = VIDEO_CARD_LANDING_HANDOFF_MAX_SCALE,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            maxCompressionScale = VIDEO_CARD_LANDING_HANDOFF_MAX_SCALE,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            maxCompressionScale = VIDEO_CARD_LANDING_HANDOFF_MAX_SCALE,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            maxCompressionScale = VIDEO_CARD_LANDING_HANDOFF_MAX_SCALE,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            maxCompressionScale = VIDEO_CARD_LANDING_HANDOFF_MAX_SCALE,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        ) else 1f
        scaleX = value
        scaleY = value
    }
}
