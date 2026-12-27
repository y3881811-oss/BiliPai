package com.android.purebilibili.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter
import coil3.compose.asPainter
import coil3.imageLoader
import coil3.memory.MemoryCache
import coil3.request.ImageRequest
import com.android.purebilibili.core.store.DataSaverState
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.util.withBiliImageQuality
import com.android.purebilibili.feature.home.LocalHomeCardCoverLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardScrolling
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
import com.android.purebilibili.core.util.BiliImageQualityPolicy
import com.android.purebilibili.core.util.withBiliImageQuality
import com.android.purebilibili.feature.home.LocalHomeCardCoverLoadingAllowed
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardScrolling
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardTransitionRunning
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

/** 页面覆盖、滚动及返回时频繁切换，只使实际读取加载许可的组件失效。 */
internal val LocalPageImageLoadingAllowed = compositionLocalOf { true }

/**
 * Removing AsyncImage cancels its request and forgets its animated painter. Keep only the
 * decoded result for a static replay; do not change the request/cache identity on resume.
 */
@Composable
internal fun PageAwareAsyncImage(
    model: Any?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    imageLoader: ImageLoader? = null,
    contentScale: ContentScale = ContentScale.Fit,
    alignment: Alignment = Alignment.Center,
    loadingAllowed: Boolean = LocalPageImageLoadingAllowed.current,
    dimInDarkTheme: Boolean = false,
    colorFilter: ColorFilter? = null,
    alpha: Float = DefaultAlpha,
    placeholder: Painter? = null,
    error: Painter? = null,
    fallback: Painter? = error,
    onLoading: ((AsyncImagePainter.State.Loading) -> Unit)? = null,
    onError: ((AsyncImagePainter.State.Error) -> Unit)? = null,
    onSuccess: ((AsyncImagePainter.State.Success) -> Unit)? = null,
) {
    val memory = LocalPageImageMemory.current
    key(memory.generation) {
        if (memory.released) {
            Box(modifier.semantics {
                if (contentDescription != null) this.contentDescription = contentDescription
            })
        } else {
            PageAwareAsyncImageContent(
                model, contentDescription, modifier, imageLoader, contentScale, alignment,
                loadingAllowed, dimInDarkTheme, onLoading, onError, onSuccess, memory, colorFilter, alpha,
                placeholder, error, fallback,
            )
        }
    }
}

@Composable
private fun PageAwareAsyncImageContent(
    model: Any?,
    contentDescription: String?,
    modifier: Modifier,
    imageLoader: ImageLoader?,
    contentScale: ContentScale,
    alignment: Alignment,
    loadingAllowed: Boolean,
    dimInDarkTheme: Boolean,
    onLoading: ((AsyncImagePainter.State.Loading) -> Unit)?,
    onError: ((AsyncImagePainter.State.Error) -> Unit)?,
    onSuccess: ((AsyncImagePainter.State.Success) -> Unit)?,
    memory: PageImageMemory,
    colorFilter: ColorFilter?,
    alpha: Float,
    placeholder: Painter?,
    error: Painter?,
    fallback: Painter?,
) {
    val context = LocalContext.current
    val resolvedImageLoader = imageLoader ?: context.imageLoader
    val imageSettings = LocalContentImageSettings.current
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val imageFilter = colorFilter ?: rememberContentImageDimFilter(dimInDarkTheme)
    // 请求和暂停时的缓存回放使用同一质量身份，避免返回列表时丢失封面占位。
    val dataSaver by remember(context) { DataSaverState.get(context).active }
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
    val imageFilter = colorFilter ?: rememberContentImageDimFilter(enabled = true)
    // 请求和暂停时的缓存回放使用同一质量身份，避免返回列表时丢失封面占位。
    val dataSaver by remember(context) { DataSaverState.get(context).active }
    val dataSaverCoverCap = dataSaver &&
        imageSettings.preferLowQualityCoverInDataSaver &&
        (dimInDarkTheme || colorFilter != null || contentScale == ContentScale.Crop)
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
    // 首页淡入由实际网络结果与可见性控制，不把滚动/动画许可作为请求 key。
    // 关闭 Coil 淡入，避免缓存回放重播；其他列表继续使用各自的淡入配置。
    val homeFeedImage = LocalHomeCardCoverLoadingAllowed.current != null
    val homeCardScrolling = if (homeFeedImage) LocalHomeCardScrolling.current else null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val request = remember(model, dataSaver, imageSettings.listQuality, homeFeedImage, context) {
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
    // 首页淡入由实际网络结果与可见性控制，不把滚动/动画许可作为请求 key。
    // 关闭 Coil 淡入，避免缓存回放重播；其他列表继续使用各自的淡入配置。
    val homeFeedImage = LocalHomeCardCoverLoadingAllowed.current != null
    val reduceMotion = com.android.purebilibili.core.ui.LocalSystemReduceMotion.current
    val homeCardScrolling = if (homeFeedImage) LocalHomeCardScrolling.current else null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val homeTransition = if (homeFeedImage) LocalHomeCardTransitionRunning.current else null
    val request = remember(
        model,
        dataSaver,
        dataSaverCoverCap,
        imageSettings.listQuality,
        homeFeedImage,
<<<<<<< HEAD
        context,
    ) {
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
        reduceMotion,
        context,
    ) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val source = model as? ImageRequest
            ?: if (model != null) ImageRequest.Builder(context).data(model).build() else null
        source?.withBiliImageQuality(
            dataSaver = dataSaver,
            listQuality = imageSettings.listQuality,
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
            maxWidthPx = if (dataSaverCoverCap) {
                BiliImageQualityPolicy.DATA_SAVER_COVER_MAX_WIDTH_PX
            } else {
                null
            },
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
            disableCrossfade = homeFeedImage,
=======
            disableCrossfade = homeFeedImage || reduceMotion,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
    val imageKey = request?.data ?: model
    val slot = remember(memory, imageKey, request?.memoryCacheKey, request?.memoryCacheKeyExtras, resolvedImageLoader) { PageImageSlot(memory) }
    val resolvedMemoryCacheKey = remember(imageKey, request?.memoryCacheKey, request?.memoryCacheKeyExtras, resolvedImageLoader) {
        arrayOfNulls<MemoryCache.Key>(1)
    }
    DisposableEffect(slot) {
        memory.register(slot)
        onDispose { memory.unregister(slot) }
    }
    val reveal = if (homeFeedImage) {
        remember(imageKey, request?.memoryCacheKey, request?.memoryCacheKeyExtras, resolvedImageLoader) {
            HomeImageRevealState()
        }
    } else null
    // 仅在网络新图待淡入窗口内挂载动效门控与滚动观察；缓存命中或已落位图零订阅、不因滚动起停重组。
    // 这里同步读取动效与生命周期条件，避免首帧新挂载 DecorativeAnimationGate 因初始 active=false 直接跳过 120ms 淡入。
    val revealModifier = if (reveal != null && reveal.pending) {
        val revealAllowed = loadingAllowed &&
            com.android.purebilibili.core.ui.LocalComponentMotionEnabled.current &&
            !com.android.purebilibili.core.ui.LocalSystemReduceMotion.current &&
            LocalWindowInfo.current.isWindowFocused &&
            com.android.purebilibili.core.ui.rememberVisualWorkActive() &&
            LocalLifecycleOwner.current.lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED) &&
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            homeCardScrolling?.value != true
        LaunchedEffect(reveal, revealAllowed) {
            reveal.finish(revealAllowed)
        }
        Modifier.graphicsLayer { this.alpha = reveal.alpha }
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
            homeCardScrolling?.value != true && homeTransition?.value != true
        LaunchedEffect(reveal, revealAllowed) {
            reveal.finish(revealAllowed)
        }
        if (revealAllowed) Modifier.graphicsLayer { this.alpha = reveal.alpha } else Modifier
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
    } else Modifier
    val retainedImage = slot.retained
    // A cached placeholder can already be visible before onSuccess, or this slot
    // can remount while its page is paused. Replay only this request's exact cache
    // identity; pausing must not discard a decoded cover or start another request.
    val cachedImage = remember(
        imageKey, request?.memoryCacheKey, request?.memoryCacheKeyExtras, request?.memoryCachePolicy,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        resolvedImageLoader, loadingAllowed, slot,
    ) {
        if (!loadingAllowed && request?.memoryCachePolicy?.readEnabled == true) {
=======
        resolvedImageLoader, loadingAllowed, slot, retainedImage,
    ) {
        if (!loadingAllowed && retainedImage == null && request?.memoryCachePolicy?.readEnabled == true) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        resolvedImageLoader, loadingAllowed, slot, retainedImage,
    ) {
        if (!loadingAllowed && retainedImage == null && request?.memoryCachePolicy?.readEnabled == true) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        resolvedImageLoader, loadingAllowed, slot, retainedImage,
    ) {
        if (!loadingAllowed && retainedImage == null && request?.memoryCachePolicy?.readEnabled == true) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        resolvedImageLoader, loadingAllowed, slot, retainedImage,
    ) {
        if (!loadingAllowed && retainedImage == null && request?.memoryCachePolicy?.readEnabled == true) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        resolvedImageLoader, loadingAllowed, slot, retainedImage,
    ) {
        if (!loadingAllowed && retainedImage == null && request?.memoryCachePolicy?.readEnabled == true) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        resolvedImageLoader, loadingAllowed, slot, retainedImage,
    ) {
        if (!loadingAllowed && retainedImage == null && request?.memoryCachePolicy?.readEnabled == true) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val lookupKey = resolvedMemoryCacheKey[0]
                ?: request.memoryCacheKey?.let { MemoryCache.Key(it, request.memoryCacheKeyExtras) }
            lookupKey?.let { key ->
                resolvedImageLoader.memoryCache?.get(key)?.image?.let { image ->
                    slot.hold(image, image.asPainter(context, FilterQuality.Low))
                }
            }
        } else null
    }
    val replayImage = retainedImage ?: cachedImage
    val retainedPainter = replayImage
    // 首页静态位图已成功加载后保留同一个
    // AsyncImage，避免开合详情时把所有封面/头像拆成 Image 再重新挂载请求。
    // 未完成的请求仍立即取消；动图仍走静态回放，不能保活其逐帧回调。
    val keepDecodedHomeImageMounted = homeFeedImage && retainedImage?.isBitmap == true
<<<<<<< HEAD
    if (loadingAllowed || keepDecodedHomeImageMounted) {
=======
    // 仅对已解码的非静态位图（GIF / AnimatedWebP）在减动效或页面失焦/不可见时暂停动图帧时钟，
    // 静态封面图不额外订阅 rememberVisualWorkActive，避免滚动/焦点切换带来多余重组。
    val pauseAnimatedDrawable = if (replayImage != null && !replayImage.isBitmap) {
        reduceMotion || !com.android.purebilibili.core.ui.rememberVisualWorkActive()
    } else {
        false
    }
    if (loadingAllowed && !pauseAnimatedDrawable || keepDecodedHomeImageMounted) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        AsyncImage(
            model = request ?: model,
            imageLoader = resolvedImageLoader,
            contentDescription = contentDescription,
            modifier = modifier.then(revealModifier),
            contentScale = contentScale,
            colorFilter = imageFilter,
            alpha = alpha,
            alignment = alignment,
            transform = { state ->
                when (state) {
                    is AsyncImagePainter.State.Success -> {
                        val resource = slot.hold(state.result.image, state.painter)
                        state.copy(painter = resource, result = state.result.copy(image = resource))
                    }
                    // 已解码封面优先，其次保留请求的缓存占位、显式 placeholder 或全局 TV 占位。
                    is AsyncImagePainter.State.Loading -> state.copy(
                        painter = retainedPainter ?: placeholder ?: state.painter
                    )
                    is AsyncImagePainter.State.Error -> {
                        val fallbackPainter = if (state.result.throwable is coil3.request.NullRequestDataException) {
                            fallback ?: error ?: state.painter
                        } else {
                            error ?: state.painter
                        }
                        val resource = slot.hold(state.result.image, fallbackPainter)
                        state.copy(painter = resource, result = state.result.copy(image = resource))
                    }
                    else -> state
                }
            },
            onState = { state ->
                when (state) {
                    is AsyncImagePainter.State.Loading -> {
                        if (slot.active) onLoading?.invoke(state)
                    }
                    is AsyncImagePainter.State.Success -> {
                        val resource = state.result.image as ReleasablePageImage
                        resolvedMemoryCacheKey[0] = state.result.memoryCacheKey
                        resource.image?.let { image ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            val allowRevealAtSuccess = loadingAllowed &&
                                Snapshot.withoutReadObservation { homeCardScrolling?.value != true }
                            reveal?.onSuccess(state.result.dataSource, allowRevealAtSuccess)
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
                            reveal?.onSuccess(
                                state.result.dataSource,
                                motionAllowed = loadingAllowed && Snapshot.withoutReadObservation {
                                    homeCardScrolling?.value != true && homeTransition?.value != true
                                },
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
                            slot.retain(resource)
                            onSuccess?.invoke(state.copy(result = state.result.copy(image = image)))
                        }
                    }
                    is AsyncImagePainter.State.Error -> {
                        val resource = state.result.image as ReleasablePageImage
                        if (slot.active) onError?.invoke(state.copy(result = state.result.copy(image = resource.image)))
                    }
                    else -> Unit
                }
            },
        )
    } else {
        // AsyncImage's forgotten callback runs during apply. Restore drawable visibility
        // afterwards for static drawing, without restarting its frame clock.
        SideEffect {
            replayImage?.stopAnimation()
        }
        val staticPainter = retainedPainter ?: placeholder ?: fallback
        if (staticPainter != null) {
            Image(
                painter = staticPainter,
                contentDescription = contentDescription,
                modifier = modifier,
                contentScale = contentScale,
                colorFilter = imageFilter,
                alpha = alpha,
                alignment = alignment,
            )
        } else {
            Box(modifier.semantics {
                if (contentDescription != null) this.contentDescription = contentDescription
            })
        }
    }
}
