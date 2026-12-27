package com.android.purebilibili.feature.home

import com.android.purebilibili.core.util.AppImageLoadPriority
import com.android.purebilibili.core.util.BackgroundLane
import com.android.purebilibili.core.util.ImageLoadPriority
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

/** 两条车道独立推进；窗口变化不取消在途请求，后续请求只使用仍有效的窗口。 */
internal suspend fun consumeHomeCoverPreloadWindows(
    windowFlow: StateFlow<HomeCoverPreloadWindow>,
    priority: ImageLoadPriority = AppImageLoadPriority,
    needsPreload: (index: Int) -> Boolean = { true },
    preload: suspend (lane: BackgroundLane, index: Int, isCurrent: () -> Boolean) -> Unit,
) = coroutineScope {
    for (lane in BackgroundLane.entries) {
        launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            windowFlow.map { it.rangeFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.rangeFor(lane) == range }
=======
            windowFlow.map { it.orderFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.orderFor(lane) == range }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            windowFlow.map { it.orderFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.orderFor(lane) == range }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            windowFlow.map { it.orderFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.orderFor(lane) == range }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            windowFlow.map { it.orderFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.orderFor(lane) == range }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            windowFlow.map { it.orderFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.orderFor(lane) == range }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            windowFlow.map { it.orderFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.orderFor(lane) == range }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            windowFlow.map { it.orderFor(lane) }.distinctUntilChanged().collect { range ->
                if (range == null) return@collect
                val isCurrent = { windowFlow.value.orderFor(lane) == range }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                for (index in range) {
                    if (!isCurrent()) break
                    if (!needsPreload(index)) continue
                    priority.background(lane) {
                        if (isCurrent()) preload(lane, index, isCurrent)
                    }
                }
            }
        }
    }
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun HomeCoverPreloadWindow.rangeFor(lane: BackgroundLane): IntRange? = when (lane) {
    BackgroundLane.NEAR -> near
    BackgroundLane.FAR -> far
=======
=======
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
private fun HomeCoverPreloadWindow.orderFor(lane: BackgroundLane): IntProgression? {
    val range = when (lane) {
        BackgroundLane.NEAR -> near
        BackgroundLane.FAR -> far
    } ?: return null
    return if (backward) range.reversed() else range
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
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
