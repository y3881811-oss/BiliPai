package com.android.purebilibili.feature.home.components.cards

import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.State
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.State
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.State
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.State
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.State
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.State
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.TokenManager
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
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
import com.android.purebilibili.core.ui.rememberVisualWorkActive
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.data.repository.SharedContentRepository
import com.android.purebilibili.feature.video.ui.section.resolveCompactPublishTimeRowText
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit

private val publishTimeRequests = Semaphore(2)

internal fun VideoItem.canFetchVideoCardPublishTime(): Boolean =
    contentType.isBlank() || contentType == "av"

/** 缺失时间只为当前可见视频按需补取，复用账号隔离的详情缓存。 */
@Composable
internal fun rememberVideoCardPublishTimeText(
    video: VideoItem,
    enabled: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isVisibleInWindow: Boolean,
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): String {
    if (!enabled) return ""
    val lfmtCtx = androidx.compose.ui.platform.LocalContext.current
    if (video.pubdate > 0L) return resolveCompactPublishTimeRowText(video.pubdate) { ts, now -> com.android.purebilibili.core.util.LocalizedFormatUtils.formatPublishTime(lfmtCtx, ts, now) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    return rememberMissingVideoCardPublishTimeText(video, isVisibleInWindow)
=======
    return rememberMissingVideoCardPublishTimeText(video, imageWorkAllowed)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    return rememberMissingVideoCardPublishTimeText(video, imageWorkAllowed)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    return rememberMissingVideoCardPublishTimeText(video, imageWorkAllowed)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    return rememberMissingVideoCardPublishTimeText(video, imageWorkAllowed)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    return rememberMissingVideoCardPublishTimeText(video, imageWorkAllowed)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    return rememberMissingVideoCardPublishTimeText(video, imageWorkAllowed)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

@Composable
private fun rememberMissingVideoCardPublishTimeText(
    video: VideoItem,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isVisibleInWindow: Boolean,
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): String {
    val accountIdentity by TokenManager.accountIdentity.collectAsStateWithLifecycle()
    var fetchedPubdate by remember(video.bvid, video.aid, accountIdentity) { mutableLongStateOf(0L) }
    var attempted by remember(video.bvid, video.aid, accountIdentity) { mutableStateOf(false) }
    val cachedPubdate = SharedContentRepository.cachedDetailInfo(video.bvid, video.aid)?.pubdate ?: 0L
    val pubdate = cachedPubdate.takeIf { it > 0L } ?: fetchedPubdate
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val pageAllowsWork = LocalPageImageLoadingAllowed.current
    val visualWorkActive = rememberVisualWorkActive()
    val homeCardAuxiliaryWorkAllowed = LocalHomeCardAuxiliaryWorkAllowed.current
    val latestBaseAllowed = rememberUpdatedState(
        video.canFetchVideoCardPublishTime() && isVisibleInWindow && pageAllowsWork && visualWorkActive
    )

    LaunchedEffect(video.bvid, video.aid, accountIdentity, pubdate, homeCardAuxiliaryWorkAllowed) {
        if (pubdate > 0L || attempted) return@LaunchedEffect
        snapshotFlow { latestBaseAllowed.value && homeCardAuxiliaryWorkAllowed.value }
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
    val visualWorkActive = rememberVisualWorkActive()
    val homeCardAuxiliaryWorkAllowed = LocalHomeCardAuxiliaryWorkAllowed.current
    val latestBaseAllowed = rememberUpdatedState(
        video.canFetchVideoCardPublishTime() && visualWorkActive
    )

    LaunchedEffect(video.bvid, video.aid, accountIdentity, pubdate, imageWorkAllowed, homeCardAuxiliaryWorkAllowed) {
        if (pubdate > 0L || attempted) return@LaunchedEffect
        snapshotFlow { latestBaseAllowed.value && imageWorkAllowed.value && homeCardAuxiliaryWorkAllowed.value }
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
            .distinctUntilChanged()
            .collectLatest { allowed ->
                if (!allowed || pubdate > 0L || attempted) return@collectLatest
                // 快速滑过的卡片不发起额外请求；离开视口后取消排队与等待。
                delay(150)
                val result = publishTimeRequests.withPermit {
                    SharedContentRepository.detail(video.bvid, video.aid)
                }
                fetchedPubdate = result.getOrNull()?.pubdate?.takeIf { it > 0L } ?: 0L
                attempted = true
            }
    }
    val lfmtCtx = androidx.compose.ui.platform.LocalContext.current
    return resolveCompactPublishTimeRowText(pubdate) { ts, now -> com.android.purebilibili.core.util.LocalizedFormatUtils.formatPublishTime(lfmtCtx, ts, now) }
}
