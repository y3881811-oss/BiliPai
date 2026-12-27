package com.bytedance.danmaku.render.engine

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Choreographer cadence controller.
 *
 * - Default (`targetFrameRateHz <= 0f`): native VSync cadence (zero skipped VSyncs).
 * - With a positive `targetFrameRateHz`: applies software VSync pacing ONLY when the
 *   display refresh rate is an integer multiple of the target (e.g. 120Hz -> 60/30Hz,
 *   90Hz -> 30Hz, 60Hz -> 30Hz) or unknown, so non-divisor panels (e.g. 90Hz with 60Hz
 *   target) never degrade into uneven 45fps judder while still allowing `Surface.setFrameRate`
 *   to switch LTPO panels natively in hardware.
 */
internal fun isHarmonicFrameRateDivisor(
    displayRefreshRateHz: Float,
    targetFrameRateHz: Float,
): Boolean {
    if (!targetFrameRateHz.isFinite() || targetFrameRateHz <= 0f) return false
    if (!displayRefreshRateHz.isFinite() || displayRefreshRateHz <= 0f) return true
    if (displayRefreshRateHz <= targetFrameRateHz + 1.5f) return false
    val ratio = displayRefreshRateHz / targetFrameRateHz
    val nearest = ratio.roundToInt()
    return nearest >= 2 && abs(ratio - nearest) <= 0.08f
}

internal class RenderFrameCadence {
    private var lastFrameNs: Long? = null
    private var targetFrameRateHz: Float = 0f
    private var displayRefreshRateHz: Float = 0f
    private var minFrameIntervalNs: Long = 0L

    fun updateCadence(targetFps: Float, displayHz: Float = 0f) {
        val sanitizedTarget = if (targetFps.isFinite() && targetFps > 0f) targetFps else 0f
        val sanitizedDisplay = if (displayHz.isFinite() && displayHz > 0f) displayHz else 0f
        if (targetFrameRateHz == sanitizedTarget && displayRefreshRateHz == sanitizedDisplay) return
        targetFrameRateHz = sanitizedTarget
        displayRefreshRateHz = sanitizedDisplay
        minFrameIntervalNs = if (isHarmonicFrameRateDivisor(sanitizedDisplay, sanitizedTarget)) {
            val nominalNs = (1_000_000_000.0 / sanitizedTarget).toLong()
            // Allow 1/8th-frame VSync jitter tolerance so minor Choreographer phase drift
            // never drops a harmonic tick onto the next cycle.
            (nominalNs - nominalNs / 8L).coerceAtLeast(1L)
        } else {
            0L
        }
    }

    fun shouldRender(frameTimeNs: Long): Boolean {
        val prev = lastFrameNs ?: return true
        if (frameTimeNs <= prev) return false
        val minInterval = minFrameIntervalNs
        return minInterval <= 0L || (frameTimeNs - prev) >= minInterval
    }

    fun onFrame(frameTimeNs: Long) {
        lastFrameNs = frameTimeNs
    }

    fun reset() {
        lastFrameNs = null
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
/** 以目标时间线选取 VSync。保留小数余量，90Hz 上的 60fps 不会退成每两帧一次。 */
internal class RenderFrameCadence {
    private var lastFrameNs = Long.MIN_VALUE
    private var nextFrameNs = Long.MIN_VALUE
    private var intervalNs = 0L
    private var toleranceNs = 0L

    fun updateCadence(targetFps: Float, displayHz: Float = 0f) {
        val limited = targetFps.isFinite() && targetFps > 0f &&
            (!displayHz.isFinite() || displayHz <= 0f || displayHz > targetFps + 1.5f)
        val interval = if (limited) (1_000_000_000.0 / targetFps).toLong() else 0L
        if (intervalNs == interval) return
        intervalNs = interval
        toleranceNs = minOf(interval / 16, 500_000L)
        nextFrameNs = Long.MIN_VALUE
    }

    fun shouldRender(frameTimeNs: Long): Boolean =
        frameTimeNs > lastFrameNs && (intervalNs == 0L || frameTimeNs + toleranceNs >= nextFrameNs)

    fun onFrame(frameTimeNs: Long) {
        lastFrameNs = frameTimeNs
        if (intervalNs == 0L) return
        // 暂停、遮挡或长帧后重新起算，禁止补画积压帧。
        nextFrameNs = if (nextFrameNs == Long.MIN_VALUE || frameTimeNs - nextFrameNs >= intervalNs) {
            frameTimeNs + intervalNs
        } else {
            nextFrameNs + intervalNs
        }
    }

    fun reset() {
        lastFrameNs = Long.MIN_VALUE
        nextFrameNs = Long.MIN_VALUE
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
}
