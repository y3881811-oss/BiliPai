package com.android.purebilibili.feature.live

import com.android.purebilibili.app.StatusBarScrollToTopHandler

import com.android.purebilibili.core.util.animateScrollToTop

import com.android.purebilibili.navigation.tabSelectedPage
import com.android.purebilibili.navigation.tabIndicatorPosition
import com.android.purebilibili.core.ui.AppContentColors
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.animation.LocalLiquidIndicatorDynamicLengthEnabled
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

import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.lifecycle.viewModelScope
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.lifecycle.viewModelScope
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.lifecycle.viewModelScope
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.lifecycle.viewModelScope
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.lifecycle.viewModelScope
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.lifecycle.viewModelScope
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.purebilibili.core.ui.*
import com.android.purebilibili.core.ui.common.verticalPriorityHorizontalPagerSwipe
import com.android.purebilibili.core.ui.components.*
import com.android.purebilibili.core.ui.components.appDismissImeOnScroll
import com.android.purebilibili.core.ui.components.AppLazyVerticalGrid as LazyVerticalGrid
import com.android.purebilibili.core.ui.ImmersiveAppScaffold as AppScaffold
import com.android.purebilibili.core.ui.skeleton.ContentMediaListSkeleton
import com.android.purebilibili.core.ui.skeleton.ContentVideoGridSkeletonFixedColumns
import com.android.purebilibili.core.util.LocalWindowSizeClass
import com.android.purebilibili.data.model.response.LiveAppSearchRoom
import com.android.purebilibili.data.model.response.LiveAppSearchUser
import com.android.purebilibili.data.model.response.cleanSearchText
import com.android.purebilibili.data.model.response.normalizeSearchImageUrl
import com.android.purebilibili.data.repository.LiveRepository
import com.android.purebilibili.data.repository.LiveSearchType
import com.android.purebilibili.navigation.animatePagerSelection
import kotlinx.coroutines.launch
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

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
internal class LiveSearchViewModel : androidx.lifecycle.ViewModel() {
    val rooms = LiveSearchResults<LiveAppSearchRoom>()
    val users = LiveSearchResults<LiveAppSearchUser>()
    var submittedKeyword = ""
}

private val LiveAppSearchUser.searchKey: Long get() = uid.takeIf { it > 0 } ?: -roomid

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
@Composable
fun LiveSearchScreen(
    onBack: () -> Unit,
    onLiveClick: (Long, String, String) -> Unit,
    onUserClick: (Long) -> Unit,
) {
    val scope = rememberCoroutineScope()
    val keyboard = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }
    val pager = rememberPagerState(pageCount = { 2 })
    val liveGrid = rememberLazyGridState()
    val userList = rememberLazyGridState()
    val chrome = rememberAppTopChromePolicy()
    val glass = LocalAppThemeConfig.current.liquidGlassEnabled
    val spec = resolveLiveVisualSpec(chrome.tabPresentation)
    val window = LocalWindowSizeClass.current
    val columns = resolveLiveBiliPaiGridColumns(window.widthDp.value.toInt(), window.isTablet)
    var coverToSave by remember { mutableStateOf<LiveRoomCardUiModel?>(null) }
    var query by rememberSaveable { mutableStateOf("") }
    var keyword by rememberSaveable { mutableStateOf("") }
    val submitted = keyword.isNotEmpty()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val roomResults = remember { LiveSearchResults<LiveAppSearchRoom>() }
    val userResults = remember { LiveSearchResults<LiveAppSearchUser>() }

    fun loadRooms(reset: Boolean) = roomResults.load(scope, keyword, reset, LiveAppSearchRoom::roomid) { term, page ->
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
    val model = androidx.lifecycle.viewmodel.compose.viewModel<LiveSearchViewModel>()
    val roomResults = model.rooms
    val userResults = model.users

    fun loadRooms(reset: Boolean) = roomResults.load(model.viewModelScope, keyword, reset, LiveAppSearchRoom::roomid) { term, page ->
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
        LiveRepository.searchLive(term, page, LiveSearchType.ROOM).map {
            it.room?.list.orEmpty() to it.room?.total
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun loadUsers(reset: Boolean) = userResults.load(scope, keyword, reset, LiveAppSearchUser::roomid) { term, page ->
        LiveRepository.searchLive(term, page, LiveSearchType.USER).map {
            it.user?.list.orEmpty() to it.user?.total
=======
    fun loadUsers(reset: Boolean) = userResults.load(model.viewModelScope, keyword, reset, LiveAppSearchUser::searchKey) { term, page ->
        LiveRepository.searchLive(term, page, LiveSearchType.USER).map {
            it.user?.list.orEmpty().filter { user -> user.uid > 0 || user.roomid > 0 } to it.user?.total
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun loadUsers(reset: Boolean) = userResults.load(model.viewModelScope, keyword, reset, LiveAppSearchUser::searchKey) { term, page ->
        LiveRepository.searchLive(term, page, LiveSearchType.USER).map {
            it.user?.list.orEmpty().filter { user -> user.uid > 0 || user.roomid > 0 } to it.user?.total
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun loadUsers(reset: Boolean) = userResults.load(model.viewModelScope, keyword, reset, LiveAppSearchUser::searchKey) { term, page ->
        LiveRepository.searchLive(term, page, LiveSearchType.USER).map {
            it.user?.list.orEmpty().filter { user -> user.uid > 0 || user.roomid > 0 } to it.user?.total
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun loadUsers(reset: Boolean) = userResults.load(model.viewModelScope, keyword, reset, LiveAppSearchUser::searchKey) { term, page ->
        LiveRepository.searchLive(term, page, LiveSearchType.USER).map {
            it.user?.list.orEmpty().filter { user -> user.uid > 0 || user.roomid > 0 } to it.user?.total
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun loadUsers(reset: Boolean) = userResults.load(model.viewModelScope, keyword, reset, LiveAppSearchUser::searchKey) { term, page ->
        LiveRepository.searchLive(term, page, LiveSearchType.USER).map {
            it.user?.list.orEmpty().filter { user -> user.uid > 0 || user.roomid > 0 } to it.user?.total
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun loadUsers(reset: Boolean) = userResults.load(model.viewModelScope, keyword, reset, LiveAppSearchUser::searchKey) { term, page ->
        LiveRepository.searchLive(term, page, LiveSearchType.USER).map {
            it.user?.list.orEmpty().filter { user -> user.uid > 0 || user.roomid > 0 } to it.user?.total
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }

    fun clear() {
        query = ""
        keyword = ""
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        model.submittedKeyword = ""
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        model.submittedKeyword = ""
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        model.submittedKeyword = ""
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        model.submittedKeyword = ""
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        model.submittedKeyword = ""
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        model.submittedKeyword = ""
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        roomResults.clear()
        userResults.clear()
    }

    fun submit() {
        val value = query.trim()
        if (value.isEmpty()) return
        keyboard?.hide()
        focusManager.clearFocus(force = true)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        value.takeIf { it.all(Char::isDigit) }?.toLongOrNull()?.takeIf { it > 0 }?.let {
            onLiveClick(it, "", "")
            return
        }
=======
        model.submittedKeyword = value
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        model.submittedKeyword = value
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        model.submittedKeyword = value
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        model.submittedKeyword = value
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        model.submittedKeyword = value
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        model.submittedKeyword = value
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        roomResults.clear()
        userResults.clear()
        keyword = value
        loadRooms(true)
        loadUsers(true)
        scope.launch { liveGrid.scrollToItem(0) }
        scope.launch { userList.scrollToItem(0) }
    }
    LaunchedEffect(Unit) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (submitted) {
            loadRooms(true)
            loadUsers(true)
        } else {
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
        if (submitted && model.submittedKeyword != keyword) {
            model.submittedKeyword = keyword
            loadRooms(true)
            loadUsers(true)
        } else if (!submitted) {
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
            focusRequester.requestFocus()
        }
    }
    val tabs = listOf(
        liveSearchTab(0, stringResource(R.string.w12_live_tab_streaming), roomResults.total),
        liveSearchTab(1, stringResource(R.string.w12_live_tab_hosts), userResults.total),
    )
    suspend fun scrollResultsToTop(page: Int) {
        val grid = if (page == 0) liveGrid else userList
        if (grid.canScrollBackward) grid.animateScrollToTop()
    }
    StatusBarScrollToTopHandler(enabled = submitted) {
        if (!pager.isScrollInProgress) {
            val page = pager.settledPage
            scope.launch { scrollResultsToTop(page) }
        }
    }
    AppScaffold(
        blurContentReady = !roomResults.loading || !userResults.loading,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Column(Modifier.statusBarsPadding()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = spec.homeMetrics.safeSpaceDp.dp, vertical = AppSpacingTokens.ExtraSmall),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AppIconButton(onClick = onBack) { AppIcon(Icons.AutoMirrored.Outlined.ArrowBack, stringResource(R.string.w12_back)) }
                    com.android.purebilibili.core.ui.ProvideAppHapticScene(com.android.purebilibili.core.ui.AppHapticScene.TEXT) {
                        BasicTextField(
                            value = query,
                            onValueChange = { if (it.isEmpty()) clear() else query = it },
                            modifier = Modifier.weight(1f).focusRequester(focusRequester),
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyLarge.copy(color = AppContentColors.primaryText()),
                            cursorBrush = SolidColor(AppContentColors.accent()),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = { submit() }),
                            decorationBox = { input ->
                                Box(Modifier.fillMaxWidth().heightIn(min = 48.dp), contentAlignment = Alignment.CenterStart) {
                                    if (query.isEmpty()) AppText(stringResource(R.string.w12_live_search_hint), color = AppContentColors.secondaryText())
                                    input()
                                }
                            },
                        )
                    }
                    AppIconButton(onClick = {
                        if (query.isEmpty()) onBack() else {
                            clear()
                            focusRequester.requestFocus()
                            keyboard?.show()
                        }
                    }) {
                        AppIcon(Icons.Outlined.Close, stringResource(R.string.w12_clear))
                    }
                    AppIconButton(onClick = { submit() }, enabled = query.isNotBlank()) {
                        AppIcon(Icons.Outlined.Search, stringResource(R.string.w12_search))
                    }
                }
                if (submitted) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    CompositionLocalProvider(LocalLiquidIndicatorDynamicLengthEnabled provides false) {
                        AppThemeAdaptiveTabRow(
                            // 固定槽位保证加载前、实际为零和长计数下的指示器几何一致。
                            scrollable = glass,
                            forceEqualWidth = !glass,
                            liquidGlassAdaptIndicatorToLabel = false,
                            role = AppTabRowRole.SECONDARY,
                            options = tabs,
                            selectedValue = pager.tabSelectedPage,
                            onSelectionChange = { target ->
                                scope.launch {
                                    if (pager.settledPage == target && !pager.isScrollInProgress) {
                                        scrollResultsToTop(target)
                                    } else animatePagerSelection(pager, target)
                                }
                            },
                            indicatorPositionProvider = { pager.tabIndicatorPosition },
                            isScrollInProgressProvider = { pager.isScrollInProgress },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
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
                    keyword.takeIf { it.all(Char::isDigit) }?.toLongOrNull()?.takeIf { it > 0L }?.let { id ->
                        AppTextButton(onClick = { onLiveClick(id, "", "") }) {
                            AppText(stringResource(R.string.live_open_room_number, id))
                        }
                    }
                    AppThemeAdaptiveTabRow(
                        // 固定槽位保证加载前、实际为零和长计数下的指示器几何一致。
                        scrollable = glass,
                        forceEqualWidth = !glass,
                        liquidGlassAdaptIndicatorToLabel = false,
                        role = AppTabRowRole.SECONDARY,
                        options = tabs,
                        selectedValue = pager.tabSelectedPage,
                        onSelectionChange = { target ->
                            scope.launch {
                                if (pager.settledPage == target && !pager.isScrollInProgress) {
                                    scrollResultsToTop(target)
                                } else animatePagerSelection(pager, target)
                            }
                        },
                        indicatorPositionProvider = { pager.tabIndicatorPosition },
                        isScrollInProgressProvider = { pager.isScrollInProgress },
                        modifier = Modifier.fillMaxWidth(),
                    )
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
        },
    ) { padding ->
        if (submitted) {
            AppHorizontalPager(
                state = pager,
                userScrollEnabled = false,
                modifier = Modifier.fillMaxSize().padding(padding)
                    .verticalPriorityHorizontalPagerSwipe(pager),
            ) { page ->
                val results = if (page == 0) roomResults else userResults
                val active = pager.settledPage == page
                val refresh = { if (page == 0) loadRooms(true) else loadUsers(true) }
                val loadMore = { if (page == 0) loadRooms(false) else loadUsers(false) }
                val grid = if (page == 0) liveGrid else userList
                LiveGridPagination(
                    grid = grid,
                    enabled = active && results.hasMore && !results.loading && !results.loadingMore &&
                        results.error == null && results.moreError == null && results.items.isNotEmpty(),
                    nextPage = results.nextPage,
                    onLoadMore = loadMore,
                )
                AdaptivePullToRefreshBox(
                    isRefreshing = results.loading,
                    onRefresh = refresh,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    when {
                        results.loading && results.items.isEmpty() -> if (page == 0) {
                            ContentVideoGridSkeletonFixedColumns(columns = columns)
                        } else {
                            ContentMediaListSkeleton(useUserRow = true)
                        }
                        results.error != null -> LiveSearchState(results.error.orEmpty(), onRetry = refresh)
                        results.items.isEmpty() -> LiveSearchState(
                            stringResource(if (page == 0) R.string.w12_live_search_no_rooms else R.string.w12_live_search_no_hosts),
                        )
                        else -> LazyVerticalGrid(
                            columns = if (page == 0) LiveRoomGridCells() else LiveRoomGridCells(480.dp),
                            state = grid,
                            modifier = Modifier
                                .fillMaxSize()
                                .imePadding()
                                .appDismissImeOnScroll(),
                            contentPadding = PaddingValues(
                                start = spec.homeMetrics.safeSpaceDp.dp,
                                end = spec.homeMetrics.safeSpaceDp.dp,
                                top = AppSpacingTokens.Small,
                                bottom = maxOf(LocalBottomBarContentPadding.current, AppSpacingTokens.Large),
                            ),
                            horizontalArrangement = Arrangement.spacedBy(spec.homeMetrics.cardSpaceDp.dp),
                            verticalArrangement = Arrangement.spacedBy(if (page == 0) spec.homeMetrics.cardSpaceDp.dp else 0.dp),
                        ) {
                            if (page == 0) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                gridItems(roomResults.items, key = { it.roomid }) { room ->
                                    val card = LiveRoomCardUiModel(
                                        roomId = room.roomid,
                                        title = cleanSearchText(room.title),
                                        coverUrl = normalizeSearchImageUrl(room.cover.ifBlank { room.face }),
                                        hostName = cleanSearchText(room.name),
                                        viewerCount = null,
                                        areaName = "",
                                        viewerText = room.watchedShow?.textLarge.orEmpty(),
                                    )
                                    LiveRoomCard(
                                        model = card,
                                        onClick = { onLiveClick(card.roomId, card.title, card.hostName) },
                                        onLongPress = { coverToSave = card },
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
                                gridItems(roomResults.items, key = { it.roomid }, contentType = { "room" }) { room ->
                                    val card = remember(room) {
                                        LiveRoomCardUiModel(
                                            roomId = room.roomid,
                                            title = cleanSearchText(room.title),
                                            coverUrl = normalizeSearchImageUrl(room.cover.ifBlank { room.face }),
                                            hostName = cleanSearchText(room.name),
                                            viewerCount = null,
                                            areaName = "",
                                            viewerText = room.watchedShow?.textLarge.orEmpty(),
                                        )
                                    }
                                    LiveRoomCard(
                                        model = card,
                                        enableSharedCoverTransition = true,
                                        onClick = { onLiveClick(card.roomId, card.title, card.hostName) },
                                        onLongPress = { _ -> coverToSave = card },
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
                                        searchResult = true,
                                    )
                                }
                            } else {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                gridItems(userResults.items, key = { it.roomid }) { user ->
                                    LiveSearchUserCard(user, pageActive = active) {
                                        onLiveClick(user.roomid, "", cleanSearchText(user.name))
                                    }
                                }
                            }
                            if (results.hasMore || results.moreError != null) {
                                item(key = LIVE_GRID_LOAD_MORE_KEY, span = { GridItemSpan(maxLineSpan) }) {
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
                                gridItems(userResults.items, key = { it.searchKey }, contentType = { "host" }) { user ->
                                    LiveSearchUserCard(
                                        user, pageActive = active,
                                        onClick = {
                                            if (user.uid > 0) onUserClick(user.uid)
                                            else onLiveClick(user.roomid, "", cleanSearchText(user.name))
                                        },
                                        onLiveClick = { onLiveClick(user.roomid, "", cleanSearchText(user.name)) },
                                    )
                                }
                            }
                            if (results.hasMore || results.moreError != null) {
                                item(key = LIVE_GRID_LOAD_MORE_KEY, contentType = "live_grid_footer", span = { GridItemSpan(maxLineSpan) }) {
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
                                    LiveHomeLoadMoreFooter(results.loadingMore, results.items.size, results.hasMore, results.moreError, autoLoad = false, onLoadMore = loadMore)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    coverToSave?.let { card -> LiveCoverSaveDialog(card) { coverToSave = null } }
}

private fun liveSearchTab(page: Int, title: String, total: Int?): AppSegmentOption<Int> =
    com.android.purebilibili.core.ui.components.appCountedTabOption(
        value = page,
        label = title,
        count = total,
    )

@Composable
private fun LiveSearchState(message: String, modifier: Modifier = Modifier.fillMaxSize(), onRetry: (() -> Unit)? = null) {
    Column(modifier, verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        AppText(message, color = AppContentColors.secondaryText())
        if (onRetry != null) AppTextButton(onClick = onRetry) { AppText(stringResource(R.string.w12_reload)) }
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun LiveSearchUserCard(item: LiveAppSearchUser, pageActive: Boolean, onClick: () -> Unit) {
    AppSurface(onClick = onClick, enabled = item.roomid > 0, color = MaterialTheme.colorScheme.background) {
=======
private fun LiveSearchUserCard(item: LiveAppSearchUser, pageActive: Boolean, onClick: () -> Unit, onLiveClick: () -> Unit) {
    AppSurface(onClick = onClick, enabled = item.uid > 0 || item.roomid > 0, color = MaterialTheme.colorScheme.background) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private fun LiveSearchUserCard(item: LiveAppSearchUser, pageActive: Boolean, onClick: () -> Unit, onLiveClick: () -> Unit) {
    AppSurface(onClick = onClick, enabled = item.uid > 0 || item.roomid > 0, color = MaterialTheme.colorScheme.background) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private fun LiveSearchUserCard(item: LiveAppSearchUser, pageActive: Boolean, onClick: () -> Unit, onLiveClick: () -> Unit) {
    AppSurface(onClick = onClick, enabled = item.uid > 0 || item.roomid > 0, color = MaterialTheme.colorScheme.background) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private fun LiveSearchUserCard(item: LiveAppSearchUser, pageActive: Boolean, onClick: () -> Unit, onLiveClick: () -> Unit) {
    AppSurface(onClick = onClick, enabled = item.uid > 0 || item.roomid > 0, color = MaterialTheme.colorScheme.background) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private fun LiveSearchUserCard(item: LiveAppSearchUser, pageActive: Boolean, onClick: () -> Unit, onLiveClick: () -> Unit) {
    AppSurface(onClick = onClick, enabled = item.uid > 0 || item.roomid > 0, color = MaterialTheme.colorScheme.background) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private fun LiveSearchUserCard(item: LiveAppSearchUser, pageActive: Boolean, onClick: () -> Unit, onLiveClick: () -> Unit) {
    AppSurface(onClick = onClick, enabled = item.uid > 0 || item.roomid > 0, color = MaterialTheme.colorScheme.background) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        Row(Modifier.fillMaxWidth().height(60.dp).padding(horizontal = 15.dp), verticalAlignment = Alignment.CenterVertically) {
            PageAwareAsyncImage(
                model = normalizeSearchImageUrl(item.face),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(42.dp).clip(CircleShape),
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AppText(cleanSearchText(item.name), modifier = Modifier.weight(1f, fill = false), style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    if (item.liveStatus == 1) {
=======
                    if (item.liveStatus == 1 && item.roomid > 0) {
                        AppTextButton(onClick = onLiveClick) { AppText(stringResource(R.string.w12_live_status_on_air)) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    if (item.liveStatus == 1 && item.roomid > 0) {
                        AppTextButton(onClick = onLiveClick) { AppText(stringResource(R.string.w12_live_status_on_air)) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    if (item.liveStatus == 1 && item.roomid > 0) {
                        AppTextButton(onClick = onLiveClick) { AppText(stringResource(R.string.w12_live_status_on_air)) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    if (item.liveStatus == 1 && item.roomid > 0) {
                        AppTextButton(onClick = onLiveClick) { AppText(stringResource(R.string.w12_live_status_on_air)) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    if (item.liveStatus == 1 && item.roomid > 0) {
                        AppTextButton(onClick = onLiveClick) { AppText(stringResource(R.string.w12_live_status_on_air)) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    if (item.liveStatus == 1 && item.roomid > 0) {
                        AppTextButton(onClick = onLiveClick) { AppText(stringResource(R.string.w12_live_status_on_air)) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        PlaybackBarsIndicator(
                            isPlaying = pageActive,
                            contentDescription = stringResource(R.string.w12_live_status_on_air),
                            color = AppContentColors.accent(),
                            modifier = Modifier.padding(start = 10.dp).size(16.dp),
                        )
                    }
                }
                val lfmtLiveSearchCtx = androidx.compose.ui.platform.LocalContext.current
                AppText(
                    buildList {
                        if (item.areaName.isNotBlank()) add(stringResource(R.string.w12_live_search_area_fmt, cleanSearchText(item.areaName)))
                        item.fansNum?.let { add(stringResource(R.string.w12_live_search_fans_fmt, formatLiveViewerCount(it) { v -> com.android.purebilibili.core.util.LocalizedFormatUtils.formatStat(lfmtLiveSearchCtx, v) })) }
                    }.joinToString(" · "),
                    style = MaterialTheme.typography.bodySmall,
                    color = AppContentColors.secondaryText(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
