package com.android.purebilibili.feature.home.components.miuix

<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.setGlassRoundRect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.setGlassRoundRect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import kotlinx.coroutines.CoroutineScope
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import kotlinx.coroutines.CoroutineStart
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import kotlinx.coroutines.CoroutineStart
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import kotlinx.coroutines.CoroutineStart
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import kotlinx.coroutines.CoroutineStart
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import kotlinx.coroutines.CoroutineStart
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import kotlinx.coroutines.CoroutineStart
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class InteractiveHighlight(
    val animationScope: CoroutineScope,
    val position: (size: Size, offset: Offset) -> Offset = { _, offset -> offset },
    /** A dock can use its existing press spring for drag, tap and pager feedback. */
    val pressProgressProvider: (() -> Float)? = null,
    /** Optional motion light, combined with the pointer light without replacing its lifetime. */
    val motionProgressProvider: (() -> Float)? = null,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val continuousCorners: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val continuousCorners: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {

    private val pressProgressAnimationSpec = interactiveHighlightPressSpec()
    private val positionAnimationSpec = interactiveHighlightPositionSpec()

    private val pressProgressAnimation =
        Animatable(0f, 0.001f)
    private val positionAnimation =
        Animatable(Offset.Zero, Offset.VectorConverter, Offset.VisibilityThreshold)

    private var startPosition = Offset.Zero
    private var requestedPosition = Offset.Zero
    val currentPosition: Offset get() = requestedPosition
    val offset: Offset get() = positionAnimation.value - startPosition

    private var pressJob: Job? = null
    private var positionJob: Job? = null

    fun setPressed(pressed: Boolean) {
        if (pressProgressProvider != null) return
        pressJob?.cancel()
        pressJob = animationScope.launch {
            pressProgressAnimation.animateTo(
                if (pressed) 1f else 0f,
                pressProgressAnimationSpec,
            )
        }
    }

    /** Read in draw so non-pointer selection light shares the capsule's current geometry. */
    var drawPositionProvider: ((Size) -> Offset?)? = null

    private val highlight = com.android.purebilibili.core.ui.components.AppPressHighlight()

    val modifier: Modifier = Modifier.drawWithCache {
        val pill = createClipPath(size)
        onDrawWithContent {
            drawContent()
            drawHighlight(pill)
        }
    }

    /** 玻璃捕获层先照亮材质，再绘制选中内容，避免加亮混合改变图标与文字的主题色。 */
    val backgroundModifier: Modifier = Modifier.drawWithCache {
        val pill = createClipPath(size)
        onDrawBehind { drawHighlight(pill) }
    }

    // 轮廓只随绘制尺寸重建；按压进度和指尖位置仍在绘制阶段读取。
    private fun createClipPath(size: Size): Path = Path().apply {
<<<<<<< HEAD
<<<<<<< HEAD
        addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(size.minDimension / 2f)))
=======
        if (continuousCorners) setGlassRoundRect(androidx.compose.ui.geometry.Rect(Offset.Zero, size), size.minDimension / 2f)
        else addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(size.minDimension / 2f)))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (continuousCorners) setGlassRoundRect(androidx.compose.ui.geometry.Rect(Offset.Zero, size), size.minDimension / 2f)
        else addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(size.minDimension / 2f)))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    private fun DrawScope.drawHighlight(pill: Path) {
        clipPath(pill) {
            highlight.draw(
                this,
                maxOf(
                    pressProgressProvider?.invoke() ?: pressProgressAnimation.value,
                    motionProgressProvider?.invoke() ?: 0f,
                ),
                drawPositionProvider?.invoke(size) ?: position(size, positionAnimation.value),
            )
        }
    }

    /** Driven by the indicator's existing pointer owner; never installs another recognizer. */
    fun start(point: Offset) {
        startPosition = point
        updatePosition(point)
        setPressed(true)
    }

    fun updatePosition(point: Offset) {
        requestedPosition = point
        positionJob?.cancel()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        positionJob = animationScope.launch { positionAnimation.snapTo(point) }
=======
        positionJob = animationScope.launch(start = CoroutineStart.UNDISPATCHED) {
            positionAnimation.snapTo(point)
        }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        positionJob = animationScope.launch(start = CoroutineStart.UNDISPATCHED) {
            positionAnimation.snapTo(point)
        }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        positionJob = animationScope.launch(start = CoroutineStart.UNDISPATCHED) {
            positionAnimation.snapTo(point)
        }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        positionJob = animationScope.launch(start = CoroutineStart.UNDISPATCHED) {
            positionAnimation.snapTo(point)
        }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        positionJob = animationScope.launch(start = CoroutineStart.UNDISPATCHED) {
            positionAnimation.snapTo(point)
        }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        positionJob = animationScope.launch(start = CoroutineStart.UNDISPATCHED) {
            positionAnimation.snapTo(point)
        }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    fun release() {
        setPressed(false)
        positionJob?.cancel()
        positionJob = animationScope.launch {
            positionAnimation.animateTo(startPosition, positionAnimationSpec)
        }
    }

    /** 不可见时直接清理手势高光，不启动回程动画。 */
    suspend fun cancel() {
        pressJob?.cancel()
        positionJob?.cancel()
        pressProgressAnimation.snapTo(0f)
        requestedPosition = startPosition
        positionAnimation.snapTo(startPosition)
    }
    /** Compatibility observer for side rails without an indicator feedback callback. */
    val gestureModifier: Modifier = Modifier.pointerInput(this) {
        inspectDragGestures(
            onDragStart = { start(it.position) },
            onDragEnd = { release() },
            onDragCancel = { release() },
        ) { change, _ -> updatePosition(change.position) }
    }

}
