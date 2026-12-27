package com.android.purebilibili.core.ui

import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.currentStateAsState
<<<<<<< HEAD
<<<<<<< HEAD
=======
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b

/** Visual work only; never gates audio, downloads, casting or persistence. */
val LocalVisualWorkAllowed = compositionLocalOf { true }

<<<<<<< HEAD
=======
=======
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Visual work only; never gates audio, downloads, casting or persistence. */
object LocalVisualWorkAllowed {
    private val allowed = androidx.compose.runtime.mutableStateOf(true)
    private val blocked = androidx.compose.runtime.mutableStateOf(false)
    private val local = compositionLocalOf<androidx.compose.runtime.State<Boolean>> { allowed }

    val state: androidx.compose.runtime.State<Boolean>
        @Composable @androidx.compose.runtime.ReadOnlyComposable get() = local.current
    val current: Boolean
        @Composable @androidx.compose.runtime.ReadOnlyComposable get() = state.value

    infix fun provides(enabled: Boolean) = local provides (if (enabled) allowed else blocked)
    infix fun provides(enabled: androidx.compose.runtime.State<Boolean>) = local provides enabled
}

/** For checks made only on press, avoid subscribing an idle card to every pager transition. */
@Composable
fun rememberVisualWorkActiveState(): androidx.compose.runtime.State<Boolean> {
    val permission = LocalVisualWorkAllowed.state
    val lifecycle = LocalLifecycleOwner.current.lifecycle.currentStateAsState()
    val window = LocalWindowInfo.current
    return remember(permission, lifecycle, window) {
        androidx.compose.runtime.derivedStateOf {
            shouldRunVisualWork(
                pageActive = permission.value,
                resumed = lifecycle.value.isAtLeast(Lifecycle.State.RESUMED),
                focused = window.isWindowFocused,
            )
        }
    }
}

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * 引用计数式高优动画降载锁。
 *
 * 页面共享转场、预测返回、大图下拉关闭等高帧率敏感阶段持锁；期间非关键后台视觉任务
 * （如封面远近场预载、封面取色）可自动避让，释放主线程与解码带宽给关键帧，
 * 释放时按 token 幂等回收，避免嵌套动画互相提前解锁或泄漏。
 */
class HighPriorityMotionLockController {
    private val lock = Any()
    private val activeTokens = LinkedHashSet<Any>()
    private val _isActive = MutableStateFlow(false)

    val isActive: StateFlow<Boolean> = _isActive.asStateFlow()

    val activeCount: Int
        get() = synchronized(lock) { activeTokens.size }

    fun acquire(token: Any): Boolean = synchronized(lock) {
        val added = activeTokens.add(token)
        if (added && activeTokens.size == 1) {
            _isActive.value = true
        }
        added
    }

    fun release(token: Any): Boolean = synchronized(lock) {
        val removed = activeTokens.remove(token)
        if (removed && activeTokens.isEmpty()) {
            _isActive.value = false
        }
        removed
    }

    fun clear() = synchronized(lock) {
        activeTokens.clear()
        _isActive.value = false
    }
}

val HighPriorityMotionLock: HighPriorityMotionLockController = HighPriorityMotionLockController()

@Composable
fun HighPriorityMotionScope(
    active: Boolean,
    lock: HighPriorityMotionLockController = HighPriorityMotionLock,
) {
    val token = remember { Any() }
    DisposableEffect(lock, token, active) {
        if (active) lock.acquire(token)
        onDispose { lock.release(token) }
    }
}

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
fun shouldRunVisualWork(pageActive: Boolean, resumed: Boolean, focused: Boolean): Boolean =
    pageActive && resumed && focused

@Composable
fun rememberVisualWorkActive(): Boolean {
    val lifecycle by LocalLifecycleOwner.current.lifecycle.currentStateAsState()
    return shouldRunVisualWork(
        pageActive = LocalVisualWorkAllowed.current,
        resumed = lifecycle.isAtLeast(Lifecycle.State.RESUMED),
        focused = LocalWindowInfo.current.isWindowFocused,
    )
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

/** 仅供导航已提交、可见的落位交接使用。手势收尾期间来源页仍为 STARTED。 */
@Composable
fun rememberNavigationLandingAllowed(): Boolean {
    val lifecycle by LocalLifecycleOwner.current.lifecycle.currentStateAsState()
    return lifecycle.isAtLeast(Lifecycle.State.STARTED) && LocalWindowInfo.current.isWindowFocused &&
        LocalComponentMotionEnabled.current && !LocalSystemReduceMotion.current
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
