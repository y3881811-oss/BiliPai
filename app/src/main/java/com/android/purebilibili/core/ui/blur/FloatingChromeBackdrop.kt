package com.android.purebilibili.core.ui.blur

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.staticCompositionLocalOf
import top.yukonga.miuix.kmp.blur.Backdrop

/**
 * Shared app-shell backdrop for chrome drawn outside the navigation capture subtree.
 * Page-local controls must use a separate sibling source: this recording includes them,
 * so sampling it from inside a page can create a RenderNode cycle.
 */
val LocalFloatingChromeBackdrop = staticCompositionLocalOf<Backdrop?> { null }

/** 页面内的悬浮内容可在底栏隐藏时请求保留共享背景采样。 */
class FloatingChromeBackdropDemand {
    private val consumers = mutableStateListOf<Any>()
    val isRequired: Boolean get() = consumers.isNotEmpty()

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
    // 联动播放条随底栏被详情完全遮挡，不能占用独立悬浮层的录制许可。
    private val dockedAudio = mutableStateListOf<Any>()
    internal val hasDockedAudio: Boolean get() = dockedAudio.isNotEmpty()

    internal fun retainDockedAudio(): () -> Unit {
        val token = Any()
        dockedAudio.add(token)
        return { dockedAudio.remove(token) }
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
    fun acquire(token: Any) { if (token !in consumers) consumers.add(token) }
    fun release(token: Any) { consumers.remove(token) }
}

val LocalFloatingChromeBackdropDemand = staticCompositionLocalOf<FloatingChromeBackdropDemand?> { null }
