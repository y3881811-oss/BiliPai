package com.android.purebilibili.feature.video.screen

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
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.draw.drawWithContent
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
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.scale
import com.android.purebilibili.core.ui.transition.VideoCardSourceLayout
import com.android.purebilibili.core.ui.transition.VideoCardTransitionBackgroundPhase
import com.android.purebilibili.core.ui.transition.normalizeSharedElementSourceRoute
import com.android.purebilibili.core.ui.transition.resolveVideoCardWholeCardReturnHandoffAlpha
import com.android.purebilibili.core.util.CardPositionManager

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private const val MAX_WHOLE_CARD_SNAPSHOT_ASPECT_DRIFT = 1.15f
=======
private const val MAX_WHOLE_CARD_HEIGHT_ERROR_PX = 1f
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private const val MAX_WHOLE_CARD_HEIGHT_ERROR_PX = 1f
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private const val MAX_WHOLE_CARD_HEIGHT_ERROR_PX = 1f
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private const val MAX_WHOLE_CARD_HEIGHT_ERROR_PX = 1f
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private const val MAX_WHOLE_CARD_HEIGHT_ERROR_PX = 1f
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private const val MAX_WHOLE_CARD_HEIGHT_ERROR_PX = 1f
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 整卡像素按等比宽度绘制；窗口缩放或列数重排导致长宽比偏移时跳过旧快照，避免裁字或露底。 */
internal fun isWholeCardReturnSnapshotGeometryCompatible(
    bitmapWidth: Int,
    bitmapHeight: Int,
    sourceBounds: Rect?,
): Boolean {
    if (bitmapWidth <= 1 || bitmapHeight <= 1) return false
    val bounds = sourceBounds?.takeIf { it.width > 1f && it.height > 1f } ?: return false
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val bitmapAspect = bitmapWidth.toFloat() / bitmapHeight.toFloat()
    val boundsAspect = bounds.width / bounds.height
    val drift = if (boundsAspect >= bitmapAspect) {
        boundsAspect / bitmapAspect
    } else {
        bitmapAspect / boundsAspect
    }
    return drift.isFinite() && drift <= MAX_WHOLE_CARD_SNAPSHOT_ASPECT_DRIFT
=======
    // 与绘制时的等宽缩放一致，允许布局取整造成的一像素误差。
    val drawnHeight = bitmapHeight * (bounds.width / bitmapWidth)
    return kotlin.math.abs(drawnHeight - bounds.height) <= MAX_WHOLE_CARD_HEIGHT_ERROR_PX
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    // 与绘制时的等宽缩放一致，允许布局取整造成的一像素误差。
    val drawnHeight = bitmapHeight * (bounds.width / bitmapWidth)
    return kotlin.math.abs(drawnHeight - bounds.height) <= MAX_WHOLE_CARD_HEIGHT_ERROR_PX
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    // 与绘制时的等宽缩放一致，允许布局取整造成的一像素误差。
    val drawnHeight = bitmapHeight * (bounds.width / bitmapWidth)
    return kotlin.math.abs(drawnHeight - bounds.height) <= MAX_WHOLE_CARD_HEIGHT_ERROR_PX
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    // 与绘制时的等宽缩放一致，允许布局取整造成的一像素误差。
    val drawnHeight = bitmapHeight * (bounds.width / bitmapWidth)
    return kotlin.math.abs(drawnHeight - bounds.height) <= MAX_WHOLE_CARD_HEIGHT_ERROR_PX
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    // 与绘制时的等宽缩放一致，允许布局取整造成的一像素误差。
    val drawnHeight = bitmapHeight * (bounds.width / bitmapWidth)
    return kotlin.math.abs(drawnHeight - bounds.height) <= MAX_WHOLE_CARD_HEIGHT_ERROR_PX
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    // 与绘制时的等宽缩放一致，允许布局取整造成的一像素误差。
    val drawnHeight = bitmapHeight * (bounds.width / bitmapWidth)
    return kotlin.math.abs(drawnHeight - bounds.height) <= MAX_WHOLE_CARD_HEIGHT_ERROR_PX
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

internal fun resolveVideoDetailWholeCardReturnAlpha(
    depth: Float,
    returning: Boolean,
    committedIdle: Boolean,
): Float {
    if (committedIdle) return 1f
    if (!returning) return 0f
    return resolveVideoCardWholeCardReturnHandoffAlpha(depth)
}

internal class VideoDetailWholeCardReturn(
    val modifier: Modifier,
)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/**
 * 手机、大屏及所有材质共用同一份点击时整卡像素快照。只做等比缩放，不重新布局封面和文字。
 * 录制资源按详情 entry 的视频与来源身份保留，直到 entry 退出；嵌套父页不得消费子页图层。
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
// 嵌套详情各自保留整卡，清除最近一次点击的全局快照不会触及这些页面。
private class ReturnCardPixels {
    var bitmap by mutableStateOf<ImageBitmap?>(null)
}

private val retainedReturnCards = mutableSetOf<ReturnCardPixels>()

internal fun releaseBackgroundReturnCards() {
    retainedReturnCards.forEach { it.bitmap = null }
}

/**
 * 手机、大屏及所有材质共用同一份点击时整卡像素快照。只做等比缩放，不重新布局封面和文字。
 * 录制资源按详情 entry 的视频与来源身份保留，直到 entry 退出或后台深度回收；嵌套父页不得消费子页图层。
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
 */
@Composable
internal fun rememberVideoDetailWholeCardReturn(
    bvid: String,
    sourceRoute: String?,
    ownsTransition: Boolean,
    committedReturn: Boolean,
    keepLoadedContentForBackPreview: Boolean,
    sourceBounds: Rect?,
    sourceLayout: VideoCardSourceLayout,
    isNowPlayingBar: Boolean,
    depthProvider: () -> Float,
    phaseProvider: () -> VideoCardTransitionBackgroundPhase,
    gestureProvider: () -> Boolean,
): VideoDetailWholeCardReturn {
    val expectedKey = normalizeSharedElementSourceRoute(sourceRoute)?.let { "$it:${bvid.trim()}" }
    // Bind once per entry, before an asynchronous capture is ready. Mutable navigation keys
    // cannot grant an already retained parent ownership of a later child's pixels.
    val pixelOwner = remember(bvid, sourceRoute) {
        CardPositionManager.videoCardPixelOwnerFor(expectedKey)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var retained by remember(bvid, sourceRoute) { mutableStateOf<ImageBitmap?>(null) }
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
    val retained = remember(bvid, sourceRoute) { ReturnCardPixels() }
    DisposableEffect(retained) {
        retainedReturnCards.add(retained)
        onDispose {
            retainedReturnCards.remove(retained)
            retained.bitmap = null
        }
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
    val captured = CardPositionManager.lastClickedWholeCardReturnSnapshot
    val bitmap = captured?.bitmap
    val candidate: ImageBitmap? = if (ownsTransition && !isNowPlayingBar &&
        sourceLayout != VideoCardSourceLayout.COVER_ONLY && pixelOwner != null &&
        captured?.owner === pixelOwner &&
        bitmap != null && bitmap.width > 1 && bitmap.height > 1 &&
        sourceBounds != null && sourceBounds.width > 1f && sourceBounds.height > 1f
    ) bitmap else null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    SideEffect { if (retained == null && candidate != null) retained = candidate }
    val snapshot: ImageBitmap? = (retained ?: candidate)?.takeIf {
        isWholeCardReturnSnapshotGeometryCompatible(it.width, it.height, sourceBounds)
    }
    val active: () -> Boolean = {
        snapshot != null && !keepLoadedContentForBackPreview &&
            (ownsTransition || committedReturn) &&
            (committedReturn || gestureProvider() ||
                phaseProvider() == VideoCardTransitionBackgroundPhase.RETURNING)
    }
    val modifier = Modifier.videoDetailWholeCardReturnLayer(bitmap = snapshot) {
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
    SideEffect { if (retained.bitmap == null && candidate != null) retained.bitmap = candidate }
    val compatible = (retained.bitmap ?: candidate)?.let {
        isWholeCardReturnSnapshotGeometryCompatible(it.width, it.height, sourceBounds)
    } == true
    if (!compatible) return VideoDetailWholeCardReturn(Modifier)
    val active: () -> Boolean = {
        !keepLoadedContentForBackPreview &&
            committedReturn
    }
    val modifier = Modifier.videoDetailWholeCardReturnLayer({ retained.bitmap }) {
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
        if (!active()) 0f else resolveVideoDetailWholeCardReturnAlpha(
            depth = depthProvider(),
            returning = true,
            committedIdle = committedReturn && !gestureProvider() &&
                phaseProvider() == VideoCardTransitionBackgroundPhase.IDLE,
        )
    }
    return VideoDetailWholeCardReturn(modifier)
}

/** 整卡像素在同一透明度组中绘制，避免封面、角标和信息区各自裁切或各自叠化。 */
internal fun Modifier.videoDetailWholeCardReturnLayer(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    bitmap: ImageBitmap?,
    alphaProvider: () -> Float,
): Modifier {
    // 无有效快照的正常播放入口不额外建立全屏合成层。
    if (bitmap == null || bitmap.width <= 1 || bitmap.height <= 1) return this
    return drawWithContent {
        val alpha = alphaProvider().coerceIn(0f, 1f)
        if (alpha <= 0f) {
            drawContent()
        } else {
            // 内层持有实时内容的绘制指令，只有实际内容失效才重新录制。
            // 叠化只改整组图层属性，快照完全不透明时才跳过实时内容。
            if (alpha < 1f) drawContent()
            // 快照本身已是单张合成位图，直接调制透明度与整组叠化等价。
            // 无需再创建全屏 saveLayer；实时内容由内层整组透明度承接，避免重叠组件变色。
            // FillWidthTop 的导航补偿已统一两轴比例，整卡只按宽度缩放一次。
            val sourcePixelScale = size.width / bitmap.width
            clipRect {
                scale(sourcePixelScale, sourcePixelScale, pivot = Offset.Zero) {
                    drawImage(bitmap, alpha = alpha)
                }
            }
        }
    }.graphicsLayer {
        // 只在图层阶段读进度，不让进度每帧驱动详情正文重新执行 drawContent。
        // Auto 保留重叠内容的整组混合语义，不能改成逐绘制指令调制 alpha。
        alpha = 1f - alphaProvider().coerceIn(0f, 1f)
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
    // 绘制节点只保留槽位，后台不再提交帧时也能同步断开位图引用。
    pixels: () -> ImageBitmap?,
    alphaProvider: () -> Float,
): Modifier {
    return drawWithCache {
        val bounds = Rect(Offset.Zero, size)
        val paint by lazy(LazyThreadSafetyMode.NONE) { Paint() }
        onDrawWithContent {
            val bitmap = pixels()
            val weight = alphaProvider().coerceIn(0f, 1f)
            if (bitmap == null || weight <= 0f) {
                drawContent()
                return@onDrawWithContent
            }
            val sourcePixelScale = size.width / bitmap.width
            if (weight >= 1f) {
                clipRect {
                    scale(sourcePixelScale, sourcePixelScale, pivot = Offset.Zero) { drawImage(bitmap) }
                }
                return@onDrawWithContent
            }
            // 仅交接期间隔离合成。先减去实时画面的对应权重，再叠加预乘色，
            // 使不透明封面不重复压暗底图，透明圆角也不会把壁纸加亮。
            val canvas = drawContext.canvas
            canvas.saveLayer(bounds, paint)
            try {
                drawContent()
                drawRect(Color.Black, alpha = weight, blendMode = BlendMode.DstOut)
                clipRect {
                    scale(sourcePixelScale, sourcePixelScale, pivot = Offset.Zero) {
                        drawImage(bitmap, alpha = weight, blendMode = BlendMode.Plus)
                    }
                }
            } finally {
                canvas.restore()
            }
        }
    }.graphicsLayer()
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
