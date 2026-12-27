package com.android.purebilibili.feature.video

import android.graphics.Bitmap
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.IntRect
import coil3.BitmapImage
import com.android.purebilibili.core.ui.components.LocalPageImageMemory
import com.android.purebilibili.core.ui.components.PageImageSlot
import com.android.purebilibili.core.ui.transition.VideoCardSourceLayout
import com.android.purebilibili.navigation3.VideoCardTransitionSession
import kotlin.math.roundToInt

/** 复用整卡像素，但播放器只能读取封面区域；标题与信息面仅属于窗口转场。 */
internal data class VideoDetailOpeningSeed(
    val bvid: String,
    val bitmap: Bitmap,
    val coverPixels: IntRect,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val clickNs: Long? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val clickNs: Long? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val clickNs: Long? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val clickNs: Long? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val clickNs: Long? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val clickNs: Long? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

internal val LocalVideoDetailOpeningSeed = staticCompositionLocalOf<VideoDetailOpeningSeed?> { null }

/** 入场预览、常驻封面与播放器交接时复用当前稿件可绘制的封面像素。 */
@Stable
internal class VideoDetailEntryCover(
    val bvid: String,
    private val previewSlot: State<PageImageSlot>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
) {
    var painter by mutableStateOf<Painter?>(null)
    var defaultInlinePreviewPlaced = false
    var playerMediaReady by mutableStateOf(false)
        private set

    val previewPainter: Painter? get() = previewSlot.value.retained
    private var playerCoverDrawPosted = false

    fun retainPreview(image: BitmapImage) {
        // The opening composable's PageAwareAsyncImage releases its painter on disposal.
        val slot = previewSlot.value
        slot.retain(slot.hold(image, BitmapPainter(image.bitmap.asImageBitmap())))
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
    private val clickNs: Long? = null,
) {
    val painter: Painter? get() = previewSlot.value.retained
    var defaultInlinePreviewPlaced = false
    private var compositionReported = false

    fun onComposed() {
        if (compositionReported) return
        compositionReported = true
        reportEntryStage("entry_composed")
    }

    var playerMediaReady by mutableStateOf(false)
        private set

    private var playerCoverDrawPosted = false
    private var loadStarted = false
    private val handoff = clickNs?.let { VideoEntryHandoff(::reportEntryStage) }

    fun takeLoadClickNs(): Long? {
        if (loadStarted) return null
        loadStarted = true
        return clickNs
    }

    fun reportReveal() {
        handoff?.coverReleased()
    }

    private fun reportEntryStage(stage: String) {
        if (clickNs != null) {
            com.android.purebilibili.core.performance.PerformanceCapture.recordDataEvent("video_detail", stage, clickNs)
        }
    }

    fun retainPreview(image: BitmapImage) {
        // The opening composable's PageAwareAsyncImage releases its painter on disposal.
        retainCover(BitmapPainter(image.bitmap.asImageBitmap()), image)
    }

    // 正式封面替换预览，页面释放时两者都由同一个槽位断开引用。
    fun retainCover(painter: Painter, image: coil3.Image? = null) {
        val slot = previewSlot.value
        if (slot.active) slot.retain(slot.hold(image, painter))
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

    fun onPlayerCoverDrawn(view: View) {
        if (playerMediaReady || playerCoverDrawPosted) return
        playerCoverDrawPosted = true
        // Draw recording must finish before removing the cover above this layer.
        view.post { playerMediaReady = true }
    }

    fun onPlayerFrameVisible() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        handoff?.surfaceReady()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        handoff?.surfaceReady()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        handoff?.surfaceReady()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        handoff?.surfaceReady()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        handoff?.surfaceReady()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        handoff?.surfaceReady()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        playerMediaReady = true
    }
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal val LocalVideoDetailEntryCover = staticCompositionLocalOf<VideoDetailEntryCover?> { null }

@Composable
internal fun rememberVideoDetailEntryCover(bvid: String): VideoDetailEntryCover {
    val memory = LocalPageImageMemory.current
    val slot = remember(bvid, memory, memory.generation) { PageImageSlot(memory) }
    val previewSlot = rememberUpdatedState(slot)
    val cover = remember(bvid) { VideoDetailEntryCover(bvid, previewSlot) }
    DisposableEffect(memory, slot) {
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
/** 两个信号可能以任意顺序到达。只计首次交接，不将缓冲恢复或取消返回当成新入口。 */
internal class VideoEntryHandoff(private val report: (String) -> Unit) {
    private var released = false
    private var ready = false

    fun coverReleased() {
        if (released) return
        released = true
        report("entry_cover_released")
        if (ready) report("entry_media_ready")
    }

    fun surfaceReady() {
        if (ready) return
        ready = true
        report("player_surface_revealed")
        if (released) report("entry_media_ready")
    }
}

internal val LocalVideoDetailEntryCover = staticCompositionLocalOf<VideoDetailEntryCover?> { null }

@Composable
internal fun rememberVideoDetailEntryCover(bvid: String, clickNs: Long? = null): VideoDetailEntryCover {
    val memory = LocalPageImageMemory.current
    val slot = remember(bvid, memory, memory.generation) { PageImageSlot(memory) }
    val previewSlot = rememberUpdatedState(slot)
    val cover = remember(bvid) {
        VideoDetailEntryCover(bvid, previewSlot, clickNs)
    }
    DisposableEffect(memory, slot) {
        cover.onComposed()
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
        memory.register(slot)
        onDispose { memory.unregister(slot) }
    }
    return cover
}

internal fun videoDetailOpeningSeed(
    bitmap: Bitmap,
    source: VideoCardTransitionSession,
): VideoDetailOpeningSeed? = resolveVideoDetailOpeningSeedCrop(
    source.cardBounds, source.coverBounds, source.sourceLayout, bitmap.width, bitmap.height,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
)?.let { VideoDetailOpeningSeed(source.bvid, bitmap, it) }
=======
)?.let { VideoDetailOpeningSeed(source.bvid, bitmap, it, source.sourcePixelOwner?.clickNs) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
)?.let { VideoDetailOpeningSeed(source.bvid, bitmap, it, source.sourcePixelOwner?.clickNs) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
)?.let { VideoDetailOpeningSeed(source.bvid, bitmap, it, source.sourcePixelOwner?.clickNs) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
)?.let { VideoDetailOpeningSeed(source.bvid, bitmap, it, source.sourcePixelOwner?.clickNs) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
)?.let { VideoDetailOpeningSeed(source.bvid, bitmap, it, source.sourcePixelOwner?.clickNs) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
)?.let { VideoDetailOpeningSeed(source.bvid, bitmap, it, source.sourcePixelOwner?.clickNs) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 卡片和封面使用同一套根坐标；先取相对位置，再映射到实际截图像素。 */
internal fun resolveVideoDetailOpeningSeedCrop(
    cardBounds: Rect?,
    coverBounds: Rect?,
    sourceLayout: VideoCardSourceLayout,
    bitmapWidth: Int,
    bitmapHeight: Int,
): IntRect? {
    if (coverBounds == null) {
        return if (sourceLayout == VideoCardSourceLayout.COVER_ONLY) {
            IntRect(0, 0, bitmapWidth, bitmapHeight)
        } else null
    }
    val card = cardBounds ?: return null
    if (card.width <= 0f || card.height <= 0f) return null
    val scaleX = bitmapWidth / card.width
    val scaleY = bitmapHeight / card.height
    val pixels = IntRect(
        ((coverBounds.left - card.left) * scaleX).roundToInt().coerceIn(0, bitmapWidth),
        ((coverBounds.top - card.top) * scaleY).roundToInt().coerceIn(0, bitmapHeight),
        ((coverBounds.right - card.left) * scaleX).roundToInt().coerceIn(0, bitmapWidth),
        ((coverBounds.bottom - card.top) * scaleY).roundToInt().coerceIn(0, bitmapHeight),
    )
    return pixels.takeIf { it.width > 0 && it.height > 0 }
}
