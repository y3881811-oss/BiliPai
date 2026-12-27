package com.android.purebilibili.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState

internal class HomeFeedNavigationCallbacks(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val onVideoClick: (HomeVideoClickRequest) -> Unit,
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val onUpClick: (Long) -> Unit,
    val onLiveClick: (Long, String, String) -> Unit,
)

/** 宿主导航状态更新只替换调用目标，不为整批首页卡片创建新的回调身份。 */
@Composable
internal fun rememberHomeFeedNavigationCallbacks(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    onVideoClick: (HomeVideoClickRequest) -> Unit,
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onUpClick: (Long) -> Unit,
    onLiveClick: (Long, String, String) -> Unit,
): HomeFeedNavigationCallbacks {
    val video = rememberUpdatedState(onVideoClick)
    val up = rememberUpdatedState(onUpClick)
    val live = rememberUpdatedState(onLiveClick)
    return remember(video, up, live) {
        HomeFeedNavigationCallbacks(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onVideoClick = { request -> video.value(request) },
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            onUpClick = { mid -> up.value(mid) },
            onLiveClick = { roomId, title, uname -> live.value(roomId, title, uname) },
        )
    }
}
