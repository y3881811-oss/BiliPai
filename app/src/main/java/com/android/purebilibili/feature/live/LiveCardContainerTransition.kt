package com.android.purebilibili.feature.live

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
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
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import com.android.purebilibili.core.ui.LocalVideoDetailNavigationTransitionScope
import com.android.purebilibili.core.ui.transition.videoCardSourceAnchor
import com.android.purebilibili.core.ui.transition.LocalVideoCardSourceTrackingEnabled
import com.android.purebilibili.feature.settings.SettingsContainerAnchor
import com.android.purebilibili.feature.settings.SettingsContainerCompanion
import com.android.purebilibili.feature.settings.SettingsContainerSources
import com.android.purebilibili.navigation3.BiliPaiNavKey
import kotlinx.coroutines.flow.first

// 复用导航容器的坐标、快照及失效校验；目录独立于设置动效开关。
internal val LocalLiveCardContainerSources = staticCompositionLocalOf<SettingsContainerSources?> { null }
internal val LocalLiveCardContainerOwner = staticCompositionLocalOf<BiliPaiNavKey?> { null }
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
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.compose.ui.unit.Dp
import com.android.purebilibili.core.ui.transition.LocalVideoCardSourceTrackingEnabled
import com.android.purebilibili.core.ui.transition.videoCardSourceAnchor
import com.android.purebilibili.navigation3.BiliPaiNavKey
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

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
internal val LocalLiveCardContainerActive = staticCompositionLocalOf { false }

internal data class LiveCardContainerTransition(
    val modifier: Modifier,
    val onClick: () -> Unit,
    val enabled: Boolean = false,
    val companionModifier: Modifier = Modifier,
    val badgeModifier: Modifier = Modifier,
)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private class LiveAvatarCompanionCapture(val layer: GraphicsLayer) {
    val anchor = SettingsContainerAnchor()

    fun snapshot(origin: Offset): SettingsContainerCompanion? =
        anchor.boundsInRoot?.takeIf { anchor.coordinates?.isAttached == true && anchor.recorded }
            ?.let { SettingsContainerCompanion(layer, it.translate(-origin)) }
}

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
private fun clearLiveTransitionLayer(layer: GraphicsLayer) {
    if (layer.isReleased) return
    if (layer.size.width <= 1 && layer.size.height <= 1) return
    layer.record(
        density = androidx.compose.ui.unit.Density(1f),
        layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr,
        size = androidx.compose.ui.unit.IntSize(1, 1),
    ) {}
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
@Composable
private fun rememberLiveAvatarCompanionCapture(): LiveAvatarCompanionCapture {
    val layer = rememberGraphicsLayer()
    val capture = remember(layer) { LiveAvatarCompanionCapture(layer) }
    DisposableEffect(capture) {
        onDispose {
            capture.anchor.detach()
            clearLiveTransitionLayer(capture.layer)
        }
    }
    return capture
}

private fun LiveAvatarCompanionCapture.sourceModifier(hidden: () -> Boolean): Modifier = Modifier
    .onGloballyPositioned(anchor::update)
    .drawWithContent {
        // 快照始终保留原始字形，显隐只作用于列表中的原位绘制。
        val hide = hidden()
        if (!hide || !anchor.recorded) {
            layer.record { this@drawWithContent.drawContent() }
            anchor.recorded = true
        }
        if (!hide) drawLayer(layer)
    }

/** 每个实际入口持有自己的快照；同一房间的头像与卡片不会共用落点。 */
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
/**
 * 路线 A：直播/番剧/动态/专栏等非视频卡片统一登记 `videoCardSourceAnchor` 与系统窗口来源，
 * 由 `SettingsSharedContainerTransition` 或系统窗口转场接管，不再维护旧版 `SettingsContainerTransition` 分支。
 */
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
@Composable
internal fun rememberLiveCardContainerTransition(
    roomId: Long,
    title: String,
    hostName: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    color: Color,
    cornerRadius: Dp,
    onClick: () -> Unit,
    enabled: Boolean = true,
    includeAvatarCompanions: Boolean = false,
    containerTarget: BiliPaiNavKey? = null,
    // 来源图层已包含头像和徽标时，可直接使用头像的交接时机。
    avatarSource: Boolean = includeAvatarCompanions,
): LiveCardContainerTransition {
    val sources = LocalLiveCardContainerSources.current
    val owner = LocalLiveCardContainerOwner.current
    if (!enabled || sources == null || owner == null || (roomId <= 0 && containerTarget == null)) {
        if (!LocalVideoCardSourceTrackingEnabled.current) return LiveCardContainerTransition(Modifier, onClick)
        val disabledTarget = containerTarget
            ?: BiliPaiNavKey.Live(roomId = roomId.toString(), title = title, uname = hostName)
        val disabledSystemSource = com.android.purebilibili.navigation3.rememberSystemWindowCardSource(disabledTarget)
            ?: return LiveCardContainerTransition(Modifier, onClick)
        val disabledRadiusPx = with(LocalDensity.current) { cornerRadius.toPx() }
        val disabledLayer = rememberGraphicsLayer()
        DisposableEffect(disabledLayer) {
            onDispose {
                if (!com.android.purebilibili.core.util.CardPositionManager.isNativeVideoCardLayerCurrentOwner(disabledLayer)) {
                    clearLiveTransitionLayer(disabledLayer)
                }
            }
        }
        // 容器形变关闭时仍登记系统窗口来源，系统一镜到底不受直播容器开关影响。
        return LiveCardContainerTransition(
            modifier = Modifier
                .onGloballyPositioned { disabledSystemSource.coordinates = it }
                .videoCardSourceAnchor(
                    disabledSystemSource.identity,
                    androidx.compose.foundation.shape.RoundedCornerShape(cornerRadius),
                )
                .drawWithContent {
                    disabledLayer.record { this@drawWithContent.drawContent() }
                    drawLayer(disabledLayer)
                },
            onClick = {
                disabledSystemSource.record(disabledRadiusPx, disabledLayer)
                onClick()
            },
        )
    }
    val target = containerTarget ?: BiliPaiNavKey.Live(roomId = roomId.toString(), title = title, uname = hostName)
    val systemWindowSource = com.android.purebilibili.navigation3.rememberSystemWindowCardSource(target)
    // 内容卡片可从视口内的可见部分点击，飞行和返回始终使用完整布局边界。
    val anchor = remember(target, sources, owner) { SettingsContainerAnchor(allowPartial = true) }
    var selected by remember(anchor) { mutableStateOf(false) }
    val navigationScope by rememberUpdatedState(LocalVideoDetailNavigationTransitionScope.current)
    val nameCapture = if (includeAvatarCompanions) rememberLiveAvatarCompanionCapture() else null
    val badgeCapture = if (includeAvatarCompanions) rememberLiveAvatarCompanionCapture() else null
    LaunchedEffect(selected, anchor) {
        if (!selected) return@LaunchedEffect
        // 先等真实离场，避免点击后的首帧仍处于深度 0 时提前解除选中。
        snapshotFlow { navigationScope?.relativeDepth ?: 0f }.first { it > 0f }
        snapshotFlow { navigationScope?.let { it.relativeDepth <= 0f && !it.isRunning } ?: true }.first { it }
        selected = false
    }
    val layer = rememberGraphicsLayer()
    val radiusPx = with(LocalDensity.current) { cornerRadius.toPx() }
    SideEffect {
        sources.sources[target]?.takeIf { it.anchor === anchor }?.let { source ->
            source.layer = layer
            source.color = color
        }
    }
    DisposableEffect(anchor, layer) {
        onDispose {
            anchor.detach()
            val retainedByContainer = sources.sources[target]?.let { it.anchor === anchor && it.layer === layer } == true
            val retainedByCardManager =
                com.android.purebilibili.core.util.CardPositionManager.isNativeVideoCardLayerCurrentOwner(layer)
            if (!retainedByContainer && !retainedByCardManager) {
                clearLiveTransitionLayer(layer)
            }
        }
    }
    return LiveCardContainerTransition(
        modifier = Modifier
            .onGloballyPositioned {
                anchor.update(it)
                systemWindowSource?.coordinates = it
            }
            .then(
                if (systemWindowSource != null) {
                    Modifier.videoCardSourceAnchor(
                        systemWindowSource.identity,
                        androidx.compose.foundation.shape.RoundedCornerShape(cornerRadius),
                    )
                } else Modifier
            )
            .drawWithContent {
                // 头像飞行期间复用点击时的图层，并隐藏原位头像，避免两份头像同时出现。
                // 封面卡片继续使用原来的绘制策略；音柱本身仍受页面/视口等可见性门控。
                val hideAvatar = includeAvatarCompanions && selected &&
                    navigationScope?.let { it.relativeDepth > 0f || it.isRunning } == true
                if (!hideAvatar || !anchor.recorded) {
                    layer.record { this@drawWithContent.drawContent() }
                    anchor.recorded = true
                }
                if (!hideAvatar &&
                    sources.sources[target]?.takeIf { it.anchor === anchor }?.returnInFlight?.invoke() != true
                ) {
                    drawLayer(layer)
                }
            },
        onClick = {
            // 系统一镜到底来源先于容器捕获登记；未登记成功时保持纯容器路径。
            systemWindowSource?.record(radiusPx, layer)
            // 捕获失败时清除旧落点；未录制或已卸载的来源保持普通导航。
            sources.sources.remove(target)
            sources.capture(
                target, owner, anchor, layer, color, radiusPx, radiusPx,
                avatarSource = avatarSource,
            )
            selected = sources.sources[target]?.anchor === anchor
            sources.sources[target]?.takeIf { selected }?.companions = listOfNotNull(
                nameCapture?.snapshot(sources.hostOrigin),
                badgeCapture?.snapshot(sources.hostOrigin),
            )
            onClick()
        },
        enabled = true,
        // 昵称与标记由导航飞行层重放，原位内容只在来源重新呈现时接回。
        companionModifier = nameCapture?.sourceModifier {
            selected && navigationScope?.let { it.relativeDepth > 0f || it.isRunning } == true
        } ?: Modifier,
        badgeModifier = badgeCapture?.sourceModifier {
            selected && navigationScope?.let { it.relativeDepth > 0f || it.isRunning } == true
        } ?: Modifier,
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
    @Suppress("UNUSED_PARAMETER") color: Color,
    cornerRadius: Dp,
    onClick: () -> Unit,
    @Suppress("UNUSED_PARAMETER") enabled: Boolean = true,
    @Suppress("UNUSED_PARAMETER") includeAvatarCompanions: Boolean = false,
    containerTarget: BiliPaiNavKey? = null,
    @Suppress("UNUSED_PARAMETER") avatarSource: Boolean = includeAvatarCompanions,
): LiveCardContainerTransition {
    if (!LocalVideoCardSourceTrackingEnabled.current || (roomId <= 0 && containerTarget == null)) {
        return LiveCardContainerTransition(Modifier, onClick)
    }
    val target = containerTarget
        ?: BiliPaiNavKey.Live(roomId = roomId.toString(), title = title, uname = hostName)
    val systemSource = com.android.purebilibili.navigation3.rememberSystemWindowCardSource(target)
        ?: return LiveCardContainerTransition(Modifier, onClick)
    val radiusPx = with(LocalDensity.current) { cornerRadius.toPx() }
    val captureNativeLayer =
        com.android.purebilibili.core.ui.transition.LocalSystemVideoCardCaptureEnabled.current
    val graphicsContext = LocalGraphicsContext.current
    val layerState = remember(systemSource, graphicsContext) {
        mutableStateOf<GraphicsLayer?>(null)
    }
    var pendingCapture by remember(systemSource) {
        mutableStateOf<CompletableDeferred<Unit>?>(null)
    }
    val captureScope = rememberCoroutineScope()
    fun releaseLayerIfIdle() {
        val current = layerState.value ?: return
        if (com.android.purebilibili.core.util.CardPositionManager.isNativeVideoCardLayerCurrentOwner(current)) {
            return
        }
        clearLiveTransitionLayer(current)
        if (!current.isReleased) graphicsContext.releaseGraphicsLayer(current)
        layerState.value = null
        pendingCapture = null
    }
    DisposableEffect(systemSource, graphicsContext) {
        onDispose { releaseLayerIfIdle() }
    }
    return LiveCardContainerTransition(
        modifier = Modifier
            .onGloballyPositioned { systemSource.coordinates = it }
            .videoCardSourceAnchor(
                systemSource.identity,
                androidx.compose.foundation.shape.RoundedCornerShape(cornerRadius),
            )
            .then(
                if (captureNativeLayer) {
                    Modifier.drawWithContent {
                        val layer = layerState.value?.takeUnless { it.isReleased }
                        val pending = pendingCapture
                        if (layer != null && pending != null && !pending.isCompleted) {
                            layer.record { this@drawWithContent.drawContent() }
                            drawLayer(layer)
                            pending.complete(Unit)
                        } else {
                            drawContent()
                        }
                    }
                } else {
                    Modifier
                }
            ),
        onClick = {
            if (!captureNativeLayer) {
                systemSource.record(radiusPx, null)
                onClick()
            } else if (pendingCapture == null) {
                val pending = CompletableDeferred<Unit>()
                layerState.value = graphicsContext.createGraphicsLayer()
                pendingCapture = pending
                captureScope.launch {
                    try {
                        val ready = withTimeoutOrNull(180L) { pending.await() } != null
                        kotlinx.coroutines.yield()
                        systemSource.record(radiusPx, layerState.value?.takeIf { ready })
                        onClick()
                    } finally {
                        pendingCapture = null
                        releaseLayerIfIdle()
                    }
                }
            }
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
