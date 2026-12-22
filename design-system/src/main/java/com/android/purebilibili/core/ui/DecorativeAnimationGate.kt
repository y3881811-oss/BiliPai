package com.android.purebilibili.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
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
