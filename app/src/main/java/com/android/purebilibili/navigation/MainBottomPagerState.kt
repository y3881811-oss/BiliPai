package com.android.purebilibili.navigation

import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.Transition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.core.snap
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.mutableStateOf
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import com.android.purebilibili.core.ui.motion.AppTabIndicatorMotion
import com.android.purebilibili.core.ui.motion.iosMorphTween

/** 底栏内容与指示器共用转场；远距离切换只交换两端页面，不穿过中间栏目。 */
@Stable
internal class MainBottomPagerState(
    private val transitionState: MutableTransitionState<Int>,
    val transition: Transition<Int>,
    private val indicatorPositionState: State<Float>,
    private val pageCount: State<Int>,
    private val reduceMotionState: State<Boolean>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val snapTargetPageState: androidx.compose.runtime.MutableState<Int?>,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val snapTargetPageState: androidx.compose.runtime.MutableState<Int?>,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val snapTargetPageState: androidx.compose.runtime.MutableState<Int?>,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val snapTargetPageState: androidx.compose.runtime.MutableState<Int?>,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val snapTargetPageState: androidx.compose.runtime.MutableState<Int?>,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val snapTargetPageState: androidx.compose.runtime.MutableState<Int?>,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    private var lastSettledPage by mutableIntStateOf(transitionState.currentState)
    val selectedPage: Int get() = transitionState.targetState
    // Transition 中途改向时 currentState 会变成上一个目标，它不一定真正落位过。
    val settledPage: Int get() = if (transitionState.isIdle) transitionState.currentState else lastSettledPage
    val isNavigating: Boolean get() = !transitionState.isIdle
    val isScrollInProgress: Boolean get() = isNavigating
    val reduceMotion: Boolean get() = reduceMotionState.value
    val indicatorPosition: Float get() = indicatorPositionState.value

    val indicatorPositionProvider: () -> Float = { indicatorPosition }
    val scrollInProgressProvider: () -> Boolean = { isScrollInProgress }
    val programmaticNavigationProvider: () -> Boolean = { isNavigating }
    val targetPositionProvider: () -> Float = { selectedPage.toFloat() }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun recordSettledPage() {
        if (transitionState.isIdle) lastSettledPage = transitionState.currentState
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
    fun shouldSnapTo(targetIndex: Int): Boolean = snapTargetPageState.value == targetIndex

    fun recordSettledPage() {
        if (transitionState.isIdle) {
            lastSettledPage = transitionState.currentState
            if (snapTargetPageState.value == transitionState.currentState) {
                snapTargetPageState.value = null
            }
        }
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

    fun switchToPage(targetIndex: Int) {
        val lastPage = pageCount.value - 1
        if (lastPage < 0) return
        // Transition 从正在显示的位置改向；连续点击不取消旧协程再跳回 Pager 的预跳位置。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        transitionState.targetState = targetIndex.coerceIn(0, lastPage)
    }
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
        snapTargetPageState.value = null
        transitionState.targetState = targetIndex.coerceIn(0, lastPage)
    }

    /** 伴随外层路由弹栈返回 MainHost 时直接落位目标 Tab，避免叠加第二层水平滑页。 */
    fun snapToPage(targetIndex: Int) {
        val lastPage = pageCount.value - 1
        if (lastPage < 0) return
        val clamped = targetIndex.coerceIn(0, lastPage)
        snapTargetPageState.value = clamped
        transitionState.targetState = clamped
    }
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

@Composable
internal fun rememberMainBottomPagerState(
    pageCount: Int,
    initialPage: Int = 0,
    reduceMotion: Boolean = false,
): MainBottomPagerState {
    val transitionState = rememberSaveable(
        saver = Saver<MutableTransitionState<Int>, Int>(
            save = { it.targetState },
            restore = { MutableTransitionState(it) },
        ),
    ) { MutableTransitionState(initialPage) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val transition = rememberTransition(transitionState, label = "bottom-tab")
    val indicatorPosition = transition.animateFloat(
        transitionSpec = {
            if (reduceMotion) snap() else iosMorphTween(AppTabIndicatorMotion.DurationMillis)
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
    val snapTargetPageState = remember { mutableStateOf<Int?>(null) }
    val transition = rememberTransition(transitionState, label = "bottom-tab")
    val indicatorPosition = transition.animateFloat(
        transitionSpec = {
            if (reduceMotion || snapTargetPageState.value == targetState) {
                snap()
            } else {
                iosMorphTween(AppTabIndicatorMotion.DurationMillis)
            }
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
        },
        label = "bottom-tab-indicator",
    ) { it.toFloat() }
    val latestPageCount = rememberUpdatedState(pageCount)
    val latestReduceMotion = rememberUpdatedState(reduceMotion)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val state = remember(transitionState, transition, indicatorPosition) {
        MainBottomPagerState(transitionState, transition, indicatorPosition, latestPageCount, latestReduceMotion)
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
    val state = remember(transitionState, transition, indicatorPosition, snapTargetPageState) {
        MainBottomPagerState(
            transitionState = transitionState,
            transition = transition,
            indicatorPositionState = indicatorPosition,
            pageCount = latestPageCount,
            reduceMotionState = latestReduceMotion,
            snapTargetPageState = snapTargetPageState,
        )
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
    SideEffect { state.recordSettledPage() }
    return state
}
