package com.bytedance.danmaku.render.engine

import android.view.View
import com.bytedance.danmaku.render.engine.control.DanmakuController

/** Common renderer host contract shared by View-backed and SurfaceView-backed danmaku renderers. */
internal interface DanmakuRenderHost {
    val controller: DanmakuController

    fun requestRenderFrame(delayMs: Long = 0L)

    fun cancelRenderFrames()

    fun setTargetFrameRateHz(fps: Float)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    fun onDisplayRefreshChanged()

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun onDisplayRefreshChanged()

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun onDisplayRefreshChanged()

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun onDisplayRefreshChanged()

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun onDisplayRefreshChanged()

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun onDisplayRefreshChanged()

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun applyDanmakuAlpha(alpha: Int)

    fun asView(): View
}
