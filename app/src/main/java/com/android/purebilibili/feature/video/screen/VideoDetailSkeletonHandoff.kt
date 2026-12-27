package com.android.purebilibili.feature.video.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.android.purebilibili.core.ui.AppSurfaceTokens
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

/** 分栏独立交接，保留静态骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
=======
import com.android.purebilibili.feature.video.ui.components.VideoDetailSkeletonLayer

/** 分栏独立交接，保留骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import com.android.purebilibili.feature.video.ui.components.VideoDetailSkeletonLayer

/** 分栏独立交接，保留骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.video.ui.components.VideoDetailSkeletonLayer

/** 分栏独立交接，保留骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.video.ui.components.VideoDetailSkeletonLayer

/** 分栏独立交接，保留骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.video.ui.components.VideoDetailSkeletonLayer

/** 分栏独立交接，保留骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.video.ui.components.VideoDetailSkeletonLayer

/** 分栏独立交接，保留骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.ui.components.VideoDetailSkeletonLayer

/** 分栏独立交接，保留骨架直到正文完全覆盖；材质与分栏尺寸由调用方决定。 */
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
internal fun VideoDetailSkeletonHandoff(
    identity: String,
    ready: Boolean,
    loading: Boolean,
    entryContentReady: Boolean = true,
    modifier: Modifier = Modifier,
    skeleton: @Composable () -> Unit,
    content: @Composable () -> Unit,
) = key(identity) {
    val mountContent = ready && entryContentReady
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 挂载许可不重启动画；已有详情继续沿用原先的揭示时机，不追加一次入场淡入。
    val reveal = rememberVideoDetailLateContentReveal(animateOnMount = false, contentVisible = ready)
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
    // 首次组合已有详情时沿用导航入场。迟到的详情等分栏可以绘制后才开始淡入。
    val seeded = remember { ready }
    val reveal = rememberVideoDetailLateContentReveal(
        animateOnMount = false,
        contentVisible = mountContent || (seeded && ready),
    )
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
    val retainSkeleton by remember(ready, loading, entryContentReady) {
        // 详情先到、挂载许可未到时继续保留骨架，避免分栏短暂露出空白。
        derivedStateOf { loading || (ready && (!entryContentReady || reveal.value < 1f)) }
    }
    Box(modifier) {
        if (retainSkeleton) {
            // 正文带有自己的分栏底色，淡入时自然盖住骨架。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            Box(Modifier.fillMaxSize()) { skeleton() }
=======
            VideoDetailSkeletonLayer(loading = loading && !ready, content = skeleton)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            VideoDetailSkeletonLayer(loading = loading && !ready, content = skeleton)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            VideoDetailSkeletonLayer(loading = loading && !ready, content = skeleton)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            VideoDetailSkeletonLayer(loading = loading && !ready, content = skeleton)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            VideoDetailSkeletonLayer(loading = loading && !ready, content = skeleton)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            VideoDetailSkeletonLayer(loading = loading && !ready, content = skeleton)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            VideoDetailSkeletonLayer(loading = loading && !ready, content = skeleton)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
        if (mountContent) {
            Box(
                Modifier.fillMaxSize()
                    .graphicsLayer { alpha = reveal.value }
                    .background(AppSurfaceTokens.surface()),
            ) { content() }
        }
    }
}
