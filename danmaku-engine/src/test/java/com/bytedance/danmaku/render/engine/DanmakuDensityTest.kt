package com.bytedance.danmaku.render.engine

import com.bytedance.danmaku.render.engine.control.DanmakuDensity
import com.android.purebilibili.danmaku.engine.DanmakuRenderLoad
import kotlin.test.Test
import kotlin.test.assertEquals

class DanmakuDensityTest {
    @Test
    fun `short gaps do not toggle modes and seeking clears the sparse window`() {
        val density = DanmakuDensity()
        density.update(1, 0)
        density.update(4, 2_900)
        density.update(3, 3_000)
        assertEquals(DanmakuRenderLoad.ACTIVE, density.renderLoad.value)
        density.update(3, 6_000)
        assertEquals(DanmakuRenderLoad.SPARSE, density.renderLoad.value)
        density.update(5, 6_010)
        assertEquals(DanmakuRenderLoad.SPARSE, density.renderLoad.value)
        density.update(6, 6_020)
        assertEquals(DanmakuRenderLoad.ACTIVE, density.renderLoad.value)
        density.update(1, 7_000)
        density.reset()
        density.update(1, 12_000)
        assertEquals(DanmakuRenderLoad.ACTIVE, density.renderLoad.value)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun `last draw releases long gaps and the scheduled wake restores motion before text arrives`() {
        val density = DanmakuDensity()
        val load = density.renderLoad
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
        density.update(0, 0, nextFrameDelayMs = 500)
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun `last draw releases long gaps and wakes early for short gaps without disturbing sparse mode`() {
        val density = DanmakuDensity()
        val load = density.renderLoad
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
        density.update(0, 0, nextFrameDelayMs = 5000)
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
        density.update(0, 0, nextFrameDelayMs = 3000)
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
        density.update(0, 0, nextFrameDelayMs = 500)
        assertEquals(DanmakuRenderLoad.ACTIVE, load.value)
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
        density.update(8, 500)
        density.update(0, 600, nextFrameDelayMs = 400)
        assertEquals(DanmakuRenderLoad.ACTIVE, load.value)
        density.update(0, 1000, nextFrameDelayMs = 5000)
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
        density.update(0, 6000, nextFrameDelayMs = 0)
        assertEquals(DanmakuRenderLoad.ACTIVE, load.value)
        density.update(1, 6100)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        density.update(0, 9000, nextFrameDelayMs = -1)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        density.update(1, 9200)
        assertEquals(DanmakuRenderLoad.SPARSE, load.value)
        density.update(0, 9300, nextFrameDelayMs = 400)
        assertEquals(DanmakuRenderLoad.SPARSE, load.value)
        density.update(0, 9500, nextFrameDelayMs = -1)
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
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
        density.update(1, 15000)
        assertEquals(DanmakuRenderLoad.ACTIVE, load.value)
        density.reset()
        assertEquals(DanmakuRenderLoad.IDLE, load.value)
    }
}
