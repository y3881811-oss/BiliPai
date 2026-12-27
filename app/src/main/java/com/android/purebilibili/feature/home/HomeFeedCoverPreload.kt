package com.android.purebilibili.feature.home

<<<<<<< HEAD
import android.content.Context
<<<<<<< HEAD
=======
import android.os.SystemClock
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import android.content.Context
import android.os.SystemClock
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.collectAsState
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.platform.LocalContext
import coil3.ImageLoader
import coil3.imageLoader
import coil3.request.ImageRequest
import coil3.request.SuccessResult
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.components.LocalPageImageMemory
import com.android.purebilibili.core.ui.components.PageImageMemory
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.components.LocalPageImageMemory
import com.android.purebilibili.core.ui.components.PageImageMemory
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.components.LocalPageImageMemory
import com.android.purebilibili.core.ui.components.PageImageMemory
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.components.LocalPageImageMemory
import com.android.purebilibili.core.ui.components.PageImageMemory
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.HighPriorityMotionLock
import com.android.purebilibili.core.ui.components.LocalPageImageMemory
import com.android.purebilibili.core.ui.components.PageImageMemory
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.HighPriorityMotionLock
import com.android.purebilibili.core.ui.components.LocalPageImageMemory
import com.android.purebilibili.core.ui.components.PageImageMemory
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.BackgroundLane
import com.android.purebilibili.core.util.backgroundImagePreload
import com.android.purebilibili.core.util.homeCoverDecodePolicy
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.feature.home.components.cards.warmHomeCardCoverTint
import kotlinx.coroutines.CoroutineScope
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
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
import kotlinx.coroutines.launch

/** Headers have no video range; aligned rows and waterfall cards share this mapping. */
internal fun resolveHomeVisibleVideoRange(
    visibleKeys: Set<Any>,
    videoRangesByLazyKey: Map<String, IntRange>,
): IntRange? {
    var first = Int.MAX_VALUE
    var last = -1
    for (key in visibleKeys) {
        if (key !is String) continue
        val range = videoRangesByLazyKey[key] ?: continue
        first = minOf(first, range.first)
        last = maxOf(last, range.last)
    }
    return if (last < 0) null else first..last
}

/**
 * 由可见 item 数除以列数推导可见行数（向上取整）。
 *
 * 脏参数必须不崩：`columns <= 0`（布局还没测量完）按 1 列处理，`visibleItemCount <= 0`
 * （整屏 header / 首帧）按 1 行处理。真正的夹取由 [resolveHomeCoverPreloadWindow] 负责，
 * 这里只保证除法安全。
 */
internal fun resolveHomeCoverVisibleRowCount(visibleItemCount: Int, columns: Int): Int {
    if (visibleItemCount <= 0) return 1
    val safeColumns = if (columns <= 0) 1 else columns
    return (visibleItemCount + safeColumns - 1) / safeColumns
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/**
 * 一次采样：滚动窗口 + 可见视频区间 + 是否在滚动。
 *
 * 三者必须一起进 `distinctUntilChanged`：只比索引会让"停下但索引没变"的样本被吞掉，
 * 而远场窗口恰恰只在停下之后才允许铺开。
 */
@Immutable
private data class HomeCoverPreloadSample(
    val scroll: HomeFeedScrollSample,
    val visibleVideoRange: IntRange?,
    val isScrolling: Boolean,
)

/**
 * 首页封面预取泵：把"可见区"翻译成"近场 / 远场两条后台车道上的加载"。
 *
 * 结构与旧实现的根本差别（旧实现见 8f37735a2 之前的版本）：
 * 1. **效果身份稳定**。[LaunchedEffect] 的 key 里只有"换掉就该整体重来"的东西
 *    （loader、列表、尺寸、策略开关）；`visibleVideoRange` / `isScrolling` 这些**每帧都变**的
 *    状态只允许出现在 `snapshotFlow` 内部，否则滚动会不断取消并重建整个效果，预取永远走不出第一项。
 * 2. **生产 / 消费分离**。生产者把窗口写成 [MutableStateFlow]，两条车道独立消费最新窗口；
 *    窗口更新不打断已经在飞的请求，尚未开始的旧窗口请求在放行前丢弃。
 * 3. **近场优先、远场机会性**。近场走 [BackgroundLane.NEAR]（滚动中也能推进），
 *    远场走 [BackgroundLane.FAR]（等 220ms 前台静默），远场等待不阻塞近场。
 * 4. **去重**。[HomeCoverPrefetchLedger] 记住已完成的 cacheKey，`inFlight` 挡住同一轮里的重复项，
 *    因此"窗口抖动"不会变成"重复请求"。
 *
 * 请求身份（url / size / 解码策略 / memoryCacheKey / diskCacheKey / 预取标记）一个字节都不能改：
 * 它必须与卡片自己发出的可见请求逐字段一致，否则预取解出来的位图永远命不中内存缓存，
 * 表现为"预取了但滑过去还是要转圈"。
 *
 * @param videos 已做轮播排除与行分组的展示列表。
 * @param visibleVideoRange "lazy key -> 视频下标"映射之后的可见视频闭区间。
 * @param gridState 行级采样来源（只读索引，不读像素偏移）。
 * @param columns 网格列数，用于把"可见 item 数"折成行数。
 * @param requestSpec 封面请求尺寸，同时决定单张解码预算。
 * @param allowed 上游放行开关（页面在屏、图片工作允许等）。
 * @param isDataSaverActive 省流模式；开启时整条泵不启动。
 * @param isLowRamDevice 低端机；只砍远场。
 * @param isMeteredNetwork 计费网络；只砍远场。
 * @param aheadCount 兼容参数：`<= 0` 时整条泵关闭，张数不再由它决定。
 * @param isScrolling 额外的滚动来源（首页 pager 的拖动等）。**不得**进入 [LaunchedEffect] 的 key。
 * @param imageLoader 测试注入用。
 * @param warmCoverTint 当前卡片的信息区使用封面配色时，近场预取完成后预热代表色。
 */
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
@Immutable
internal data class HomeCoverScrollMotion(
    val scrolling: Boolean,
    val direction: HomeScrollDirection,
<<<<<<< HEAD
<<<<<<< HEAD
)

/** 列表或尺寸变化会替换请求；滚动只更新窗口，不中断已开始的图片解码。 */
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val highPriorityMotionActive: Boolean = false,
)

/** 列表或尺寸变化会替换请求；滚动只更新窗口，不中断已开始的图片解码。 */
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
internal fun HomeFeedCoverPreload(
    videos: List<VideoItem>,
    visibleVideoRange: State<IntRange?>,
    gridState: HomeFeedGridState,
    columns: Int,
    requestSpec: HomeCoverRequestSpec,
    allowed: Boolean,
    isDataSaverActive: Boolean,
    isLowRamDevice: Boolean,
    isMeteredNetwork: Boolean,
    aheadCount: Int,
    isScrolling: State<Boolean>? = null,
    imageLoader: ImageLoader? = null,
    warmCoverTint: Boolean = false,
) {
    val context = LocalContext.current
    val loader = imageLoader ?: context.imageLoader
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // ledger 放在效果之外：省流开关、旋转、数据刷新都会重建效果，但"已经预取过"是跨效果的既成事实。
    val ledger = remember { HomeCoverPrefetchLedger() }
    // 配色来源切换时只取消取色子任务，图片预取继续消费当前窗口。
    val tintScope = if (warmCoverTint && allowed && !isDataSaverActive && aheadCount > 0) {
        key(videos, requestSpec, loader) { rememberCoroutineScope() }
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    val memory = LocalPageImageMemory.current
=======
    val memory = LocalPageImageMemory.current
    val highPriorityMotionActive = HighPriorityMotionLock.isActive.collectAsState()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val memory = LocalPageImageMemory.current
    val highPriorityMotionActive = HighPriorityMotionLock.isActive.collectAsStateWithLifecycle()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val enabled = allowed && !memory.released && !isDataSaverActive && aheadCount > 0
    val generation = memory.generation
    val ledger = remember(loader, memory, generation) { HomeCoverPrefetchLedger() }
    // 配色来源切换时只取消取色子任务，图片预取继续消费当前窗口。
    val tintScope = if (warmCoverTint && enabled) {
        key(videos, requestSpec, ledger) { rememberCoroutineScope() }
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
    } else null
    val latestTintScope by rememberUpdatedState(tintScope)

    LaunchedEffect(
        context,
        loader,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        videos,
        requestSpec,
        allowed,
        columns,
        isDataSaverActive,
        isLowRamDevice,
        isMeteredNetwork,
        aheadCount,
    ) {
        // 兜底判断：调用方的 allowed 已含省流条件，这里再判一次，避免上游漏传时省流形同虚设。
        if (!allowed || isDataSaverActive || aheadCount <= 0) return@LaunchedEffect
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
        ledger,
        gridState,
        visibleVideoRange,
        isScrolling,
        videos,
        requestSpec,
        enabled,
        columns,
        isLowRamDevice,
        isMeteredNetwork,
    ) {
        if (!enabled) return@LaunchedEffect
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

        val maxItems = resolveCoverPreloadItemBudget(requestSpec.widthPx, requestSpec.heightPx)
        // maxItems 为 0（尺寸还没测量完）时不提前退出：窗口函数会返回空窗口，等尺寸就绪后
        // requestSpec 变化会重建效果，自然恢复预取。
        val windowFlow = MutableStateFlow(HomeCoverPreloadWindow())
        val inFlight = mutableSetOf<String>()

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        coroutineScope {
            launch {
                produceHomeCoverPreloadWindows(
                    gridState = gridState,
                    visibleVideoRange = visibleVideoRange,
                    isScrolling = isScrolling,
                    totalItemCount = videos.size,
                    columns = columns,
                    isDataSaverActive = isDataSaverActive,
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
        memory.runPreload(generation) {
            launch {
                produceHomeCoverPreloadWindows(
                    motion = {
                        HomeCoverScrollMotion(
                            scrolling = isScrolling?.value == true || gridState.isScrollInProgress,
                            direction = when {
                                gridState.lastScrolledBackward -> HomeScrollDirection.BACKWARD
                                gridState.lastScrolledForward -> HomeScrollDirection.FORWARD
                                else -> HomeScrollDirection.IDLE
                            },
<<<<<<< HEAD
<<<<<<< HEAD
=======
                            highPriorityMotionActive = highPriorityMotionActive.value,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            highPriorityMotionActive = highPriorityMotionActive.value,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        )
                    },
                    visibleVideoRange = visibleVideoRange,
                    visibleItemCount = { gridState.visibleItemKeys().size },
                    totalItemCount = videos.size,
                    columns = columns,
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
                    isLowRamDevice = isLowRamDevice,
                    isMeteredNetwork = isMeteredNetwork,
                    maxItems = maxItems,
                    windowFlow = windowFlow,
                )
            }
            launch {
                consumeHomeCoverPreloadWindows(
                    windowFlow = windowFlow,
                    needsPreload = { index ->
<<<<<<< HEAD
<<<<<<< HEAD
                        val source = resolveHomeCoverImageSource(videos[index], false, requestSpec)
=======
                        val source = resolveHomeCoverImageSource(
                            resolvePreloadOfficial43Video(videos[index], requestSpec), false, requestSpec,
                        )
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        val source = resolveHomeCoverImageSource(
                            resolvePreloadOfficial43Video(videos[index], requestSpec), false, requestSpec,
                        )
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        source.url.isNotBlank() && !ledger.isPrefetched(source.cacheKey)
                    },
                ) { lane, index, isCurrent ->
                    preloadHomeCover(
                        index = index,
                        lane = lane,
                        isCurrent = isCurrent,
                        videos = videos,
                        requestSpec = requestSpec,
                        ledger = ledger,
                        inFlight = inFlight,
                        context = context,
                        loader = loader,
                        tintScope = { latestTintScope },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                        memory = memory,
                        generation = generation,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        memory = memory,
                        generation = generation,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        memory = memory,
                        generation = generation,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        memory = memory,
                        generation = generation,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        memory = memory,
                        generation = generation,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        memory = memory,
                        generation = generation,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
/**
 * 生产者：把"现在看到哪几行"折成窗口，写进 [windowFlow]。
 *
 * 采样只含索引级状态，`snapshotFlow` 自带 conflate，加上滚动期间主动节流
 * [HOME_COVER_PRELOAD_SCROLL_THROTTLE_MS]，一次 fling 里最多产生 7~8 次窗口重算，
 * 而不是每帧一次。节流用"消费完再 delay"实现：delay 期间的新状态会被 conflate 成最新一个，
 * 最后一个状态**永远不会丢**，这也保证停下后的远场窗口一定能发出来。
 */
private suspend fun produceHomeCoverPreloadWindows(
    gridState: HomeFeedGridState,
    visibleVideoRange: State<IntRange?>,
    isScrolling: State<Boolean>?,
    totalItemCount: Int,
    columns: Int,
    isDataSaverActive: Boolean,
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
/** 反向、起滚和停滚立即更新；同方向跨行仍限频。只取消旧的采样等待，加载由独立协程持有。 */
internal suspend fun produceHomeCoverPreloadWindows(
    motion: () -> HomeCoverScrollMotion,
    visibleVideoRange: State<IntRange?>,
    visibleItemCount: () -> Int,
    totalItemCount: Int,
    columns: Int,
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
    isLowRamDevice: Boolean,
    isMeteredNetwork: Boolean,
    maxItems: Int,
    windowFlow: MutableStateFlow<HomeCoverPreloadWindow>,
<<<<<<< HEAD
<<<<<<< HEAD
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var previousFirstVisibleIndex: Int? = null
<<<<<<< HEAD
=======
    var lastDirection = HomeScrollDirection.IDLE
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    snapshotFlow {
        HomeCoverPreloadSample(
            scroll = gridState.scrollSample(),
            visibleVideoRange = visibleVideoRange.value,
            // pager 拖动时 grid 可能没有 isScrollInProgress，两个来源取或，语义仍是"用户正在动"。
            isScrolling = isScrolling?.value == true || gridState.isScrollInProgress,
        )
    }
        .distinctUntilChanged()
        .collect { sample ->
            val direction = resolveHomeScrollDirection(
                previousFirstVisibleIndex = previousFirstVisibleIndex,
                currentFirstVisibleIndex = sample.scroll.firstVisibleIndex,
            )
<<<<<<< HEAD
=======
            // 停止滑动本身也会发射样本。索引没变时沿用刚才的方向，避免回滚后又预取下方。
            if (direction != HomeScrollDirection.IDLE) lastDirection = direction
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
            previousFirstVisibleIndex = sample.scroll.firstVisibleIndex
            windowFlow.value = resolveHomeCoverPreloadWindow(
                visibleVideoRange = sample.visibleVideoRange,
                totalItemCount = totalItemCount,
                columns = columns,
                visibleRowCount = resolveHomeCoverVisibleRowCount(sample.scroll.visibleItemCount, columns),
<<<<<<< HEAD
                direction = direction,
=======
                direction = lastDirection,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                isScrolling = sample.isScrolling,
                isDataSaverActive = isDataSaverActive,
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    snapshotFlow(motion).collectLatest { movement ->
        snapshotFlow { visibleVideoRange.value }.collect { visible ->
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    uptimeMillis: () -> Long = SystemClock::uptimeMillis,
) {
    snapshotFlow(motion).collectLatest { movement ->
        var previousAnchorIndex: Int? = null
        var previousSampleMs = 0L
        var speedTier = HomeScrollSpeedTier.IDLE
        snapshotFlow { visibleVideoRange.value }.collect { visible ->
            val nowMs = uptimeMillis()
            val anchor = visible?.first
            val rowsPerSec = if (movement.scrolling && anchor != null && previousAnchorIndex != null) {
                resolveHomeScrollRowsPerSecond(
                    previousAnchorIndex = previousAnchorIndex!!,
                    currentAnchorIndex = anchor,
                    columns = columns,
                    elapsedMillis = nowMs - previousSampleMs,
                )
            } else {
                0f
            }
            speedTier = resolveHomeScrollSpeedTier(
                isScrolling = movement.scrolling,
                rowsPerSecond = rowsPerSec,
                previousTier = speedTier,
            )
            previousAnchorIndex = anchor
            previousSampleMs = nowMs

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            windowFlow.value = resolveHomeCoverPreloadWindow(
                visibleVideoRange = visible,
                totalItemCount = totalItemCount,
                columns = columns,
                visibleRowCount = resolveHomeCoverVisibleRowCount(visibleItemCount(), columns),
                direction = movement.direction,
                isScrolling = movement.scrolling,
                isDataSaverActive = false,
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
                isLowRamDevice = isLowRamDevice,
                isMeteredNetwork = isMeteredNetwork,
                maxItems = maxItems,
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            if (sample.isScrolling) delay(HOME_COVER_PRELOAD_SCROLL_THROTTLE_MS)
        }
=======
            if (movement.scrolling) delay(HOME_COVER_PRELOAD_SCROLL_THROTTLE_MS)
        }
    }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            if (movement.scrolling) delay(HOME_COVER_PRELOAD_SCROLL_THROTTLE_MS)
        }
    }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            if (movement.scrolling) delay(HOME_COVER_PRELOAD_SCROLL_THROTTLE_MS)
        }
    }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            if (movement.scrolling) delay(HOME_COVER_PRELOAD_SCROLL_THROTTLE_MS)
        }
    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                isLowRamDevice = isLowRamDevice,
                isMeteredNetwork = isMeteredNetwork,
                maxItems = maxItems,
                suspendForFastFlingOrMotion = movement.highPriorityMotionActive ||
                    speedTier == HomeScrollSpeedTier.FAST_FLING,
            )
            if (movement.scrolling) delay(HOME_COVER_PRELOAD_SCROLL_THROTTLE_MS)
        }
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

/** 调度器已复核窗口与许可；同键去重在开始加载时占位，避免远场等待阻塞近场。 */
private suspend fun preloadHomeCover(
    index: Int,
    lane: BackgroundLane,
    isCurrent: () -> Boolean,
    videos: List<VideoItem>,
    requestSpec: HomeCoverRequestSpec,
    ledger: HomeCoverPrefetchLedger,
    inFlight: MutableSet<String>,
    context: Context,
    loader: ImageLoader,
    tintScope: () -> CoroutineScope?,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    memory: PageImageMemory,
    generation: Long,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    memory: PageImageMemory,
    generation: Long,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    memory: PageImageMemory,
    generation: Long,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    memory: PageImageMemory,
    generation: Long,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
) {
    val video = videos[index]
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    memory: PageImageMemory,
    generation: Long,
) {
    val video = resolvePreloadOfficial43Video(videos[index], requestSpec)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val source = resolveHomeCoverImageSource(video, false, requestSpec)
    if (source.url.isBlank() || ledger.isPrefetched(source.cacheKey)) return
    if (!inFlight.add(source.cacheKey)) return
    try {
        val result = loader.execute(
            buildHomeCoverPreloadRequest(
                context = context,
                source = source,
                requestSpec = requestSpec,
            ),
        )
        if (result is SuccessResult) {
            ledger.recordPrefetched(source.cacheKey)
            // 取色挂在页面效果作用域，不阻塞下一张封面；过期窗口不再追加预热。
            if (lane == BackgroundLane.NEAR && isCurrent()) {
                tintScope()?.launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    warmHomeCardCoverTint(context, source.cacheKey, source.url)
=======
                    memory.runPreload(generation) {
                        warmHomeCardCoverTint(context, source.cacheKey, source.url, isCurrent = isCurrent)
                    }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    memory.runPreload(generation) {
                        warmHomeCardCoverTint(context, source.cacheKey, source.url, isCurrent = isCurrent)
                    }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    memory.runPreload(generation) {
                        warmHomeCardCoverTint(context, source.cacheKey, source.url, isCurrent = isCurrent)
                    }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    memory.runPreload(generation) {
                        warmHomeCardCoverTint(context, source.cacheKey, source.url, isCurrent = isCurrent)
                    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    memory.runPreload(generation) {
                        warmHomeCardCoverTint(context, source.cacheKey, source.url, isCurrent = isCurrent)
                    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    memory.runPreload(generation) {
                        warmHomeCardCoverTint(context, source.cacheKey, source.url, isCurrent = isCurrent)
                    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            }
        }
    } finally {
        inFlight.remove(source.cacheKey)
    }
}

/**
 * 构造预取请求。
 *
 * 这六个字段是预取能否命中的全部原因，**不允许**在这里增加或删减：
 * - `data(source.url)`：与卡片一致，走同一套 URL 归一化与低画质策略；
 * - `size(requestSpec.widthPx, requestSpec.heightPx)`：尺寸不一致会让 Coil 认为需要重新采样；
 * - `homeCoverDecodePolicy()`：位图格式 / 色彩空间必须与卡片解码一致；
 * - `memoryCacheKey` / `diskCacheKey`：必须显式指定 cacheKey，否则 Coil 会按 request 参数哈希，
 *   预取与可见请求就会落到两个不同的缓存条目上；
 * - `backgroundImagePreload()`：标记为后台预取，让拦截器不做前台才需要的事。
 */
private fun buildHomeCoverPreloadRequest(
    context: Context,
    source: HomeCoverImageSource,
    requestSpec: HomeCoverRequestSpec,
): ImageRequest = ImageRequest.Builder(context)
    .data(source.url)
    .size(requestSpec.widthPx, requestSpec.heightPx)
    .homeCoverDecodePolicy()
    .memoryCacheKey(source.cacheKey)
    .diskCacheKey(source.cacheKey)
    .backgroundImagePreload()
    .build()
