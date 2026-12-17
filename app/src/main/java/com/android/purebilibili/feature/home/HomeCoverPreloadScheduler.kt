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
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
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
private fun HomeCoverPreloadWindow.rangeFor(lane: BackgroundLane): IntRange? = when (lane) {
    BackgroundLane.NEAR -> near
    BackgroundLane.FAR -> far
=======
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
private fun HomeCoverPreloadWindow.orderFor(lane: BackgroundLane): IntProgression? {
    val range = when (lane) {
        BackgroundLane.NEAR -> near
        BackgroundLane.FAR -> far
    } ?: return null
    return if (backward) range.reversed() else range
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
}
