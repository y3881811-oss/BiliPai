// Copyright 2026, compose-miuix-ui contributors
// SPDX-License-Identifier: Apache-2.0

package top.yukonga.miuix.kmp.nav.gesture

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import kotlinx.coroutines.flow.Flow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import top.yukonga.miuix.kmp.nav.runtime.snapToFinger
=======
import top.yukonga.miuix.kmp.nav.runtime.anchoredProgress
import top.yukonga.miuix.kmp.nav.runtime.snapToFinger
import top.yukonga.miuix.kmp.nav.transition.NavMotion
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import top.yukonga.miuix.kmp.nav.runtime.anchoredProgress
import top.yukonga.miuix.kmp.nav.runtime.snapToFinger
import top.yukonga.miuix.kmp.nav.transition.NavMotion
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import top.yukonga.miuix.kmp.nav.runtime.anchoredProgress
import top.yukonga.miuix.kmp.nav.runtime.snapToFinger
import top.yukonga.miuix.kmp.nav.transition.NavMotion
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import top.yukonga.miuix.kmp.nav.runtime.anchoredProgress
import top.yukonga.miuix.kmp.nav.runtime.snapToFinger
import top.yukonga.miuix.kmp.nav.transition.NavMotion
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import top.yukonga.miuix.kmp.nav.runtime.anchoredProgress
import top.yukonga.miuix.kmp.nav.runtime.snapToFinger
import top.yukonga.miuix.kmp.nav.transition.NavMotion
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import top.yukonga.miuix.kmp.nav.runtime.anchoredProgress
import top.yukonga.miuix.kmp.nav.runtime.snapToFinger
import top.yukonga.miuix.kmp.nav.transition.NavMotion
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/**
 * Drives `animatedTop` from a predictive-back [NavBackEvent] stream, implementing the finger-
 * following half of the §7.1 double-mode contract with the grab-anchor model (invariant 6):
 *
 * - **On entry** the in-flight settle (if any) is halted FIRST via `stop()` (cancelling it
 *   through the Animatable mutex) and the anchor is sampled from the halted value — atomically,
 *   so the spring cannot advance another frame between sampling and the first snap. The anchor
 *   is the progress already travelled toward pop (`topIndex - value`, signed; negative while a
 *   pop-settle is still reeling a leaving entry out above the new top).
 * - **During the gesture** each event maps to
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 *   `animatedTop.snapToFinger(topIndex, event.progress, anchor)` — additive, strictly linear,
=======
 *   `animatedTop.snapToFinger(topIndex, event.progress * scale, anchor)` — additive, strictly linear,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
 *   `animatedTop.snapToFinger(topIndex, event.progress * scale, anchor)` — additive, strictly linear,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
 *   `animatedTop.snapToFinger(topIndex, event.progress * scale, anchor)` — additive, strictly linear,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
 *   `animatedTop.snapToFinger(topIndex, event.progress * scale, anchor)` — additive, strictly linear,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
 *   `animatedTop.snapToFinger(topIndex, event.progress * scale, anchor)` — additive, strictly linear,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 *   `animatedTop.snapToFinger(topIndex, event.progress * scale, anchor)` — additive, strictly linear,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 *   1:1 with the finger. The first event (`progress ≈ 0`) therefore lands exactly on the
 *   sampled value: zero jump when interrupting a running push/pop.
 * - The function returns when the stream completes. Convergence (commit -> `topIndex - 1`,
 *   cancel -> `topIndex`) is **not** done here: the caller handles the platform terminal signal,
 *   optionally rejecting an anomalous completion via
 *   [top.yukonga.miuix.kmp.nav.runtime.navBackCompletionDecision], and settles with the single
 *   shared spring via [top.yukonga.miuix.kmp.nav.runtime.settleTo], handing off the release
 *   velocity so the snap -> spring boundary is velocity-continuous.
 *
 * Keeping settle/decision out of this function is deliberate: `PredictiveBackHandler`'s
 * commit/cancel signal comes from the outer try/catch around the stream, not from inside it.
 *
 * @param events Per-gesture cold flow of [NavBackEvent].
 * @param animatedTop The single shared depth driver.
 * @param topIndex The current top entry index the gesture is peeling away from.
 */
internal suspend fun drivePredictiveBack(
    events: Flow<NavBackEvent>,
    animatedTop: Animatable<Float, AnimationVector1D>,
    topIndex: Int,
    isActive: () -> Boolean = { true },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    motion: NavMotion = NavMotion.Default,
    onPreviewScale: (Float) -> Unit = {},
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    motion: NavMotion = NavMotion.Default,
    onPreviewScale: (Float) -> Unit = {},
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    motion: NavMotion = NavMotion.Default,
    onPreviewScale: (Float) -> Unit = {},
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    motion: NavMotion = NavMotion.Default,
    onPreviewScale: (Float) -> Unit = {},
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    motion: NavMotion = NavMotion.Default,
    onPreviewScale: (Float) -> Unit = {},
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    motion: NavMotion = NavMotion.Default,
    onPreviewScale: (Float) -> Unit = {},
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onProgressApplied: (Float) -> Unit = {},
) {
    // Atomic grab: halt the in-flight settle, THEN read the value (spec §3.2). Order matters —
    // sampling before stop() would leave a one-frame window for the spring to advance.
    if (!isActive()) return
    animatedTop.stop()
    // stop/snap suspend while the previous Animatable owner unwinds. A newer gesture may
    // acquire the driver in that interval; the old collector must not publish into it.
    if (!isActive()) return
    val anchor = topIndex - animatedTop.value
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    events.collect { event ->
        if (!isActive()) return@collect
        animatedTop.snapToFinger(topIndex = topIndex, progress = event.progress, anchor = anchor)
        if (!isActive()) return@collect
        onProgressApplied((topIndex - animatedTop.value).coerceIn(0f, 1f))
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
    val scale = motion.previewScale(anchor)
    onPreviewScale(scale)
    events.collect { event ->
        if (!isActive()) return@collect
        animatedTop.snapToFinger(topIndex = topIndex, progress = event.progress * scale, anchor = anchor)
        if (!isActive()) return@collect
        val decisionProgress = if (scale == 1f) topIndex - animatedTop.value else {
            anchoredProgress(anchor, event.progress)
        }
        onProgressApplied(decisionProgress.coerceIn(0f, 1f))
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
