package com.android.purebilibili.feature.video.ui.section

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.viewinterop.AndroidView
import com.android.purebilibili.danmaku.engine.DanmakuRenderView
import com.android.purebilibili.feature.video.danmaku.DanmakuManager
import com.android.purebilibili.feature.video.danmaku.DanmakuViewport
import com.android.purebilibili.feature.video.danmaku.configureAsPassiveDanmakuOverlay

@Composable
internal fun VideoDanmakuRenderSurface(
    manager: DanmakuManager,
    viewport: DanmakuViewport,
    useFullscreenTextSize: Boolean,
    renderingPaused: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    preserveFrameOnPause: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    preserveFrameOnPause: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    preserveFrameOnPause: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    preserveFrameOnPause: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    preserveFrameOnPause: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    preserveFrameOnPause: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    brightnessFactor: Float = 1f,
    useIndependentSurface: Boolean = false,
    surfaceVisible: Boolean = true,
    targetFrameRateHz: Float = 0f,
    modifier: Modifier = Modifier,
) {
    key(manager, useIndependentSurface) {
        val viewRef = remember { mutableStateOf<DanmakuRenderView?>(null) }
        val lastBrightnessRef = remember { floatArrayOf(1f) }
        val lastTargetFrameRateRef = remember { floatArrayOf(0f) }
        AndroidView(
            factory = { context ->
                DanmakuRenderView(
                    context = context,
                    usesIndependentSurface = useIndependentSurface,
                ).apply {
                    viewRef.value = this
                    manager.useFullscreenTextSize = useFullscreenTextSize
                    manager.updateViewport(viewport)
                    addOnLayoutChangeListener { view, _, _, _, _, _, _, _, _ ->
                        if (view.width > 0 && view.height > 0) manager.attachView(this)
                    }
                    setBackgroundColor(android.graphics.Color.TRANSPARENT)
                    configureAsPassiveDanmakuOverlay()
                    setSurfaceOverlayVisible(surfaceVisible)
                    engine.setBrightnessFactor(brightnessFactor)
                    lastBrightnessRef[0] = brightnessFactor
                    engine.setTargetFrameRateHz(targetFrameRateHz)
                    lastTargetFrameRateRef[0] = targetFrameRateHz
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    manager.setRenderingPaused(this, renderingPaused)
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
                    manager.setRenderingPaused(
                        this,
                        paused = renderingPaused,
                        preserveFrameOnPause = preserveFrameOnPause,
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
                    manager.attachView(this)
                }
            },
            // 半屏和全屏移动同一播放器时复用渲染器，保留在屏弹幕与时间线。
            // 临时离开布局只暂停；真正离开播放宿主才由 onRelease 释放。
            onReset = { view ->
                if (lastBrightnessRef[0] != 1f) {
                    view.engine.setBrightnessFactor(1f)
                    lastBrightnessRef[0] = 1f
                }
                if (lastTargetFrameRateRef[0] != 0f) {
                    view.engine.setTargetFrameRateHz(0f)
                    lastTargetFrameRateRef[0] = 0f
                }
                manager.setRenderingPaused(view, true)
            },
            update = { view ->
                viewRef.value = view
                manager.updateViewport(viewport)
                manager.useFullscreenTextSize = useFullscreenTextSize
                if (view.width > 0 && view.height > 0) {
                    val sizeTag = "${view.width}x${view.height}"
                    if (view.tag != sizeTag) {
                        view.tag = sizeTag
                        manager.attachView(view)
                    }
                }
                view.setSurfaceOverlayVisible(surfaceVisible)
                if (lastBrightnessRef[0] != brightnessFactor) {
                    view.engine.setBrightnessFactor(brightnessFactor)
                    lastBrightnessRef[0] = brightnessFactor
                }
                if (lastTargetFrameRateRef[0] != targetFrameRateHz) {
                    view.engine.setTargetFrameRateHz(targetFrameRateHz)
                    lastTargetFrameRateRef[0] = targetFrameRateHz
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                manager.setRenderingPaused(view, renderingPaused)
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
                manager.setRenderingPaused(
                    view,
                    paused = renderingPaused,
                    preserveFrameOnPause = preserveFrameOnPause,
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
            },
            onRelease = { view ->
                if (lastBrightnessRef[0] != 1f) {
                    view.engine.setBrightnessFactor(1f)
                    lastBrightnessRef[0] = 1f
                }
                if (lastTargetFrameRateRef[0] != 0f) {
                    view.engine.setTargetFrameRateHz(0f)
                    lastTargetFrameRateRef[0] = 0f
                }
                if (viewRef.value === view) viewRef.value = null
                manager.detachView(view)
            },
            modifier = modifier.onGloballyPositioned { coordinates ->
                viewRef.value?.let { view -> manager.updateViewCoordinates(view, coordinates) }
            },
        )
    }
}
