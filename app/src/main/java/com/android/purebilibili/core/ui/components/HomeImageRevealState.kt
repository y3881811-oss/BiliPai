package com.android.purebilibili.core.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import coil3.decode.DataSource
import com.android.purebilibili.core.ui.motion.continuityTween

/** 每个图片身份仅对首次网络结果淡入；隐藏、失焦或关闭动效后直接完成，不在恢复时重播。 */
internal class HomeImageRevealState {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private val progress = Animatable(0f)
=======
    private val progress by lazy(LazyThreadSafetyMode.NONE) { Animatable(0f) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val progress by lazy(LazyThreadSafetyMode.NONE) { Animatable(0f) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val progress by lazy(LazyThreadSafetyMode.NONE) { Animatable(0f) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val progress by lazy(LazyThreadSafetyMode.NONE) { Animatable(0f) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val progress by lazy(LazyThreadSafetyMode.NONE) { Animatable(0f) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val progress by lazy(LazyThreadSafetyMode.NONE) { Animatable(0f) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private var receivedResult = false
    var pending by mutableStateOf(false)
        private set
    val alpha: Float get() = if (pending) progress.value else 1f

    fun onSuccess(dataSource: DataSource, motionAllowed: Boolean) {
        if (receivedResult) return
        receivedResult = true
        pending = dataSource == DataSource.NETWORK && motionAllowed
    }

    suspend fun finish(motionAllowed: Boolean) {
        if (!pending) return
        if (motionAllowed) progress.animateTo(1f, continuityTween(120))
        pending = false
    }
}
