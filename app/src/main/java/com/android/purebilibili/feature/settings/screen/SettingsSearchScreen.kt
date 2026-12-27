package com.android.purebilibili.feature.settings.screen

import com.android.purebilibili.app.StatusBarScrollableContent
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.purebilibili.feature.settings.SettingsSearchHistorySection
import com.android.purebilibili.feature.settings.SettingsSearchQuickTopicsSection
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.android.purebilibili.feature.settings.warmSettingsSearchCatalog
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.LocalBottomBarVisible
import com.android.purebilibili.core.ui.LocalBottomBarContentPadding
import com.android.purebilibili.core.ui.components.AppLazyColumn
import com.android.purebilibili.core.ui.animation.LocalAppNavigationEntranceReady
import com.android.purebilibili.core.ui.animation.EntranceGroup
import com.android.purebilibili.core.util.LocalWindowSizeClass
import com.android.purebilibili.feature.settings.SettingsPageScrollHost
import com.android.purebilibili.feature.settings.SettingsRootCategory
import com.android.purebilibili.feature.settings.SettingsRootCategoryEntranceSection
import com.android.purebilibili.feature.settings.SettingsSearchBarSection
import com.android.purebilibili.feature.settings.useSettingsSearchContentBackdrop
import com.android.purebilibili.feature.settings.SettingsSearchEmptyState
import com.android.purebilibili.feature.settings.PROCESS_MEMORY_SETTING_ID
import com.android.purebilibili.feature.settings.SettingsSearchFocusController
import com.android.purebilibili.feature.settings.SettingsSearchResult
import com.android.purebilibili.feature.settings.SettingsSearchResultRow
import com.android.purebilibili.feature.settings.SettingsViewModel
import com.android.purebilibili.feature.settings.resolveSettingsContentBottomPadding
import com.android.purebilibili.feature.settings.resolveSettingsSearchResults
import com.android.purebilibili.feature.settings.shouldStartSettingsEntrance
import com.android.purebilibili.feature.settings.ui.SettingsPageScaffold
import com.android.purebilibili.feature.settings.ui.settingsScrollContentPadding
import dev.chrisbanes.haze.HazeState
import top.yukonga.miuix.kmp.blur.Backdrop

@Composable
fun SettingsSearchScreen(
    viewModel: SettingsViewModel = viewModel(),
    onBack: () -> Unit,
    onSearchResultClick: (SettingsSearchResult) -> Unit,
    onCategoryClick: (SettingsRootCategory) -> Unit = {},
    mainHazeState: HazeState? = null,
) {
    val keyboard = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
    val nearbyHandoff = com.android.purebilibili.feature.nearby.LocalNearbyHandoff.current
    val searchInput = rememberTextFieldState()
    val settingsState by viewModel.state.collectAsStateWithLifecycle()
    val searchHistory by viewModel.searchHistory.collectAsStateWithLifecycle(initialValue = emptyList())
    val windowSizeClass = LocalWindowSizeClass.current
    val bottomBarVisible = LocalBottomBarVisible.current
    val navigationTransitionRunning =
        !LocalAppNavigationEntranceReady.current.value
    val rootEntranceStartWhen = shouldStartSettingsEntrance(
        entranceEnabled = true,
        navigationTransitionRunning = navigationTransitionRunning,
    )
    val bottomInset = resolveSettingsContentBottomPadding(
        navigationBarsBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(),
        bottomBarVisible = bottomBarVisible,
        isBottomBarFloating = false,
        bottomBarLabelMode = 0,
        isTablet = windowSizeClass.isTablet,
    )
<<<<<<< HEAD
<<<<<<< HEAD
    val contentBottomPadding = maxOf(bottomInset, LocalBottomBarContentPadding.current)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val liveContentBottomPadding = maxOf(bottomInset, LocalBottomBarContentPadding.current)
    val contentBottomPadding = com.android.purebilibili.core.ui.rememberStickyBottomBarContentPadding(
        autoHideEnabled = true,
        liveBottomPadding = liveContentBottomPadding,
        isBottomBarVisible = bottomBarVisible,
    )
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    val pinGlassSearch = useSettingsSearchContentBackdrop()
    val searchHeader: @Composable (Backdrop?) -> Unit = { backdrop ->
        SettingsSearchBarSection(
            state = searchInput,
            onSearch = { viewModel.recordSearchQuery(searchInput.text.toString()) },
            autoFocusEnabled = !navigationTransitionRunning,
            contentBackdrop = backdrop,
        )
    }

    val inlineSearchHeader: @Composable () -> Unit = { searchHeader(null) }

    SettingsPageScaffold(
        title = stringResource(R.string.settings_search_results_title),
        onBack = onBack,
        backContentDescription = stringResource(R.string.common_back),
        bottomContentPadding = bottomInset,
        scrollHost = SettingsPageScrollHost.External,
        header = inlineSearchHeader.takeUnless { pinGlassSearch },
        glassSearchHeader = searchHeader.takeIf { pinGlassSearch },
    ) {
        val searchQuery by remember(searchInput) {
            derivedStateOf { searchInput.text.toString() }
        }
        val listState = rememberSaveable(saver = LazyListState.Saver) {
            LazyListState()
        }
        LaunchedEffect(searchQuery) {
            if (listState.firstVisibleItemIndex != 0 || listState.firstVisibleItemScrollOffset != 0) {
                listState.scrollToItem(0)
            }
        }
        StatusBarScrollableContent(listState)
        val foldableUnfoldEffectSupported = com.android.purebilibili.core.ui.foldable.rememberFoldableUnfoldEffectSupported(
            adaptiveInfo = com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo.current,
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val context = LocalContext.current
        val localeSignature = LocalConfiguration.current.locales.toLanguageTags()
        val localizedAliasesBySettingId = remember(context, localeSignature) {
            buildMap<String, List<String>> {
                com.android.purebilibili.feature.settings.settingsSearchEntryIds.forEach { settingId ->
                    val terms = buildList {
                        com.android.purebilibili.feature.settings.settingsSearchResultTitleResource(settingId)
                            ?.let { add(context.getString(it)) }
                        com.android.purebilibili.feature.settings.settingsSearchResultSummaryResource(settingId)
                            ?.let { add(context.getString(it)) }
                        com.android.purebilibili.feature.settings.settingItemTitleOrNull(settingId, context)
                            ?.let { add(it) }
                    }.distinct()
                    if (terms.isNotEmpty()) put(settingId, terms)
                }
            }
        }
        LaunchedEffect(localeSignature, foldableUnfoldEffectSupported, localizedAliasesBySettingId) {
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) {
                com.android.purebilibili.feature.settings.warmSettingsSearchCatalog(
                    includeFoldableUnfoldSettings = foldableUnfoldEffectSupported,
                    localizedAliasesBySettingId = localizedAliasesBySettingId,
                )
            }
        }
        val searchResults = remember(searchQuery, foldableUnfoldEffectSupported, localizedAliasesBySettingId) {
            resolveSettingsSearchResults(
                query = searchQuery,
                maxResults = Int.MAX_VALUE,
                includeFoldableUnfoldSettings = foldableUnfoldEffectSupported,
                localizedAliasesBySettingId = localizedAliasesBySettingId,
            )
        }
=======
        val searchResults = rememberSettingsSearchResults(searchQuery, foldableUnfoldEffectSupported)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        val searchResults = rememberSettingsSearchResults(searchQuery, foldableUnfoldEffectSupported)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val searchResults = rememberSettingsSearchResults(searchQuery, foldableUnfoldEffectSupported)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val searchResults = rememberSettingsSearchResults(searchQuery, foldableUnfoldEffectSupported)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val searchResults = rememberSettingsSearchResults(searchQuery, foldableUnfoldEffectSupported)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val searchResults = rememberSettingsSearchResults(searchQuery, foldableUnfoldEffectSupported)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val searchResults = rememberSettingsSearchResults(searchQuery, foldableUnfoldEffectSupported)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        AppLazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = settingsScrollContentPadding(
                extraTop = 8.dp,
                extraBottom = contentBottomPadding + 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            when {
                searchQuery.isBlank() -> {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    item(key = "hidden_gems") {
=======
                    item(key = "hidden_gems", contentType = "hidden_gems") {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    item(key = "hidden_gems", contentType = "hidden_gems") {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    item(key = "hidden_gems", contentType = "hidden_gems") {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    item(key = "hidden_gems", contentType = "hidden_gems") {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    item(key = "hidden_gems", contentType = "hidden_gems") {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    item(key = "hidden_gems", contentType = "hidden_gems") {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    item(key = "hidden_gems", contentType = "hidden_gems") {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        EntranceGroup(startWhen = rootEntranceStartWhen) {
                            SettingsRootCategoryEntranceSection {
                                com.android.purebilibili.feature.settings.SettingsHiddenGemsSpotlightCard(
                                    onExploreGem = { gem ->
                                        searchInput.setTextAndPlaceCursorAtEnd(gem.searchQuery)
                                        viewModel.recordSearchQuery(gem.searchQuery)
                                    },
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
<<<<<<< HEAD
                    item(key = "quick_topics") {
=======
                    item(key = "quick_topics", contentType = "quick_topics") {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    item(key = "quick_topics", contentType = "quick_topics") {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    item(key = "quick_topics", contentType = "quick_topics") {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    item(key = "quick_topics", contentType = "quick_topics") {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    item(key = "quick_topics", contentType = "quick_topics") {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    item(key = "quick_topics", contentType = "quick_topics") {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    item(key = "quick_topics", contentType = "quick_topics") {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        EntranceGroup(startWhen = rootEntranceStartWhen) {
                            SettingsRootCategoryEntranceSection {
                                SettingsSearchQuickTopicsSection(
                                    onTopicClick = { topic ->
                                        searchInput.setTextAndPlaceCursorAtEnd(topic)
                                        viewModel.recordSearchQuery(topic)
                                    },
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
<<<<<<< HEAD
                    item(key = "history") {
=======
                    item(key = "history", contentType = "history") {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    item(key = "history", contentType = "history") {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    item(key = "history", contentType = "history") {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    item(key = "history", contentType = "history") {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    item(key = "history", contentType = "history") {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    item(key = "history", contentType = "history") {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    item(key = "history", contentType = "history") {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        EntranceGroup(startWhen = rootEntranceStartWhen) {
                            SettingsRootCategoryEntranceSection {
                                SettingsSearchHistorySection(
                                    history = searchHistory,
                                    onQueryClick = {
                                        searchInput.setTextAndPlaceCursorAtEnd(it)
                                        viewModel.recordSearchQuery(it)
                                    },
                                    onDelete = viewModel::deleteSearchHistory,
                                    onClear = viewModel::clearSearchHistory,
                                )
                            }
                        }
                    }
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                searchResults.isEmpty() -> item(key = "empty") {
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
                searchResults == null -> item(key = "searching", contentType = "searching") {
                    DelayedSearchProgress()
                }
                searchResults.isEmpty() -> item(key = "empty", contentType = "empty") {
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
                    SettingsSearchEmptyState(
                        onClearQuery = { searchInput.clearText() },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                else -> items(
                    items = searchResults,
                    key = { it.settingId },
                    contentType = { "setting_result" },
                ) { result ->
                    SettingsSearchResultRow(
                        result = result,
                        settingsState = settingsState,
                        query = searchQuery,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            viewModel.recordSearchQuery(searchQuery)
                            keyboard?.hide()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            if (result.settingId == PROCESS_MEMORY_SETTING_ID) {
=======
                            if (result.settingId == PROCESS_MEMORY_SETTING_ID ||
                                result.settingId == com.android.purebilibili.feature.settings.SETTINGS_ASSISTANT_SETTING_ID
                            ) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            if (result.settingId == PROCESS_MEMORY_SETTING_ID ||
                                result.settingId == com.android.purebilibili.feature.settings.SETTINGS_ASSISTANT_SETTING_ID
                            ) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            if (result.settingId == PROCESS_MEMORY_SETTING_ID ||
                                result.settingId == com.android.purebilibili.feature.settings.SETTINGS_ASSISTANT_SETTING_ID
                            ) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            if (result.settingId == PROCESS_MEMORY_SETTING_ID ||
                                result.settingId == com.android.purebilibili.feature.settings.SETTINGS_ASSISTANT_SETTING_ID
                            ) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                SettingsSearchFocusController.clear()
                            } else {
                                SettingsSearchFocusController.submit(
                                    result.target, result.focusId,
                                    result.settingId.takeUnless { it.startsWith("legacy.") },
                                    query = searchQuery,
                                )
                            }
                            if (result.target == com.android.purebilibili.feature.settings.SettingsSearchTarget.NEARBY_HANDOFF) {
                                nearbyHandoff?.openDeviceManager?.invoke()
                            } else onSearchResultClick(result)
                        },
                    )
                }
            }
        }
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

@Composable
private fun DelayedSearchProgress() {
    val visible by androidx.compose.runtime.produceState(false) {
        kotlinx.coroutines.delay(150)
        value = true
    }
    if (visible) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = androidx.compose.ui.Alignment.Center,
        ) {
            com.android.purebilibili.core.ui.components.AppCircularProgressIndicator()
        }
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun rememberSettingsSearchResults(query: String, foldable: Boolean): List<SettingsSearchResult>? {
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun rememberSettingsSearchResults(
    query: String,
    foldable: Boolean,
    maxResults: Int = Int.MAX_VALUE,
): List<SettingsSearchResult>? {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val context = LocalContext.current
    val locale = LocalConfiguration.current.locales.toLanguageTags()
    val aliases = remember(context, locale, foldable) {
        mutableStateOf<Map<String, List<String>>?>(null)
    }
    LaunchedEffect(aliases) {
        aliases.value = withContext(Dispatchers.Default) {
            val termsById = buildSettingsAliases(context)
            warmSettingsSearchCatalog(foldable, termsById)
            termsById
        }
    }
    val terms = aliases.value ?: return null
    if (query.isBlank()) return emptyList()
    // 新查询开始时不保留上一条可点击的搜索结果。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val results = remember(query, aliases) { mutableStateOf<List<SettingsSearchResult>?>(null) }
    LaunchedEffect(results) {
        results.value = withContext(Dispatchers.Default) {
            resolveSettingsSearchResults(query, Int.MAX_VALUE, foldable, terms)
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val results = remember(query, aliases, maxResults) { mutableStateOf<List<SettingsSearchResult>?>(null) }
    LaunchedEffect(results) {
        results.value = withContext(Dispatchers.Default) {
            resolveSettingsSearchResults(query, maxResults, foldable, terms)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }
    return results.value
}

private fun buildSettingsAliases(context: android.content.Context): Map<String, List<String>> =
    buildMap<String, List<String>> {
        com.android.purebilibili.feature.settings.settingsSearchEntryIds.forEach { settingId ->
            val terms = buildList {
                com.android.purebilibili.feature.settings.settingsSearchResultTitleResource(settingId)
                    ?.let { add(context.getString(it)) }
                com.android.purebilibili.feature.settings.settingsSearchResultSummaryResource(settingId)
                    ?.let { add(context.getString(it)) }
                com.android.purebilibili.feature.settings.settingItemTitleOrNull(settingId, context)
                    ?.let { add(it) }
            }.distinct()
            if (terms.isNotEmpty()) put(settingId, terms)
        }
    }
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
