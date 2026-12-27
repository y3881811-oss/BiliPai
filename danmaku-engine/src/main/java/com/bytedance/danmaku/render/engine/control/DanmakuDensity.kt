package com.bytedance.danmaku.render.engine.control

import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

private const val SPARSE_WINDOW_MS = 3_000L

internal class DanmakuDensity {
    private val load = MutableStateFlow(DanmakuRenderLoad.IDLE)
    val renderLoad = load.asStateFlow()
    private var sparseSinceMs = -1L

    fun update(visibleCount: Int, renderTimeMs: Long, nextFrameDelayMs: Long = 0L) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        // 空场时可能不再有绘制回调。沿用渲染器的唤醒计划，不为判断空闲额外请求帧。
        if (visibleCount == 0 && nextFrameDelayMs != 0L) {
            if (nextFrameDelayMs < 0L || nextFrameDelayMs >= SPARSE_WINDOW_MS) reset()
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        // 空场时可能不再有绘制回调。沿用渲染器的唤醒计划，不为判断空闲额外请求帧；
        // 短间隔（< 3s）从 IDLE 提前唤醒到 ACTIVE，避免临近弹幕出现时才切换显示模式。
        if (visibleCount == 0 && nextFrameDelayMs != 0L) {
            if (nextFrameDelayMs < 0L || nextFrameDelayMs >= SPARSE_WINDOW_MS) {
                reset()
            } else if (load.value == DanmakuRenderLoad.IDLE) {
                sparseSinceMs = -1L
                load.value = DanmakuRenderLoad.ACTIVE
            }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            return
        }
        if (visibleCount >= 6) {
            sparseSinceMs = -1L
            if (load.value != DanmakuRenderLoad.ACTIVE) load.value = DanmakuRenderLoad.ACTIVE
            return
        }
        if (load.value == DanmakuRenderLoad.SPARSE) return
        if (load.value == DanmakuRenderLoad.IDLE) load.value = DanmakuRenderLoad.ACTIVE
        when {
            visibleCount > 3 -> sparseSinceMs = -1L
            sparseSinceMs < 0L -> sparseSinceMs = renderTimeMs
            renderTimeMs - sparseSinceMs >= SPARSE_WINDOW_MS -> load.value = DanmakuRenderLoad.SPARSE
        }
    }

    fun reset() {
        sparseSinceMs = -1L
        if (load.value != DanmakuRenderLoad.IDLE) load.value = DanmakuRenderLoad.IDLE
    }
}
