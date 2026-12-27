package com.android.purebilibili.feature.home.components.cards

import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import com.android.purebilibili.core.util.HomeCoverReturnPrefetchEntry
import com.android.purebilibili.core.util.HomeCoverReturnPrefetchRegistry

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
import androidx.compose.runtime.State
import androidx.compose.ui.unit.IntSize
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.remember
import com.android.purebilibili.core.util.CardPositionManager
import com.android.purebilibili.feature.home.HomeCoverRequestSpec
import com.android.purebilibili.core.util.HomeCoverViewport
import com.android.purebilibili.core.util.HomeCoverReturnPrefetchEntry
import com.android.purebilibili.core.util.HomeCoverReturnPrefetchRegistry

internal val LocalHomeCoverViewport = staticCompositionLocalOf<HomeCoverViewport?> { null }

@Composable
internal fun RegisterVideoCardCover(
    allowed: State<Boolean>,
    bvid: String,
    url: String,
    cacheKey: String,
    spec: HomeCoverRequestSpec?,
    measuredSize: State<IntSize>,
) {
    if (!allowed.value) return
    RegisterVisibleHomeCover(
        allowed = true,
        bvid = bvid,
        url = url,
        cacheKey = cacheKey,
        widthPx = spec?.widthPx ?: measuredSize.value.width,
        heightPx = spec?.heightPx ?: measuredSize.value.height,
    )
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
/** Publish once per visible session and cover identity; leaving keeps the return snapshot. */
@Composable
internal fun RegisterVisibleHomeCover(
    allowed: Boolean,
    bvid: String,
    url: String,
    cacheKey: String,
    widthPx: Int,
    heightPx: Int,
) {
    if (!allowed || widthPx <= 0 || heightPx <= 0) return
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val publication = remember(bvid, url, cacheKey, widthPx, heightPx) {
        object {
            val entry = HomeCoverReturnPrefetchEntry(bvid.trim(), url, cacheKey, widthPx, heightPx)
            var published = false
        }
    }
    SideEffect {
        if (!publication.published) {
            HomeCoverReturnPrefetchRegistry.onCardVisible(publication.entry)
            publication.published = true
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
    val viewport = LocalHomeCoverViewport.current
    DisposableEffect(viewport, bvid, url, cacheKey, widthPx, heightPx) {
        val entry = HomeCoverReturnPrefetchEntry(bvid.trim(), url, cacheKey, widthPx, heightPx)
        HomeCoverReturnPrefetchRegistry.onCardVisible(entry)
        val owner = viewport?.register(entry)
        onDispose { if (viewport != null && owner != null) viewport.unregister(owner) }
    }
}


internal data class PinnedVideoCardCover(
    val url: String,
    val cacheKey: String,
    val spec: HomeCoverRequestSpec?,
)

/** 只让实际点击的卡片继承冻结图源。父详情恢复后不能使用子详情最后一次点击的快照。 */
@Composable
internal fun rememberPinnedVideoCardCover(
    isSharedReturnTarget: Boolean,
    sourceInstanceId: Long,
    url: String,
    cacheKey: String,
    spec: HomeCoverRequestSpec?,
): PinnedVideoCardCover? {
    if (!shouldPinVideoCardCoverForSharedReturn(isSharedReturnTarget)) return null
    val owner = CardPositionManager.lastClickedVideoPixelOwner
    val snapshot = if (owner?.sourceInstanceId == sourceInstanceId &&
        CardPositionManager.isActiveVideoCardPixelOwner(owner)
    ) CardPositionManager.lastClickedVideoSourceChromeSnapshot else null
    return remember(owner, sourceInstanceId, snapshot) {
        if (snapshot == null || snapshot.coverUrl.isBlank() || snapshot.coverCacheKey.isBlank()) {
            PinnedVideoCardCover(url, cacheKey, spec)
        } else {
            val size = if (snapshot.coverDecodeWidthPx > 0 && snapshot.coverDecodeHeightPx > 0) {
                HomeCoverRequestSpec(snapshot.coverDecodeWidthPx, snapshot.coverDecodeHeightPx)
            } else null
            PinnedVideoCardCover(snapshot.coverUrl, snapshot.coverCacheKey, size)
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
        }
    }
}
