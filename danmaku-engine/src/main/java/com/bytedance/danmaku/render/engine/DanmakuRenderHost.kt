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
=======
    fun onDisplayRefreshChanged()

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
    fun applyDanmakuAlpha(alpha: Int)

    fun asView(): View
}
