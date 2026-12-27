package com.android.purebilibili.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onVisibilityChanged
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

<<<<<<< HEAD
<<<<<<< HEAD
/** Stops decorative loops on retained offscreen pages and behind unfocused windows. */
class DecorativeAnimationGate {
    var inViewport by mutableStateOf(false)
    var resumed by mutableStateOf(false)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var allowed by mutableStateOf(false)
    val active: Boolean get() = inViewport && resumed && allowed

=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    var pageActive by mutableStateOf(true)
    var allowed by mutableStateOf(false)
    val active: Boolean get() = inViewport && resumed && allowed

    /** 功能交互（如指示器拖动）在可见、活跃且页面未隐藏时可用，不受减弱动态效果或分屏失焦阻断。 */
    val interactiveVisible: Boolean get() = inViewport && resumed && pageActive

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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** Stops decorative loops on retained offscreen pages, unfocused windows, and high-priority transitions. */
class DecorativeAnimationGate {
    var inViewport by mutableStateOf(false)
    var resumed by mutableStateOf(false)
    var pageActive by mutableStateOf(true)
    var allowed by mutableStateOf(false)
    var motionLocked by mutableStateOf(false)
    val active: Boolean get() = inViewport && resumed && allowed && !motionLocked

    /** 功能交互（如指示器拖动）在可见、活跃且页面未隐藏时可用，不受减弱动态效果、高优动画锁或分屏失焦阻断。 */
    val interactiveVisible: Boolean get() = inViewport && resumed && pageActive

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val modifier = Modifier.onVisibilityChanged(minFractionVisible = 0f) { visible ->
        inViewport = visible
    }
}

@Composable
fun rememberDecorativeAnimationGate(
    // 用户触发的有限动作可独立于卡片进场设置，仍遵守系统减弱动效与可见性。
    respectComponentMotion: Boolean = true,
    // 有限反馈由播放器显示静态完成姿态并计时，减少动态时仍需传递可见性。
    respectSystemReduceMotion: Boolean = true,
): DecorativeAnimationGate {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val gate = remember(lifecycle) { DecorativeAnimationGate() }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val allowed = (!respectComponentMotion || LocalComponentMotionEnabled.current) &&
        (!respectSystemReduceMotion || !LocalSystemReduceMotion.current) &&
        LocalWindowInfo.current.isWindowFocused && rememberVisualWorkActive()
    androidx.compose.runtime.SideEffect { gate.allowed = allowed }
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
    val pageActive = LocalVisualWorkAllowed.current
    val allowed = (!respectComponentMotion || LocalComponentMotionEnabled.current) &&
        (!respectSystemReduceMotion || !LocalSystemReduceMotion.current) &&
        LocalWindowInfo.current.isWindowFocused && rememberVisualWorkActive()
    androidx.compose.runtime.SideEffect {
        gate.pageActive = pageActive
        gate.allowed = allowed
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LaunchedEffect(gate) {
        HighPriorityMotionLock.isActive.collect { locked ->
            gate.motionLocked = locked
        }
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    DisposableEffect(lifecycle, gate) {
        gate.resumed = lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)
        val observer = LifecycleEventObserver { _, _ ->
            gate.resumed = lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)
        }
        lifecycle.addObserver(observer)
        onDispose { lifecycle.removeObserver(observer) }
    }
    return gate
}
