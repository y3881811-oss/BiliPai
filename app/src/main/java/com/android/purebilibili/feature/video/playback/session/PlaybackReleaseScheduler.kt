package com.android.purebilibili.feature.video.playback.session

import android.os.Handler
import android.os.Looper
import android.os.MessageQueue
import android.os.SystemClock
import android.view.View
import android.view.ViewTreeObserver
import androidx.annotation.MainThread

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private const val RELEASE_QUIET_WINDOW_MS = 64L
private const val MAX_RELEASE_DELAY_MS = 500L

/** Give the destination time to draw and settle before blocking the player's application looper. */
@MainThread
internal fun schedulePlaybackRelease(windowView: View?, release: () -> Unit) {
    val observer = windowView?.takeIf { it.isAttachedToWindow }?.viewTreeObserver
    PendingPlaybackRelease(observer, release).start()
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
internal const val RELEASE_QUIET_WINDOW_MS = 120L
internal const val MAX_RELEASE_DELAY_MS = 600L
internal const val MAX_BUSY_RELEASE_DELAY_MS = 1500L

internal fun resolvePlaybackReleaseNextDelayMs(
    elapsedSinceStartMs: Long,
    elapsedSinceLastDrawMs: Long,
    interactionBusy: Boolean,
    quietWindowMs: Long = RELEASE_QUIET_WINDOW_MS,
    maxIdleDelayMs: Long = MAX_RELEASE_DELAY_MS,
    maxBusyDelayMs: Long = MAX_BUSY_RELEASE_DELAY_MS,
): Long {
    val ceilingMs = if (interactionBusy) maxBusyDelayMs else maxIdleDelayMs
    val remainingToCeiling = ceilingMs - elapsedSinceStartMs
    if (remainingToCeiling <= 0L) return 0L
    if (interactionBusy) return minOf(quietWindowMs, remainingToCeiling)
    val remainingQuiet = quietWindowMs - elapsedSinceLastDrawMs
    if (remainingQuiet > 0L) return minOf(remainingQuiet, remainingToCeiling)
    return 0L
}

/** Give the destination time to draw and settle before blocking the player's application looper. */
@MainThread
internal fun schedulePlaybackRelease(
    windowView: View?,
    isInteractionBusy: () -> Boolean = { false },
    release: () -> Unit,
) {
    val observer = windowView?.takeIf { it.isAttachedToWindow }?.viewTreeObserver
    PendingPlaybackRelease(observer, isInteractionBusy, release).start()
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

private class PendingPlaybackRelease(
    private val observer: ViewTreeObserver?,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val isInteractionBusy: () -> Boolean,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val isInteractionBusy: () -> Boolean,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val isInteractionBusy: () -> Boolean,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val isInteractionBusy: () -> Boolean,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val isInteractionBusy: () -> Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val isInteractionBusy: () -> Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val release: () -> Unit,
) : MessageQueue.IdleHandler, ViewTreeObserver.OnDrawListener {
    private val looper = Looper.getMainLooper()
    private val handler = Handler(looper)
    private val queue = looper.queue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private var lastDrawAtMs = SystemClock.uptimeMillis()
    private val requestIdle = Runnable { queue.addIdleHandler(this) }
    private val deadline = Runnable { finish() }

    fun start() {
        if (observer?.isAlive == true) observer.addOnDrawListener(this)
        handler.postDelayed(requestIdle, RELEASE_QUIET_WINDOW_MS)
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
    private val startedAtMs = SystemClock.uptimeMillis()
    private var lastDrawAtMs = startedAtMs
    private var finished = false
    private var requestIdleScheduled = false
    private val requestIdle = Runnable {
        requestIdleScheduled = false
        if (!finished) {
            queue.removeIdleHandler(this)
            queue.addIdleHandler(this)
        }
    }
    private val deadline = Runnable { onDeadlineReached() }

    fun start() {
        if (observer?.isAlive == true) observer.addOnDrawListener(this)
        postRequestIdle(RELEASE_QUIET_WINDOW_MS)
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
        handler.postDelayed(deadline, MAX_RELEASE_DELAY_MS)
    }

    override fun onDraw() {
        lastDrawAtMs = SystemClock.uptimeMillis()
    }

    override fun queueIdle(): Boolean {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val remainingMs = lastDrawAtMs + RELEASE_QUIET_WINDOW_MS - SystemClock.uptimeMillis()
        if (remainingMs > 0) handler.postDelayed(requestIdle, remainingMs)
        else finish()
        return false
    }

    private fun finish() {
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
        if (finished) return false
        val now = SystemClock.uptimeMillis()
        val delayMs = resolvePlaybackReleaseNextDelayMs(
            elapsedSinceStartMs = now - startedAtMs,
            elapsedSinceLastDrawMs = now - lastDrawAtMs,
            interactionBusy = isInteractionBusy(),
        )
        if (delayMs > 0L) {
            postRequestIdle(delayMs)
        } else {
            finish()
        }
        return false
    }

    private fun postRequestIdle(delayMs: Long) {
        if (finished) return
        handler.removeCallbacks(requestIdle)
        requestIdleScheduled = true
        handler.postDelayed(requestIdle, delayMs)
    }

    private fun onDeadlineReached() {
        if (finished) return
        val elapsedMs = SystemClock.uptimeMillis() - startedAtMs
        val remainingBusyMs = MAX_BUSY_RELEASE_DELAY_MS - elapsedMs
        if (isInteractionBusy() && remainingBusyMs > 0L) {
            handler.postDelayed(deadline, remainingBusyMs)
            if (!requestIdleScheduled) {
                postRequestIdle(minOf(RELEASE_QUIET_WINDOW_MS, remainingBusyMs))
            }
        } else {
            finish()
        }
    }

    private fun finish() {
        if (finished) return
        finished = true
        requestIdleScheduled = false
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
        handler.removeCallbacks(requestIdle)
        handler.removeCallbacks(deadline)
        queue.removeIdleHandler(this)
        if (observer?.isAlive == true) observer.removeOnDrawListener(this)
        release()
    }
}
