package com.android.purebilibili.danmaku.engine

import android.content.Context
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import android.hardware.display.DisplayManager
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import android.hardware.display.DisplayManager
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import android.hardware.display.DisplayManager
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import android.hardware.display.DisplayManager
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.hardware.display.DisplayManager
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.hardware.display.DisplayManager
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import com.bytedance.danmaku.render.engine.DanmakuRenderHost
import com.bytedance.danmaku.render.engine.DanmakuSurfaceView
import com.bytedance.danmaku.render.engine.DanmakuView
import com.bytedance.danmaku.render.engine.utils.CMD_SET_TOUCHABLE

/** Android View host that keeps the vendored renderer out of app-layer APIs. */
class DanmakuRenderView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
    val usesIndependentSurface: Boolean = false,
) : FrameLayout(context, attrs, defStyleAttr) {

    private val rendererHost: DanmakuRenderHost = if (usesIndependentSurface) {
        DanmakuSurfaceView(context)
    } else {
        DanmakuView(context)
    }

    private val rendererView: View = rendererHost.asView()

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val danmakuRenderLoad = rendererHost.controller.densityTracker.renderLoad

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val danmakuRenderLoad = rendererHost.controller.densityTracker.renderLoad

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val danmakuRenderLoad = rendererHost.controller.densityTracker.renderLoad

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val danmakuRenderLoad = rendererHost.controller.densityTracker.renderLoad

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val danmakuRenderLoad = rendererHost.controller.densityTracker.renderLoad

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val danmakuRenderLoad = rendererHost.controller.densityTracker.renderLoad

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val engine: DanmakuEngine = ByteDanceDanmakuEngine(rendererHost)

    init {
        clipChildren = false
        clipToPadding = false
        addView(
            rendererView,
            LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT)
        )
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
    private var observedRefreshRate = 0f
    private var observedModeId = -1
    private val displayListener = object : DisplayManager.DisplayListener {
        override fun onDisplayAdded(displayId: Int) = Unit
        override fun onDisplayRemoved(displayId: Int) = Unit
        override fun onDisplayChanged(displayId: Int) {
            val panel = display ?: return
            if (!isAttachedToWindow || panel.displayId != displayId) return
            val rate = panel.refreshRate
            val mode = panel.mode.modeId
            if (rate == observedRefreshRate && mode == observedModeId) return
            observedRefreshRate = rate
            observedModeId = mode
            rendererHost.onDisplayRefreshChanged()
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        observedRefreshRate = display?.refreshRate ?: 0f
        observedModeId = display?.mode?.modeId ?: -1
        context.getSystemService(DisplayManager::class.java)?.registerDisplayListener(displayListener, null)
    }

    override fun onDetachedFromWindow() {
        context.getSystemService(DisplayManager::class.java)?.unregisterDisplayListener(displayListener)
        super.onDetachedFromWindow()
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
    fun setRendererTouchable(touchable: Boolean) {
        rendererView.isClickable = touchable
        rendererView.isLongClickable = touchable
        rendererHost.controller.executeCommand(CMD_SET_TOUCHABLE, param = touchable)
    }

    /**
     * Controls visibility of the inner renderer surface directly.
     * Essential for SurfaceView mode because parent Compose `graphicsLayer { alpha = 0f }`
     * does not hide an independent SurfaceFlinger plane.
     */
    fun setSurfaceOverlayVisible(visible: Boolean) {
        val targetVisibility = if (visible) View.VISIBLE else View.INVISIBLE
        if (rendererView.visibility != targetVisibility) {
            rendererView.visibility = targetVisibility
        }
    }

    fun releaseRenderer() {
        engine.close()
        removeAllViews()
    }
}
