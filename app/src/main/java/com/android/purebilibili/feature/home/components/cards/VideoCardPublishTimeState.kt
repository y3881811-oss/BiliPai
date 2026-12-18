package com.android.purebilibili.feature.home.components.cards

import androidx.compose.runtime.Composable
<<<<<<< HEAD
=======
import androidx.compose.runtime.State
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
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
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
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
    isVisibleInWindow: Boolean,
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
): String {
    if (!enabled) return ""
    val lfmtCtx = androidx.compose.ui.platform.LocalContext.current
    if (video.pubdate > 0L) return resolveCompactPublishTimeRowText(video.pubdate) { ts, now -> com.android.purebilibili.core.util.LocalizedFormatUtils.formatPublishTime(lfmtCtx, ts, now) }
<<<<<<< HEAD
    return rememberMissingVideoCardPublishTimeText(video, isVisibleInWindow)
=======
    return rememberMissingVideoCardPublishTimeText(video, imageWorkAllowed)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
}

@Composable
private fun rememberMissingVideoCardPublishTimeText(
    video: VideoItem,
<<<<<<< HEAD
    isVisibleInWindow: Boolean,
=======
    imageWorkAllowed: State<Boolean>,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
): String {
    val accountIdentity by TokenManager.accountIdentity.collectAsStateWithLifecycle()
    var fetchedPubdate by remember(video.bvid, video.aid, accountIdentity) { mutableLongStateOf(0L) }
    var attempted by remember(video.bvid, video.aid, accountIdentity) { mutableStateOf(false) }
    val cachedPubdate = SharedContentRepository.cachedDetailInfo(video.bvid, video.aid)?.pubdate ?: 0L
    val pubdate = cachedPubdate.takeIf { it > 0L } ?: fetchedPubdate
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
    val visualWorkActive = rememberVisualWorkActive()
    val homeCardAuxiliaryWorkAllowed = LocalHomeCardAuxiliaryWorkAllowed.current
    val latestBaseAllowed = rememberUpdatedState(
        video.canFetchVideoCardPublishTime() && visualWorkActive
    )

    LaunchedEffect(video.bvid, video.aid, accountIdentity, pubdate, imageWorkAllowed, homeCardAuxiliaryWorkAllowed) {
        if (pubdate > 0L || attempted) return@LaunchedEffect
        snapshotFlow { latestBaseAllowed.value && imageWorkAllowed.value && homeCardAuxiliaryWorkAllowed.value }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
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
