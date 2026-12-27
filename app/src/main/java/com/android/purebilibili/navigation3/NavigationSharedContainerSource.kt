package com.android.purebilibili.navigation3

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
=======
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
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.Snapshot
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.GraphicsContext
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSurfaceTokens
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.transition.NavigationReturnLandingStyle
import com.android.purebilibili.core.ui.transition.isVisibleReturnLanding
import com.android.purebilibili.core.ui.transition.navigationReturnLanding
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.transition.NavigationReturnLandingStyle
import com.android.purebilibili.core.ui.transition.isVisibleReturnLanding
import com.android.purebilibili.core.ui.transition.navigationReturnLanding
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.transition.NavigationReturnLandingStyle
import com.android.purebilibili.core.ui.transition.isVisibleReturnLanding
import com.android.purebilibili.core.ui.transition.navigationReturnLanding
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.transition.NavigationReturnLandingStyle
import com.android.purebilibili.core.ui.transition.isVisibleReturnLanding
import com.android.purebilibili.core.ui.transition.navigationReturnLanding
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.transition.NavigationReturnLandingStyle
import com.android.purebilibili.core.ui.transition.isVisibleReturnLanding
import com.android.purebilibili.core.ui.transition.navigationReturnLanding
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.transition.NavigationReturnLandingStyle
import com.android.purebilibili.core.ui.transition.isVisibleReturnLanding
import com.android.purebilibili.core.ui.transition.navigationReturnLanding
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.settings.LocalSettingsContainerOwner
import com.android.purebilibili.feature.settings.SettingsSharedContainerOrigin
import com.android.purebilibili.feature.settings.SettingsSharedContainerSources

internal val LocalNavigationSharedContainerSources =
    staticCompositionLocalOf<SettingsSharedContainerSources?> { null }

/** 当前目标页由安卓共享容器负责转场，包括来源卡片失效后的淡出。 */
internal val LocalNavigationSharedContainerDestination = compositionLocalOf { false }

/** 原生视频与弹幕表面留在页面层，共享轮廓运动时隐藏并由 Compose 封面承接。 */
internal val LocalNavigationSharedSurfaceVisible = compositionLocalOf { true }

/** 可随 Compose 图层同步缩放与裁切的 TextureView 表面在自身确定性容器形变期间允许保持可见；被上层子容器覆盖时仍隐藏。 */
internal val LocalNavigationSharedTextureSurfaceVisible = compositionLocalOf { true }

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
/** 目标页通知共享容器“当前播放器正以可随图层缩放的实况 TextureView 渲染首帧”，供返回时延后静帧封面交接。 */
internal class NavigationSharedLiveTextureState {
    @Volatile
    var active: Boolean = false
}

internal val LocalNavigationSharedLiveTextureState =
    staticCompositionLocalOf<NavigationSharedLiveTextureState?> { null }

internal fun resolveEffectiveSharedSurfaceVisible(
    sharedSurfaceVisible: Boolean,
    sharedTextureSurfaceVisible: Boolean,
    useTextureSurface: Boolean,
    anime4kActive: Boolean,
    firstFrameReady: Boolean,
): Boolean {
    return sharedSurfaceVisible || (
        sharedTextureSurfaceVisible &&
            useTextureSurface &&
            !anime4kActive &&
            firstFrameReady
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
internal fun supportsNavigationSharedContainer(
    target: BiliPaiNavKey,
    owner: BiliPaiNavKey? = null,
): Boolean = when (target) {
    // 视频详情支持从列表页和相关推荐卡片进入；父详情被子共享容器遮挡期间同步隐藏原生 Surface，
    // 避免双播放器表面穿透共享叠层。
    is BiliPaiNavKey.VideoDetail -> true
    // 独立全屏故事流走全屏过渡，离线播放与应用内网页与其他容器入口统一支持共享容器。
    is BiliPaiNavKey.Story -> false
    else -> resolveSystemWindowCardIdentity(target) != null
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
/** 听视频横条与列表里同一视频的卡片是两个不同的返回位置。 */
internal data class NowPlayingSharedIdentity(val bvid: String, val cid: Long)

>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
/** 听视频横条与列表里同一视频的卡片是两个不同的返回位置。 */
internal data class NowPlayingSharedIdentity(val bvid: String, val cid: Long)

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 听视频横条与列表里同一视频的卡片是两个不同的返回位置。 */
internal data class NowPlayingSharedIdentity(val bvid: String, val cid: Long)

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 听视频横条与列表里同一视频的卡片是两个不同的返回位置。 */
internal data class NowPlayingSharedIdentity(val bvid: String, val cid: Long)

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 听视频横条与列表里同一视频的卡片是两个不同的返回位置。 */
internal data class NowPlayingSharedIdentity(val bvid: String, val cid: Long)

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 听视频横条与列表里同一视频的卡片是两个不同的返回位置。 */
internal data class NowPlayingSharedIdentity(val bvid: String, val cid: Long)

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 听视频横条与列表里同一视频的卡片是两个不同的返回位置。 */
internal data class NowPlayingSharedIdentity(val bvid: String, val cid: Long)

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal class NavigationSharedContainerSource(
    val sources: SettingsSharedContainerSources,
    val origin: SettingsSharedContainerOrigin,
) {
    internal var ownedCoordinates: LayoutCoordinates? = null

    fun activate(target: BiliPaiNavKey): Boolean {
        if (!supportsNavigationSharedContainer(target, origin.owner)) return false
        sources.capture(target, origin)
        return sources.sources[target] === origin
    }
}

@Composable
internal fun rememberNavigationSharedContainerSource(identity: Any): NavigationSharedContainerSource? {
    val sources = LocalNavigationSharedContainerSources.current ?: return null
    val owner = LocalSettingsContainerOwner.current ?: return null
    val color = AppSurfaceTokens.groupedListContainer()
    val source = remember(sources, owner, identity) {
        // 来源节点（如底部小横条或回收后重建的列表卡片）返回时重新挂载，
        // 只复用旧节点已卸载（未附着）的原转场 origin；同页并存多张同 bvid 活跃卡片时各自独立，
        // 避免后布局卡片覆写活跃源卡的坐标与快照层。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val existing = sources.sources.values.firstOrNull {
            it.owner == owner && it.sourceIdentity == identity && it.coordinates?.isAttached != true
=======
        // 只在实例创建时查找一次。其他卡片开始或结束转场无需使整屏列表项失效。
        val existing = Snapshot.withoutReadObservation {
            sources.detachedOrigin(owner, identity)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        // 只在实例创建时查找一次。其他卡片开始或结束转场无需使整屏列表项失效。
        val existing = Snapshot.withoutReadObservation {
            sources.detachedOrigin(owner, identity)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        // 只在实例创建时查找一次。其他卡片开始或结束转场无需使整屏列表项失效。
        val existing = Snapshot.withoutReadObservation {
            sources.detachedOrigin(owner, identity)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        // 只在实例创建时查找一次。其他卡片开始或结束转场无需使整屏列表项失效。
        val existing = Snapshot.withoutReadObservation {
            sources.detachedOrigin(owner, identity)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        // 只在实例创建时查找一次。其他卡片开始或结束转场无需使整屏列表项失效。
        val existing = Snapshot.withoutReadObservation {
            sources.detachedOrigin(owner, identity)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        // 只在实例创建时查找一次。其他卡片开始或结束转场无需使整屏列表项失效。
        val existing = Snapshot.withoutReadObservation {
            sources.detachedOrigin(owner, identity)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        // 只在实例创建时查找一次。其他卡片开始或结束转场无需使整屏列表项失效。
        val existing = Snapshot.withoutReadObservation {
            sources.detachedOrigin(owner, identity)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
        NavigationSharedContainerSource(
            sources,
            existing ?: SettingsSharedContainerOrigin(owner, color, sourceIdentity = identity),
        )
    }
    SideEffect { source.origin.color = color }
    DisposableEffect(source) {
        onDispose {
            // 列表项重组复用同一 origin 时，只释放仍属于当前实例的坐标，
            // 避免旧节点晚一步 dispose 把新节点的 coordinates 与 available 误清导致返回退化为淡出。
            if (source.origin.coordinates === source.ownedCoordinates) {
                source.origin.coordinates = null
                source.origin.available = false
            }
            source.ownedCoordinates = null
        }
    }
    return source
}

private class SharedSourceLayerHolder(
    private val graphicsContext: GraphicsContext,
) {
    var layer: GraphicsLayer? = null
    var recordedGeneration: Int = 0
    var recordedWidth: Float = 0f
    var recordedHeight: Float = 0f
    var recordedColor: Color = Color.Unspecified

    fun ensureLayer(): GraphicsLayer =
        layer ?: graphicsContext.createGraphicsLayer().also { layer = it }

    fun release(origin: SettingsSharedContainerOrigin) {
        val current = layer ?: return
        if (origin.capturedSourceLayer === current) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            origin.releaseCapturedLayer = null
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            origin.releaseCapturedLayer = null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            origin.releaseCapturedLayer = null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            origin.releaseCapturedLayer = null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            origin.releaseCapturedLayer = null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            origin.releaseCapturedLayer = null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            origin.releaseCapturedLayer = null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            origin.capturedSourceLayer = null
            origin.capturedSourceLayerWidth = 0f
            origin.capturedSourceLayerHeight = 0f
        }
        graphicsContext.releaseGraphicsLayer(current)
        layer = null
        recordedGeneration = 0
        recordedWidth = 0f
        recordedHeight = 0f
        recordedColor = Color.Unspecified
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun navigationSharedContainerSourceModifier(
    source: NavigationSharedContainerSource?,
    shape: Shape,
    recordSourceLayer: Boolean = true,
): Modifier {
    if (source == null) return Modifier
    val density = LocalDensity.current
    val direction = LocalLayoutDirection.current
    val graphicsContext = LocalGraphicsContext.current
    val layerHolder = remember(source, graphicsContext) { SharedSourceLayerHolder(graphicsContext) }
<<<<<<< HEAD
    val hadActiveBounds = remember(source) { mutableStateOf(false) }
=======
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    DisposableEffect(source, layerHolder) {
        onDispose {
            layerHolder.release(source.origin)
            if (source.origin.sharedBounds == null) {
                source.origin.capturedSourceBitmap = null
            }
        }
    }
<<<<<<< HEAD
    LaunchedEffect(source, layerHolder) {
        snapshotFlow { source.origin.sharedBounds != null }.collect { active ->
            if (active) {
                hadActiveBounds.value = true
            } else if (hadActiveBounds.value) {
                hadActiveBounds.value = false
                layerHolder.release(source.origin)
                source.origin.capturedSourceBitmap = null
                source.origin.capturedSourceLayerWidth = 0f
                source.origin.capturedSourceLayerHeight = 0f
            }
        }
    }
=======
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    val updateRadius = remember(source, shape, density, direction) {
        { coordinates: LayoutCoordinates ->
            val radius = AppShapes.transitionCornerRadiusPx(
                shape, Size(coordinates.size.width.toFloat(), coordinates.size.height.toFloat()), direction, density,
            ) / density.density
            source.origin.topRadius = radius.dp
            source.origin.bottomRadius = radius.dp
        }
    }
    SideEffect { source.origin.radiusUpdater = updateRadius }
    return Modifier.onGloballyPositioned {
        val origin = source.origin
        source.ownedCoordinates = it
        origin.coordinates = it
        // 列表静止滚动期不逐帧算可见边界与圆角，仅在点击 capture 与共享转场激活时更新。
        if (origin.sharedBounds != null) {
            origin.available = source.sources.isAvailable(it)
            updateRadius(it)
        }
    }.drawWithContent {
        val origin = source.origin
        val activeBounds = origin.sharedBounds
        val generation = origin.captureGeneration
<<<<<<< HEAD
        val shouldCapture = recordSourceLayer && generation > 0 && (
            layerHolder.recordedGeneration != generation ||
                (activeBounds != null && activeBounds.deterministicGeometry && (
=======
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
internal fun Modifier.sharedContainerSourceCaptureAndHide(
    origin: SettingsSharedContainerOrigin,
    recordSourceLayer: Boolean = true,
): Modifier {
    val graphicsContext = LocalGraphicsContext.current
    val layerHolder = remember(origin, graphicsContext) { SharedSourceLayerHolder(graphicsContext) }
    DisposableEffect(origin, layerHolder) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        onDispose {
=======
        com.android.purebilibili.feature.settings.SettingsSharedContainerSnapshotRegistry.register(origin)
        onDispose {
            com.android.purebilibili.feature.settings.SettingsSharedContainerSnapshotRegistry.unregister(origin)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        com.android.purebilibili.feature.settings.SettingsSharedContainerSnapshotRegistry.register(origin)
        onDispose {
            com.android.purebilibili.feature.settings.SettingsSharedContainerSnapshotRegistry.unregister(origin)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        com.android.purebilibili.feature.settings.SettingsSharedContainerSnapshotRegistry.register(origin)
        onDispose {
            com.android.purebilibili.feature.settings.SettingsSharedContainerSnapshotRegistry.unregister(origin)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            layerHolder.release(origin)
            if (origin.sharedBounds == null) {
                origin.capturedSourceBitmap = null
            }
        }
    }
    return this.drawWithContent {
        val activeBounds = origin.sharedBounds
        val generation = origin.captureGeneration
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
        // 点击可预录首帧。被子页面覆盖后重新挂载的父转场也可以重新取得自己的图层。
        val shouldCapture = recordSourceLayer && (
            (generation > 0 && layerHolder.recordedGeneration != generation) ||
                (activeBounds?.deterministicGeometry == true && (
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
                    layerHolder.layer == null ||
                        layerHolder.recordedWidth != size.width ||
                        layerHolder.recordedHeight != size.height ||
                        layerHolder.recordedColor != origin.color
                    ))
            )
        var recordedLayer: GraphicsLayer? = null
        if (shouldCapture && size.width > 1f && size.height > 1f) {
            val layer = layerHolder.ensureLayer()
            layer.alpha = 1f
            layer.record {
                this@drawWithContent.drawContent()
            }
            layerHolder.recordedGeneration = generation
            layerHolder.recordedWidth = size.width
            layerHolder.recordedHeight = size.height
            layerHolder.recordedColor = origin.color
            origin.capturedSourceLayerWidth = size.width
            origin.capturedSourceLayerHeight = size.height
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            origin.capturedSourceLayer = layer
=======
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
            if (origin.capturedSourceLayer !== layer) {
                origin.capturedSourceLayer = layer
                origin.releaseCapturedLayer = { layerHolder.release(origin) }
            }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
            recordedLayer = layer
        }
        val hideForDeterministicFlight = activeBounds != null &&
            activeBounds.deterministicGeometry &&
            origin.available &&
            activeBounds.destinationPlaced &&
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            origin.resolveSourceRectInHost?.invoke() != null &&
            isDeterministicSharedSourceCardHidden(activeBounds)
=======
            isDeterministicSharedSourceCardHidden(activeBounds) &&
            origin.resolveSourceRectInHost?.invoke() != null
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            isDeterministicSharedSourceCardHidden(activeBounds) &&
            origin.resolveSourceRectInHost?.invoke() != null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            isDeterministicSharedSourceCardHidden(activeBounds) &&
            origin.resolveSourceRectInHost?.invoke() != null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            isDeterministicSharedSourceCardHidden(activeBounds) &&
            origin.resolveSourceRectInHost?.invoke() != null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            isDeterministicSharedSourceCardHidden(activeBounds) &&
            origin.resolveSourceRectInHost?.invoke() != null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            isDeterministicSharedSourceCardHidden(activeBounds) &&
            origin.resolveSourceRectInHost?.invoke() != null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            isDeterministicSharedSourceCardHidden(activeBounds) &&
            origin.resolveSourceRectInHost?.invoke() != null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (!hideForDeterministicFlight) {
            if (recordedLayer != null) {
                drawLayer(recordedLayer)
            } else {
                drawContent()
            }
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    }.then(settingsSharedContainerBounds(source.origin.sharedBounds))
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
    }
}

@Composable
internal fun navigationSharedContainerSourceModifier(
    source: NavigationSharedContainerSource?,
    shape: Shape,
    recordSourceLayer: Boolean = true,
    landingStyle: NavigationReturnLandingStyle? = null,
): Modifier {
    if (source == null) return Modifier
    val density = LocalDensity.current
    val direction = LocalLayoutDirection.current
    val updateRadius = remember(source, shape, density, direction) {
        { coordinates: LayoutCoordinates ->
            val radius = AppShapes.transitionCornerRadiusPx(
                shape, Size(coordinates.size.width.toFloat(), coordinates.size.height.toFloat()), direction, density,
            ) / density.density
            source.origin.topRadius = radius.dp
            source.origin.bottomRadius = radius.dp
        }
    }
    SideEffect { source.origin.radiusUpdater = updateRadius }
    return Modifier.onGloballyPositioned {
        val origin = source.origin
        source.ownedCoordinates = it
        origin.coordinates = it
        // 列表静止滚动期不逐帧算可见边界与圆角，仅在点击 capture 与共享转场激活时更新。
        if (origin.sharedBounds != null) {
            origin.available = source.sources.isAvailable(it, origin.depthZoomPivot)
            updateRadius(it)
        }
    }.then(
        if (landingStyle != null) {
            Modifier.navigationReturnLanding(
                landing = source.origin.returnLanding,
                sharedBoundsReleased = source.origin.sharedBounds == null,
                style = landingStyle,
                isSourceVisible = { source.origin.coordinates.isVisibleReturnLanding() },
            )
        } else Modifier,
    ).sharedContainerSourceCaptureAndHide(
        origin = source.origin,
        recordSourceLayer = recordSourceLayer,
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
