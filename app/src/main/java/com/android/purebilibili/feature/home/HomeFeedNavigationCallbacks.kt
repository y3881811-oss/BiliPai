package com.android.purebilibili.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState

internal class HomeFeedNavigationCallbacks(
<<<<<<< HEAD
    val onVideoClick: (HomeVideoClickRequest) -> Unit,
=======
    val onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    val onUpClick: (Long) -> Unit,
    val onLiveClick: (Long, String, String) -> Unit,
)

/** 宿主导航状态更新只替换调用目标，不为整批首页卡片创建新的回调身份。 */
@Composable
internal fun rememberHomeFeedNavigationCallbacks(
<<<<<<< HEAD
    onVideoClick: (HomeVideoClickRequest) -> Unit,
=======
    onVideoClick: (HomeVideoClickRequest, onNavigationCommitted: (() -> Unit)?) -> Unit,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    onUpClick: (Long) -> Unit,
    onLiveClick: (Long, String, String) -> Unit,
): HomeFeedNavigationCallbacks {
    val video = rememberUpdatedState(onVideoClick)
    val up = rememberUpdatedState(onUpClick)
    val live = rememberUpdatedState(onLiveClick)
    return remember(video, up, live) {
        HomeFeedNavigationCallbacks(
<<<<<<< HEAD
            onVideoClick = { request -> video.value(request) },
=======
            onVideoClick = { request, onNavigationCommitted -> video.value(request, onNavigationCommitted) },
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
            onUpClick = { mid -> up.value(mid) },
            onLiveClick = { roomId, title, uname -> live.value(roomId, title, uname) },
        )
    }
}
