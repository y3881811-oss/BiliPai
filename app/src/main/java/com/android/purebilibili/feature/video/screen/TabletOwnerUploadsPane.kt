package com.android.purebilibili.feature.video.screen

import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import com.android.purebilibili.core.ui.components.rememberContentImageDimFilter
import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import com.android.purebilibili.core.ui.components.AppLazyColumn as LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.layout.ContentScale
=======
import androidx.compose.runtime.key
import androidx.compose.ui.res.stringResource
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.key
import androidx.compose.ui.res.stringResource
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.key
import androidx.compose.ui.res.stringResource
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.key
import androidx.compose.ui.res.stringResource
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.key
import androidx.compose.ui.res.stringResource
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.key
import androidx.compose.ui.res.stringResource
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.purebilibili.core.ui.AdaptiveLoadingIndicator
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.util.FormatUtils
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.space.SpaceUiState
import com.android.purebilibili.feature.space.SpaceViewModel
=======
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.components.AppTextButton
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.components.AppTextButton
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.components.AppTextButton
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.components.AppTextButton
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.components.AppTextButton
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.ui.components.AppTextButton
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.R

@Composable
internal fun TabletOwnerUploadsPane(
    mid: Long,
    onVideoClick: (String, android.os.Bundle?) -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    spaceViewModel: SpaceViewModel = viewModel(key = "tablet_owner_uploads_$mid")
) {
    val lfmtContext = androidx.compose.ui.platform.LocalContext.current
    val state by spaceViewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(mid) {
        if (mid > 0L) spaceViewModel.loadSpaceInfo(mid)
    }

    when (val current = state) {
        SpaceUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            AdaptiveLoadingIndicator()
        }
        is SpaceUiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            AppText(current.message, color = AppContentColors.error())
        }
        is SpaceUiState.Success -> LazyColumn(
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
    uploads: TabletOwnerUploadsViewModel = viewModel(key = "tablet_owner_uploads_$mid")
) {
    val account by TokenManager.accountIdentity.collectAsStateWithLifecycle()
    val state by uploads.state.collectAsStateWithLifecycle()
    LaunchedEffect(mid, account) { uploads.load(mid, account) }
    key(mid, account) {
        val current = state.takeIf { it.account == account && it.mid == mid } ?: TabletOwnerUploadsState()
        val lfmtContext = androidx.compose.ui.platform.LocalContext.current
        LazyColumn(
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
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            items(current.videos, key = { it.bvid.ifBlank { it.aid.toString() } }) { video ->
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
            items(
                current.videos,
                key = { it.bvid.ifBlank { it.aid.toString() } },
                contentType = { "upload" },
            ) { video ->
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
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(AppShapes.container(ContainerLevel.Card))
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .clickable { onVideoClick(video.bvid, null) }
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    val coverAspectRatio = com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    val coverAspectRatio = com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    val coverAspectRatio = com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    val coverAspectRatio = com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    val coverAspectRatio = com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    val coverAspectRatio = com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    PageAwareAsyncImage(
                        colorFilter = rememberContentImageDimFilter(),
                        model = FormatUtils.fixImageUrl(video.pic),
                        contentDescription = video.title,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .width(112.dp)
                            .aspectRatio(16f / 9f)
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
                        contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(coverAspectRatio),
                        modifier = Modifier
                            .width(112.dp)
                            .aspectRatio(coverAspectRatio)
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
                            .clip(AppShapes.container(ContainerLevel.Chip))
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        AppText(
                            text = video.title,
                            maxLines = 2,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(4.dp))
                        AppText(
                            text = buildString {
                                append(lfmtContext.getString(R.string.w10v_views_stat_fmt, com.android.purebilibili.core.util.LocalizedFormatUtils.formatStat(lfmtContext, video.play.toLong())))
                                video.danmaku?.let { count ->
                                    append(lfmtContext.getString(R.string.w10v_danmaku_stat_dot_fmt, com.android.purebilibili.core.util.LocalizedFormatUtils.formatStat(lfmtContext, count.toLong())))
                                }
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = AppContentColors.secondaryText()
                        )
                    }
                }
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
            if (current.loading || current.failed || current.hasMore || current.videos.isEmpty()) {
                item(key = "uploads_footer", contentType = "status") {
                    Box(Modifier.fillMaxWidth().padding(12.dp), contentAlignment = Alignment.Center) {
                        when {
                            current.failed -> AppTextButton(onClick = uploads::loadMoreOrRetry) {
                                AppText(stringResource(R.string.w14_spc_video_load_retry))
                            }
                            current.loading -> AdaptiveLoadingIndicator()
                            current.hasMore -> {
                                LaunchedEffect(current.videos.size) { uploads.loadMoreOrRetry() }
                                AdaptiveLoadingIndicator()
                            }
                            else -> AppText(stringResource(R.string.w10v_no_uploads_yet))
                        }
                    }
                }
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
        }
    }
}
