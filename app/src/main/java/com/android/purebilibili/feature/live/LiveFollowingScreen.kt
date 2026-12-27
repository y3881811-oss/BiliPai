package com.android.purebilibili.feature.live

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.app.StatusBarScrollableContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import com.android.purebilibili.core.ui.AdaptivePullToRefreshBox
import androidx.compose.foundation.lazy.grid.GridCells
import com.android.purebilibili.core.ui.components.AppLazyVerticalGrid as LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Refresh
import com.android.purebilibili.core.ui.ImmersiveAppScaffold as AppScaffold
import com.android.purebilibili.core.ui.AppTopBar
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.LocalBottomBarContentPadding
import com.android.purebilibili.core.ui.skeleton.ContentVideoGridSkeletonFixedColumns
import com.android.purebilibili.core.ui.rememberAppTopChromePolicy
import com.android.purebilibili.core.ui.components.AppButton
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppText
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.android.purebilibili.core.util.LocalWindowSizeClass
import com.android.purebilibili.core.util.responsiveContentWidth
import com.android.purebilibili.data.model.response.LiveRoom
import com.android.purebilibili.data.repository.LiveRepository
import kotlinx.coroutines.launch
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.util.localizedString

@Composable
fun LiveFollowingScreen(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    onLogin: () -> Unit,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onLogin: () -> Unit,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onLogin: () -> Unit,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onLogin: () -> Unit,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onLogin: () -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onLogin: () -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onBack: () -> Unit,
    onLiveClick: (Long, String, String) -> Unit
) {
    var coverToSave by remember { mutableStateOf<LiveRoomCardUiModel?>(null) }
    val topChromePolicy = rememberAppTopChromePolicy()
    val visualSpec = remember(topChromePolicy.tabPresentation) {
        resolveLiveVisualSpec(topChromePolicy.tabPresentation)
    }
    val metrics = visualSpec.homeMetrics
    val windowSizeClass = LocalWindowSizeClass.current
    val contentWidth = windowSizeClass.widthDp
    val gridColumns = remember(contentWidth, windowSizeClass.isTablet) {
        resolveLiveBiliPaiGridColumns(
            widthDp = contentWidth.value.toInt(),
            isTabletLayout = windowSizeClass.isTablet,
        )
    }
    val colorScheme = MaterialTheme.colorScheme
    var isLoading by remember { mutableStateOf(true) }
    var isLoadingMore by remember { mutableStateOf(false) }
    var isRefreshing by remember { mutableStateOf(false) }
    val gridState = rememberLazyGridState()
    StatusBarScrollableContent(gridState)
    var totalCount by remember { mutableStateOf<Int?>(null) }
    var hasMore by remember { mutableStateOf(false) }
    var nextPage by remember { mutableIntStateOf(1) }
    var error by remember { mutableStateOf<String?>(null) }
    var loadMoreError by remember { mutableStateOf<String?>(null) }
    var items by remember { mutableStateOf<List<LiveRoom>>(emptyList()) }
    val coroutineScope = rememberCoroutineScope()
    val requests = remember { LiveBrowseRequestPolicy() }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    var pagesWithoutProgress by remember { mutableIntStateOf(0) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var pagesWithoutProgress by remember { mutableIntStateOf(0) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var pagesWithoutProgress by remember { mutableIntStateOf(0) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var pagesWithoutProgress by remember { mutableIntStateOf(0) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var pagesWithoutProgress by remember { mutableIntStateOf(0) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var pagesWithoutProgress by remember { mutableIntStateOf(0) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    fun mergeRooms(current: List<LiveRoom>, next: List<LiveRoom>, refresh: Boolean): List<LiveRoom> {
        return if (refresh) {
            next.distinctBy { it.roomid }
        } else {
            (current + next).distinctBy { it.roomid }
        }
    }

    fun loadPage(refresh: Boolean) {
        val request = if (refresh) requests.refresh() else requests.loadMore(hasMore)
        if (request == null) return
        error = null
        loadMoreError = null
        isLoadingMore = !refresh
        isRefreshing = refresh && !isLoading
        coroutineScope.launch {
            LiveRepository.getFollowedLivePage(page = request.page)
                .onSuccess { page ->
                    if (!requests.succeed(request, page.nextPage)) return@onSuccess
                    val merged = mergeRooms(items, page.items, refresh)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    val advanced = refresh || page.items.isEmpty() || merged.size > items.size
                    items = merged
                    totalCount = page.totalCount
                    // 分页包含未开播主播；已收齐直播房间后不再遍历后面的未开播页。
                    val reachedLiveTotal = page.totalCount?.let { it > 0 && merged.size >= it } == true
                    hasMore = page.hasMore && advanced && !reachedLiveTotal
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
                    val previousSize = if (refresh) 0 else items.size
                    pagesWithoutProgress = when {
                        merged.size > previousSize -> 0
                        refresh -> 1
                        else -> pagesWithoutProgress + 1
                    }
                    items = merged
                    totalCount = page.totalCount
                    // 分页包含未开播主播；已收齐直播房间后不再遍历后面的未开播页。
                    val reachedLiveTotal = page.totalCount?.let { merged.size >= it } == true
                    hasMore = page.hasMore && pagesWithoutProgress < 2 && !reachedLiveTotal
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
                    nextPage = page.nextPage
                    isLoading = false
                    isRefreshing = false
                    isLoadingMore = false
                }
                .onFailure {
                    if (!requests.fail(request)) return@onFailure
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    if (refresh) error = it.message ?: localizedString(R.string.w12_live_following_load_failed, "加载关注直播失败")
                    else loadMoreError = it.message ?: localizedString(R.string.w12_load_more_failed, "加载更多失败")
=======
                    if (refresh) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_following_load_failed, "加载关注直播失败"))
                    else loadMoreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    if (refresh) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_following_load_failed, "加载关注直播失败"))
                    else loadMoreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    if (refresh) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_following_load_failed, "加载关注直播失败"))
                    else loadMoreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    if (refresh) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_following_load_failed, "加载关注直播失败"))
                    else loadMoreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    if (refresh) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_following_load_failed, "加载关注直播失败"))
                    else loadMoreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    if (refresh) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_following_load_failed, "加载关注直播失败"))
                    else loadMoreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    isLoading = false
                    isRefreshing = false
                    isLoadingMore = false
                }
        }
    }

    val accountIdentity by com.android.purebilibili.core.store.TokenManager.accountIdentity.collectAsStateWithLifecycle()
    LaunchedEffect(accountIdentity) {
        requests.invalidate()
        items = emptyList()
        totalCount = null
        hasMore = false
        nextPage = 1
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        isLoading = true
        loadPage(refresh = true)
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
        error = null
        loadMoreError = null
        isLoadingMore = false
        isRefreshing = false
        isLoading = accountIdentity.mid != null
        if (isLoading) loadPage(refresh = true)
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

    LiveGridPagination(
        grid = gridState,
        enabled = hasMore && !isLoading && !isRefreshing && !isLoadingMore &&
            error == null && loadMoreError == null,
        nextPage = nextPage,
        onLoadMore = { loadPage(refresh = false) },
    )

    AppScaffold(
        blurContentReady = !isLoading,
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AppTopBar(
                title = totalCount?.let { stringResource(R.string.w12_live_following_count_fmt, it) } ?: stringResource(R.string.w12_live_following_title),
                navigationIcon = {
                    AppIconButton(onClick = onBack) {
                        AppIcon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = stringResource(R.string.w12_back),
                        )
                    }
                },

            )
        },
        containerColor = colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
    ) { innerPadding ->
        AdaptivePullToRefreshBox(
            isRefreshing = isRefreshing,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onRefresh = { loadPage(refresh = true) },
=======
            onRefresh = { if (accountIdentity.mid != null) loadPage(refresh = true) },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            onRefresh = { if (accountIdentity.mid != null) loadPage(refresh = true) },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            onRefresh = { if (accountIdentity.mid != null) loadPage(refresh = true) },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            onRefresh = { if (accountIdentity.mid != null) loadPage(refresh = true) },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            onRefresh = { if (accountIdentity.mid != null) loadPage(refresh = true) },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            onRefresh = { if (accountIdentity.mid != null) loadPage(refresh = true) },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            indicatorTopInset = innerPadding.calculateTopPadding(),
            modifier = Modifier.fillMaxSize(),
        ) {
        when {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            accountIdentity.mid == null -> Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                AppButton(onClick = onLogin) { AppText(stringResource(R.string.w12_go_login)) }
            }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            accountIdentity.mid == null -> Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                AppButton(onClick = onLogin) { AppText(stringResource(R.string.w12_go_login)) }
            }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            accountIdentity.mid == null -> Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                AppButton(onClick = onLogin) { AppText(stringResource(R.string.w12_go_login)) }
            }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            accountIdentity.mid == null -> Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                AppButton(onClick = onLogin) { AppText(stringResource(R.string.w12_go_login)) }
            }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            accountIdentity.mid == null -> Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                AppButton(onClick = onLogin) { AppText(stringResource(R.string.w12_go_login)) }
            }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            accountIdentity.mid == null -> Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                AppButton(onClick = onLogin) { AppText(stringResource(R.string.w12_go_login)) }
            }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            isLoading -> ContentVideoGridSkeletonFixedColumns(
                columns = gridColumns,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
            error != null -> Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    AppText(error.orEmpty(), color = colorScheme.onSurfaceVariant)
                    AppButton(onClick = { loadPage(refresh = true) }) { AppText(stringResource(R.string.w12_reload)) }
                }
            }
            items.isEmpty() && !hasMore -> Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    AppText(stringResource(R.string.w12_live_following_empty), color = colorScheme.onSurfaceVariant)
                    AppButton(onClick = { loadPage(refresh = true) }) { AppText(stringResource(R.string.w12_reload)) }
                }
            }
            else -> {
                LazyVerticalGrid(
                    columns = LiveRoomGridCells(),
                    state = gridState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = metrics.safeSpaceDp.dp,
                        end = metrics.safeSpaceDp.dp,
                        top = innerPadding.calculateTopPadding() + AppSpacingTokens.Small,
                        bottom = maxOf(innerPadding.calculateBottomPadding(), LocalBottomBarContentPadding.current, 100.dp),
                    ),
                    horizontalArrangement = Arrangement.spacedBy(metrics.cardSpaceDp.dp),
                    verticalArrangement = Arrangement.spacedBy(metrics.cardSpaceDp.dp),
                ) {
                    items(items, key = { it.roomid }, contentType = { "live_room" }) { item ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        val card = LiveRoomCardUiModel(
                            roomId = item.roomid,
                            title = item.title,
                            coverUrl = item.displayCover(),
                            hostName = item.uname,
                            viewerCount = item.viewerCount(),
                            viewerText = item.watchedShow?.textLarge.orEmpty(),
                            areaName = item.areaName,
                        )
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
                        val card = remember(item) {
                            LiveRoomCardUiModel(
                                roomId = item.roomid,
                                title = item.title,
                                coverUrl = item.displayCover(),
                                hostName = item.uname,
                                viewerCount = item.viewerCount(),
                                viewerText = item.watchedShow?.textLarge.orEmpty(),
                                areaName = item.areaName,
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
                        LiveRoomCard(
                            model = card,
                            enableSharedCoverTransition = true,
                            onClick = { onLiveClick(item.roomid, item.title, item.uname) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onLongPress = { coverToSave = card },
=======
                            onLongPress = { _ -> coverToSave = card },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onLongPress = { _ -> coverToSave = card },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onLongPress = { _ -> coverToSave = card },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onLongPress = { _ -> coverToSave = card },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onLongPress = { _ -> coverToSave = card },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onLongPress = { _ -> coverToSave = card },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        )
                    }
                    item(key = LIVE_GRID_LOAD_MORE_KEY, contentType = "live_grid_footer", span = { GridItemSpan(maxLineSpan) }) {
                        LiveHomeLoadMoreFooter(
                            isLoadingMore = isLoadingMore,
                            contentCount = items.size,
                            hasMore = hasMore,
                            error = loadMoreError,
                            autoLoad = false,
                            onLoadMore = { loadPage(refresh = false) },
                        )
                    }
                }
            }
        }
        }
    }
    coverToSave?.let { card -> LiveCoverSaveDialog(card) { coverToSave = null } }
}
