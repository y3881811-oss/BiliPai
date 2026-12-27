package com.android.purebilibili.core.ui.blur

import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.graphics.layer.GraphicsLayer
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.graphics.layer.GraphicsLayer
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.graphics.layer.GraphicsLayer
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.layer.CompositingStrategy
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.CompletableDeferred
import top.yukonga.miuix.kmp.blur.Backdrop
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import kotlinx.coroutines.CompletableDeferred
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.LayerBackdrop
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop

private val EmptyBackdropLayerSize = IntSize(1, 1)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private val EmptyBackdropDensity = Density(1f)

internal fun interface ChromeBackdropReleasable {
    fun release(density: Density, layoutDirection: LayoutDirection)
}

internal class ChromeBackdropReleaseHandle(
    private val contentLayer: GraphicsLayer?,
    private val backdrop: LayerBackdrop,
) : ChromeBackdropReleasable {
    override fun release(
        density: Density,
        layoutDirection: LayoutDirection,
    ) {
        val content = contentLayer
        if (content != null && !content.isReleased) {
            content.compositingStrategy = CompositingStrategy.Auto
            if (content.size.width > 1 || content.size.height > 1) {
                content.record(density, layoutDirection, EmptyBackdropLayerSize) {}
            }
        }
        val layer = backdrop.graphicsLayer
<<<<<<< HEAD
<<<<<<< HEAD
=======
        if (!layer.isReleased) layer.compositingStrategy = CompositingStrategy.Auto
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (!layer.isReleased) layer.compositingStrategy = CompositingStrategy.Auto
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (!layer.isReleased && (layer.size.width > 1 || layer.size.height > 1)) {
            layer.record(density, layoutDirection, EmptyBackdropLayerSize) {}
        }
    }

    fun release() = release(EmptyBackdropDensity, LayoutDirection.Ltr)
}

/**
 * 主线程登记存活的液态玻璃背景采样源，供退后台与系统内存裁剪同步归还全屏离屏层，
 * 不依赖已停止的后台窗口继续重组或执行 LaunchedEffect。
 */
object ChromeBackdropRegistry {
    private val handles = linkedSetOf<ChromeBackdropReleasable>()

    internal fun register(handle: ChromeBackdropReleasable) {
        handles.add(handle)
    }

    internal fun unregister(handle: ChromeBackdropReleasable) {
        handles.remove(handle)
    }

    internal val activeCount: Int get() = handles.size

<<<<<<< HEAD
<<<<<<< HEAD
    fun releaseAll() {
        handles.toList().forEach { it.release(EmptyBackdropDensity, LayoutDirection.Ltr) }
    }
}

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    internal var generation by androidx.compose.runtime.mutableIntStateOf(0)
        private set

    fun releaseAll() {
        handles.toList().forEach { it.release(EmptyBackdropDensity, LayoutDirection.Ltr) }
        // 停止窗口可能错过曝光切换；恢复后不能复用已清空的绘制指令。
        generation++
    }
}

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * 跨模块实时低模糊预算守卫通道：由 `:app` 根部跟随 `LocalRuntimeVisualGuard` 注入，
 * 供 `:design-system` 共享模糊/玻璃组件在高掉帧或温控降级时统一降档。
 * 使用 State 容器避免降级/恢复切换触发整树重组。
 */
val LocalAppLowBlurBudgetForced = androidx.compose.runtime.staticCompositionLocalOf<State<Boolean>> {
    mutableStateOf(false)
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
/** A source and its recording modifier; attach [modifier] to exactly one content container. */
@Stable
class ChromeBackdropSource internal constructor(
    val backdrop: Backdrop,
    private val recordingModifier: Modifier,
    private val pausedModifier: Modifier,
    private val recordingEnabled: State<Boolean>,
    private val recorded: State<State<Boolean>>,
<<<<<<< HEAD
<<<<<<< HEAD
) {
    val modifier: Modifier get() = if (recordingEnabled.value) recordingModifier else pausedModifier
    val isReady: Boolean get() = recordingEnabled.value && recorded.value.value
}

/**
 * Miuix's source draws its children to the screen, then invokes onDraw to record them again.
 * Record the children once and let both destinations replay the same display list instead.
 * This matters for nested home/navigation sources and the dock's hidden glass/label capture.
 *
 * This is not a bitmap snapshot or a frame cache: child invalidations still record fresh
 * content. Keep the replay layer separate from the backdrop layer to avoid recording itself.
 * By default the replay layer has no extra offscreen raster pass.
 * Miuix still owns coordinates and backdrop lifecycle.
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val progressiveTopBlur: Boolean,
) {
    val modifier: Modifier get() = if (recordingEnabled.value) recordingModifier else pausedModifier
    val isReady: Boolean get() = recordingEnabled.value && recorded.value.value

    // 同窗顶栏在正文上方绘制。先挂载采样节点，绘制时引用当帧的正文层；
    // 异窗、隐藏捕获等消费者仍须等 isReady，不能把刚恢复的源视为已有画面。
    val canDrawTopChrome: Boolean
        get() = recordingEnabled.value && (progressiveTopBlur || recorded.value.value)
}

/**
 * layerBackdrop 默认只录制一次，屏幕与消费者重放同一个 GraphicsLayer。
 * 只有隐藏捕获需要另外保留正文层，供不绘制到屏幕的采样底层引用。
 * 仅采样的底色使用 underlay，避免在透明像素上重复叠画正文。
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 * Set [drawContentToScreen] to false for hidden captures: record without an alpha-zero layer
 * that can cause the renderer to skip drawing the source content.
 * [isolateContentDrawing] explicitly isolates live child commands for navigation/home sources;
 * other callers retain their existing drawing structure by default.
<<<<<<< HEAD
<<<<<<< HEAD
=======
 * [progressiveTopBlur] 可见的渐进顶栏与正文共用绘制指令，转场不切换采样源。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * [progressiveTopBlur] 可见的渐进顶栏与正文共用绘制指令，转场不切换采样源。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 * [recordingEnabled] 暂停时移除录制节点而保留源身份；普通内容照常显示，隐藏采样仍不显示。
 * [rasterizeContent] 仅供已有视口边界的导航宿主在玻璃转场时显式启用：
 * 屏幕与背景消费者复用合成纹理，子层失效仍更新画面，不冻结视频或动画。
 * 离屏纹理按源尺寸裁切，不能用于需要越界绘制的图标或隐藏光学采样。
<<<<<<< HEAD
<<<<<<< HEAD
 * [drawScreenContentDirectly] 让包含 AndroidView 的源直接绘制屏幕，背景采样单独录制。
=======
 * [drawScreenContentDirectly] 正文不绘制录制底色，仅在采样时将其置于正文下方。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * [drawScreenContentDirectly] 正文不绘制录制底色，仅在采样时将其置于正文下方。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 */
@Composable
fun rememberChromeBackdropSource(
    drawContentToScreen: Boolean = true,
    recordingBackground: Color = Color.Unspecified,
    isolateContentDrawing: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
    recordingEnabled: Boolean = LocalChromeBackdropRecordingAllowed.current,
    rasterizeContent: Boolean = false,
    backdropBackground: Color = Color.Unspecified,
    drawScreenContentDirectly: Boolean = false,
): ChromeBackdropSource {
    val effectiveRecordingEnabled = recordingEnabled &&
        (!drawContentToScreen || !LocalFoldableChromeBackdropPaused.current)
    val contentLayer = if (drawScreenContentDirectly && drawContentToScreen) null else rememberGraphicsLayer()
<<<<<<< HEAD
=======
    val rasterizeContentState = rememberUpdatedState(rasterizeContent)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    SideEffect {
        contentLayer?.compositingStrategy = if (rasterizeContent && effectiveRecordingEnabled) {
            CompositingStrategy.Offscreen
        } else {
            CompositingStrategy.Auto
        }
    }
    // Theme frames update the recording in draw, without replacing the source passed
    // to consumers or rebuilding its modifier chain. Child-layer invalidations still
    // record fresh content; this is not a frozen backdrop cache.
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    recordingEnabled: Boolean? = null,
    rasterizeContent: Boolean = false,
    backdropBackground: Color = Color.Unspecified,
    drawScreenContentDirectly: Boolean = false,
    progressiveTopBlur: Boolean = false,
): ChromeBackdropSource {
    val effectiveRecordingEnabled = (recordingEnabled ?: chromeBackdropAllowed(progressiveTopBlur)) &&
        (!drawContentToScreen || !LocalFoldableChromeBackdropPaused.current)
    val cacheCommands = progressiveTopBlur && drawContentToScreen &&
        android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU &&
        !LocalAppLowBlurBudgetForced.current.value
    val contentLayer = if (drawContentToScreen) null else rememberGraphicsLayer()
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val recordingBackgroundState = rememberUpdatedState(recordingBackground)
    val recordingEnabledState = rememberUpdatedState(effectiveRecordingEnabled)
    val density = LocalDensity.current
    val layoutDirection = LocalLayoutDirection.current
<<<<<<< HEAD
<<<<<<< HEAD
    val firstRecording = remember(contentLayer, effectiveRecordingEnabled) { CompletableDeferred<Unit>() }
    // A retained source must wait for a new frame each time its recording resumes.
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val samplingOnlyBackground = if (drawScreenContentDirectly && drawContentToScreen) {
        recordingBackground
    } else Color.Unspecified
    val backdrop = rememberLayerBackdrop(
        onDrawUnderlay = if (contentLayer == null && backdropBackground == Color.Unspecified &&
            samplingOnlyBackground == Color.Unspecified
        ) null else {
            {
                if (backdropBackground != Color.Unspecified) drawRect(backdropBackground)
                if (samplingOnlyBackground != Color.Unspecified) drawRect(samplingOnlyBackground)
                if (contentLayer != null) drawLayer(contentLayer)
            }
        },
    )
    // 只切换已有源层的合成策略。普通转场不为页面创建额外的全屏纹理。
    SideEffect {
        val layer = contentLayer ?: backdrop.graphicsLayer
        val strategy = if (rasterizeContent && effectiveRecordingEnabled) {
            CompositingStrategy.Offscreen
        } else CompositingStrategy.Auto
        if (layer.compositingStrategy != strategy) layer.compositingStrategy = strategy
    }
    val generation = if (effectiveRecordingEnabled) ChromeBackdropRegistry.generation else 0
    val firstRecording = remember(backdrop, contentLayer, effectiveRecordingEnabled, generation) { CompletableDeferred<Unit>() }
    val pendingRecording = rememberUpdatedState(firstRecording)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val recorded = remember(firstRecording) { mutableStateOf(false) }
    val currentRecording = rememberUpdatedState<State<Boolean>>(recorded)
    LaunchedEffect(firstRecording) {
        if (effectiveRecordingEnabled) {
            firstRecording.await()
            recorded.value = true
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
    val backdropBackgroundState = rememberUpdatedState(backdropBackground)
<<<<<<< HEAD
<<<<<<< HEAD
    val backdrop = rememberLayerBackdrop(onDraw = {
=======
    val backdrop = rememberLayerBackdrop(onDrawUnderlay = {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val backdrop = rememberLayerBackdrop(onDrawUnderlay = {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
        // 仅采样底色：透明内容源下的玻璃不会把模糊后的半透明文字放大成色块，屏幕画面不受影响。
        val base = backdropBackgroundState.value
        if (base != Color.Unspecified) drawRect(base)
        if (contentLayer != null) {
            drawLayer(contentLayer)
        } else {
            val background = recordingBackgroundState.value
            if (background != Color.Unspecified) drawRect(background)
<<<<<<< HEAD
<<<<<<< HEAD
            drawContent()
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
        }
        // Publish once, after the source has actually recorded; never guess using a delay.
        firstRecording.complete(Unit)
    })
<<<<<<< HEAD
    LaunchedEffect(effectiveRecordingEnabled, contentLayer, backdrop, density, layoutDirection) {
        if (!effectiveRecordingEnabled) {
            // Retained pages leave composition alive but stop publishing. Keep the stable
            // backdrop identity while releasing its full-viewport render targets.
            contentLayer?.record(density, layoutDirection, EmptyBackdropLayerSize) {}
            backdrop.graphicsLayer.record(density, layoutDirection, EmptyBackdropLayerSize) {}
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val releaseHandle = remember(contentLayer, backdrop) {
        ChromeBackdropReleaseHandle(contentLayer = contentLayer, backdrop = backdrop)
    }
    DisposableEffect(releaseHandle) {
        ChromeBackdropRegistry.register(releaseHandle)
        onDispose {
            ChromeBackdropRegistry.unregister(releaseHandle)
            releaseHandle.release()
        }
    }
    LaunchedEffect(effectiveRecordingEnabled, releaseHandle, density, layoutDirection) {
        if (!effectiveRecordingEnabled) {
            // Retained pages leave composition alive but stop publishing. Keep the stable
            // backdrop identity while releasing its full-viewport render targets.
            releaseHandle.release(density = density, layoutDirection = layoutDirection)
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
        }
    }
    return remember(backdrop, contentLayer, drawContentToScreen, isolateContentDrawing) {
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }
    return remember(backdrop, contentLayer, isolateContentDrawing, cacheCommands, drawScreenContentDirectly) {
        // 父层单独重绘时直接复用录制指令。仅显式要求正文隔离的宿主再隔离子层。
        val capture = Modifier
            .then(if (cacheCommands) Modifier.graphicsLayer() else Modifier)
            .layerBackdrop(backdrop)
            .drawWithContent {
                val pending = pendingRecording.value
                val background = recordingBackgroundState.value
                if (contentLayer == null) {
                    if (!drawScreenContentDirectly && background != Color.Unspecified) drawRect(background)
                    drawContent()
                } else {
                    contentLayer.record {
                        if (background != Color.Unspecified) drawRect(background)
                        this@drawWithContent.drawContent()
                    }
                }
                if (!pending.isCompleted) pending.complete(Unit)
            }
            .then(if (isolateContentDrawing) Modifier.graphicsLayer() else Modifier)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        ChromeBackdropSource(
            backdrop = ContinuousBackdrop(backdrop),
            recordingEnabled = recordingEnabledState,
            recorded = currentRecording,
<<<<<<< HEAD
<<<<<<< HEAD
            pausedModifier = if (drawContentToScreen) Modifier else Modifier.drawWithContent { },
            recordingModifier = Modifier.layerBackdrop(backdrop).then(
                if (contentLayer == null) Modifier else Modifier.drawWithContent {
<<<<<<< HEAD
=======
                    // 退后台同步释放会重置为 Auto；回前台首帧绘制时幂等恢复，避免跳过重组时丢离屏策略。
                    val targetStrategy = if (rasterizeContentState.value && recordingEnabledState.value) {
                        CompositingStrategy.Offscreen
                    } else {
                        CompositingStrategy.Auto
                    }
                    if (contentLayer.compositingStrategy != targetStrategy) {
                        contentLayer.compositingStrategy = targetStrategy
                    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                    contentLayer.record {
                        // An explicit animated background invalidates this recording even
                        // when the page updates only its own child graphics layers. Keep
                        // the backdrop/layer identities stable throughout theme changes.
                        val background = recordingBackgroundState.value
                        if (background != Color.Unspecified) drawRect(background)
                        // Page viewports own clipping. Hidden optical captures need their
                        // overflow intact; a global clip also changes glass rim sampling.
                        this@drawWithContent.drawContent()
                    }
                    if (drawContentToScreen) drawLayer(contentLayer)
                },
            )
                // 显式用于首页/导航的采样壳：背景色或外层录制失效时只引用内层指令。
                // Auto 图层不强制离屏纹理；子内容自行失效仍刷新，不冻结图片或视频。
                .then(if (isolateContentDrawing) Modifier.graphicsLayer() else Modifier),
=======
            progressiveTopBlur = cacheCommands,
            pausedModifier = if (drawContentToScreen) Modifier else Modifier.drawWithContent { },
            recordingModifier = capture,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            progressiveTopBlur = cacheCommands,
            pausedModifier = if (drawContentToScreen) Modifier else Modifier.drawWithContent { },
            recordingModifier = capture,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
}
