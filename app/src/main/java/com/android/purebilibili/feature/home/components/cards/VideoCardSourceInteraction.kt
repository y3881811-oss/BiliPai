package com.android.purebilibili.feature.home.components.cards

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.util.CardPositionManager
import kotlinx.coroutines.withTimeoutOrNull
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.util.CardPositionManager
import kotlinx.coroutines.withTimeoutOrNull
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.util.CardPositionManager
import kotlinx.coroutines.withTimeoutOrNull
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.util.CardPositionManager
import kotlinx.coroutines.withTimeoutOrNull
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.util.CardPositionManager
import kotlinx.coroutines.withTimeoutOrNull
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.util.CardPositionManager
import kotlinx.coroutines.withTimeoutOrNull
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.yield

/** Transient input state; the clicked navigation source is retained separately by identity. */
internal class VideoCardSourceInteraction {
    private var pressed by mutableStateOf(false)
    var clickPending by mutableStateOf(false)
        private set
    val preparing: Boolean get() = pressed || clickPending

    fun press() { pressed = true }
    fun release() { pressed = false }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun requestClick() { clickPending = true }
    fun cancel() {
        pressed = false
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
    private var pendingClickNs: Long? = null
    fun clickTimeNs(): Long = pendingClickNs ?: System.nanoTime()

    fun requestClick() {
        if (!clickPending) pendingClickNs = System.nanoTime()
        clickPending = true
    }
    fun cancel() {
        pressed = false
        pendingClickNs = null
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
        clickPending = false
    }
}

/** 快照允许准备时等待录制；滚动或图片加载门控只控制快照，不能丢弃已收到的点击。 */
@Composable
internal fun VideoCardPreparedClickEffect(
    interaction: VideoCardSourceInteraction,
    capture: VideoCardCaptureState?,
    allowed: Boolean,
    onClick: () -> Unit,
) {
    val currentOnClick by rememberUpdatedState(onClick)
    LaunchedEffect(interaction, interaction.clickPending, capture, allowed) {
        if (!interaction.clickPending) {
            if (!allowed) interaction.cancel()
            return@LaunchedEffect
        }
        if (allowed) {
            if (capture == null) return@LaunchedEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            capture.awaitSourceRecorded()
            // Completion can be signalled inside draw; return to the UI queue before navigation.
            yield()
        }
        // No suspension between this check, freezing the source and starting navigation.
        if (interaction.clickPending) {
            currentOnClick()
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
            if (!capture.sourceRecorded) {
                withTimeoutOrNull(64L) {
                    capture.awaitSourceRecorded()
                }
                // 录制可能在 draw 内唤醒协程，先回到 UI 队列。按下时已录好的图层无需再排队。
                yield()
            }
        }
        // No suspension between this check, freezing the source and starting navigation.
        if (interaction.clickPending) {
            // 网格卡在录制完成后才登记来源，等待期间已登记的新点击优先。
            val latest = CardPositionManager.lastClickedVideoPixelOwner
            if (latest == null || latest.clickNs <= interaction.clickTimeNs()) currentOnClick()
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
            interaction.cancel()
        }
    }
}
